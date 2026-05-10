package com.qf.yuelange.archive.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qf.yuelange.archive.config.WxMiniProgramProperties;
import com.qf.yuelange.archive.domain.ArchiveUser;
import com.qf.yuelange.mybatis.entity.ArcUserEntity;
import com.qf.yuelange.mybatis.mapper.ArcUserMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@Service
public class ArchiveAuthService {

    @Resource
    private TokenService tokenService;
    @Resource
    private ArcUserMapper arcUserMapper;
    @Resource
    private WxMiniProgramProperties wxProps;
    @Resource
    private ObjectMapper objectMapper;
    @Resource
    private BCryptPasswordEncoder bcryptPasswordEncoder;

    private final RestTemplate restTemplate = new RestTemplate();

    public Map<String, Object> wxLogin(String code) throws Exception {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("缺少微信临时登录凭证 code，请确认小程序端已调用 uni.login");
        }
        String openid;
        if (wxProps.isMock()) {
            String aid = wxProps.getAppId();
            openid = (aid != null && !aid.isEmpty())
                    ? ("mock_openid_" + aid)
                    : ("mock_openid_" + code.hashCode());
        } else if (wxProps.getAppId() == null || wxProps.getAppId().isEmpty()) {
            openid = "mock_openid_" + code.hashCode();
        } else {
            openid = fetchOpenidFromWechat(code);
        }
        ArcUserEntity row = arcUserMapper.selectByOpenid(openid);
        if (row == null) {
            ArcUserEntity ins = new ArcUserEntity();
            ins.setOpenid(openid);
            ins.setNickname("微信读者");
            ins.setAvatar("");
            ins.setLang("zh");
            ins.setVipExpireTime(0L);
            ins.setPasswordHash("");
            ins.setStatus(1);
            arcUserMapper.insert(ins);
            row = arcUserMapper.selectByOpenid(openid);
        }
        if (row == null) {
            throw new IllegalStateException("创建微信用户失败");
        }
        long userId = row.getId();
        String token = tokenService.issueToken(userId);
        ArchiveUser u = TokenService.fromEntity(arcUserMapper.selectById(userId));
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        Map<String, Object> userinfo = u.toUserinfoMap();
        data.put("userinfo", userinfo);
        data.put("user_info", userinfo);
        return data;
    }

    public Map<String, Object> passportLogin(String account, String password) {
        if (account == null || account.isEmpty()) {
            throw new IllegalArgumentException("账号不能为空");
        }
        if (password == null) {
            throw new IllegalArgumentException("密码不能为空");
        }
        String acc = account.trim();
        ArcUserEntity row = arcUserMapper.selectByLoginAccount(acc);
        if (row == null) {
            ArcUserEntity ins = new ArcUserEntity();
            ins.setLoginAccount(acc);
            ins.setNickname(acc);
            ins.setAvatar("");
            ins.setLang("zh");
            ins.setVipExpireTime(0L);
            ins.setPasswordHash(bcryptPasswordEncoder.encode(password));
            ins.setStatus(1);
            arcUserMapper.insert(ins);
            row = arcUserMapper.selectByLoginAccount(acc);
        } else {
            String hash = row.getPasswordHash();
            if (hash == null || hash.isEmpty()) {
                throw new IllegalArgumentException("该账号未设置密码，请使用微信登录或联系管理员");
            }
            if (!bcryptPasswordEncoder.matches(password, hash)) {
                throw new IllegalArgumentException("账号或密码错误");
            }
        }
        if (row == null) {
            throw new IllegalStateException("创建账号失败");
        }
        long userId = row.getId();
        String token = tokenService.issueToken(userId);
        ArchiveUser u = TokenService.fromEntity(arcUserMapper.selectById(userId));
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        Map<String, Object> userinfo = u.toUserinfoMap();
        data.put("userinfo", userinfo);
        data.put("user_info", userinfo);
        return data;
    }

    private String fetchOpenidFromWechat(String code) throws Exception {
        String url = UriComponentsBuilder
                .fromUriString("https://api.weixin.qq.com/sns/jscode2session")
                .queryParam("appid", wxProps.getAppId())
                .queryParam("secret", wxProps.getAppSecret())
                .queryParam("js_code", code)
                .queryParam("grant_type", "authorization_code")
                .build(true)
                .toUriString();
        ResponseEntity<String> resp = restTemplate.getForEntity(url, String.class);
        JsonNode root = objectMapper.readTree(resp.getBody());
        if (root.has("errcode") && root.get("errcode").asInt() != 0) {
            throw new IllegalStateException("微信登录失败: " + root.toString());
        }
        return root.get("openid").asText();
    }
}
