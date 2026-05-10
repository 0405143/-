package com.qf.yuelange.archive.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.qf.yuelange.archive.common.ApiResult;
import com.qf.yuelange.archive.service.TokenService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.servlet.HandlerInterceptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@Component
public class TokenAuthInterceptor implements HandlerInterceptor {

    private static final Logger log = LoggerFactory.getLogger(TokenAuthInterceptor.class);
    private static final AntPathMatcher MATCHER = new AntPathMatcher();
    private static final AtomicBoolean DEBUG_ANONYMOUS_LOGGED = new AtomicBoolean(false);

    /**
     * 无需 Token 的路径（Ant 风格，相对 context-path 之后的路径）
     */
    private static final List<String> PUBLIC_PATTERNS = Arrays.asList(
            "/api/archive/wxauth/wxlogin",
            "/api/archive/passport/login",
            "/api/archive/reading/**",
            "/api/archive/search/index",
            "/api/archive/vip/packages",
            "/api/archive/enterprise/list",
            "/api/archive/cms/page"
    );

    @Resource
    private TokenService tokenService;

    @Resource
    private ObjectMapper objectMapper;

    /** true：不强制校验 Token，便于 Swagger / Postman 无登录调试（仅建议本机 dev） */
    @Value("${archive.auth.debug-anonymous:false}")
    private boolean debugAnonymous;

    /** 匿名调试且请求未解析到用户时，写入该用户 id（须为库中存在的 arc_user.id） */
    @Value("${archive.auth.debug-default-user-id:0}")
    private long debugDefaultUserId;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        String path = request.getRequestURI();
        String contextPath = request.getContextPath();
        if (contextPath != null && contextPath.length() > 0 && path.startsWith(contextPath)) {
            path = path.substring(contextPath.length());
        }
        for (String pattern : PUBLIC_PATTERNS) {
            if (MATCHER.match(pattern, path)) {
                attachUserIfTokenPresent(request);
                return true;
            }
        }
        if (debugAnonymous) {
            if (DEBUG_ANONYMOUS_LOGGED.compareAndSet(false, true)) {
                log.warn("已开启 archive.auth.debug-anonymous：接口不再强制校验 Token（请勿在线上环境使用）");
            }
            attachUserIfTokenPresent(request);
            if (request.getAttribute(TokenService.REQUEST_USER_ID) == null && debugDefaultUserId > 0) {
                request.setAttribute(TokenService.REQUEST_USER_ID, debugDefaultUserId);
            }
            return true;
        }
        String token = TokenService.normalizeToken(resolveTokenFromRequest(request));
        if (token == null || token.isEmpty()) {
            writeJson(response, ApiResult.unauthorized("缺少 Token"));
            return false;
        }
        Long userId = tokenService.getUserId(token);
        if (userId == null) {
            log.warn("登录已失效：请求已带 token（长度 {}）但 arc_user_token 中无匹配记录，请重新微信登录；勿开启 useMockLogin 本地假 token", token.length());
            writeJson(response, ApiResult.unauthorized("登录已失效"));
            return false;
        }
        tokenService.slideTokenExpiry(token);
        tokenService.touchUser(userId);
        request.setAttribute(TokenService.REQUEST_USER_ID, userId);
        request.setAttribute(TokenService.REQUEST_TOKEN, token);
        return true;
    }

    /**
     * 公开接口：未登录可访问；若带了合法 Token 则写入 userId，便于详情页返回书架/收藏等字段。
     */
    private void attachUserIfTokenPresent(HttpServletRequest request) {
        String token = TokenService.normalizeToken(resolveTokenFromRequest(request));
        if (token == null || token.isEmpty()) {
            return;
        }
        Long userId = tokenService.getUserId(token);
        if (userId != null) {
            tokenService.slideTokenExpiry(token);
            tokenService.touchUser(userId);
            request.setAttribute(TokenService.REQUEST_USER_ID, userId);
            request.setAttribute(TokenService.REQUEST_TOKEN, token);
        }
    }

    /**
     * 优先 Header（含小程序常用别名），其次 query（部分运行环境 GET 不带自定义头）。
     */
    private static String resolveTokenFromRequest(HttpServletRequest request) {
        String t = firstNonEmpty(
                request.getHeader("Token"),
                request.getHeader("token"),
                request.getHeader("X-Access-Token"),
                request.getHeader("x-access-token"),
                request.getHeader("access-token"));
        if (t != null) {
            return t;
        }
        String auth = request.getHeader("Authorization");
        if (auth == null) {
            auth = request.getHeader("authorization");
        }
        if (auth != null) {
            auth = auth.trim();
            if (auth.regionMatches(true, 0, "Bearer ", 0, 7)) {
                t = trimToNull(auth.substring(7));
            } else {
                t = trimToNull(auth);
            }
            if (t != null) {
                return t;
            }
        }
        t = trimToNull(request.getParameter("access_token"));
        if (t != null) {
            return t;
        }
        return trimToNull(request.getParameter("token"));
    }

    private static String firstNonEmpty(String... values) {
        if (values == null) {
            return null;
        }
        for (String s : values) {
            String ta = trimToNull(s);
            if (ta != null) {
                return ta;
            }
        }
        return null;
    }

    private static String trimToNull(String s) {
        if (s == null) {
            return null;
        }
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }

    private void writeJson(HttpServletResponse response, ApiResult<?> body) throws Exception {
        response.setStatus(200);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.getWriter().write(objectMapper.writeValueAsString(body));
    }
}
