package com.qf.yuelange.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI 3 文档与 Swagger UI（springdoc-openapi）。
 * <p>文档 JSON：{@code /v3/api-docs}；页面：{@code /swagger-ui.html}（会重定向到 swagger-ui）。</p>
 */
@Configuration
public class OpenApiConfig {

    /** 与 {@link com.qf.yuelange.archive.interceptor.TokenAuthInterceptor} 中 Header 名称一致 */
    public static final String TOKEN_SCHEME = "Token";

    @Bean
    public OpenAPI guidangyunOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("阅览阁 API")
                        .description("阅览阁后端业务接口（OpenAPI 3）。\n"
                                + "覆盖前缀：/api/archive/**、/api/admin/**、/api/user/**，上传另有 /api/common/upload。\n"
                                + "公开接口（无需 Token）：微信登录、账号登录、阅读 reading/**、搜索 search/index、"
                                + "VIP 套餐列表、企业 list、CMS 页等（完整列表见 TokenAuthInterceptor 白名单）。\n"
                                + "其余接口默认需在请求头携带 Token（Swagger 右上角 Authorize）。\n"
                                + "本地免登录调试：启动参数增加 --spring.profiles.active=dev，"
                                + "并见 application-dev.properties（archive.auth.debug-anonymous）。")
                        .version("1.0.0"))
                .components(new Components()
                        .addSecuritySchemes(TOKEN_SCHEME, new SecurityScheme()
                                .type(SecurityScheme.Type.APIKEY)
                                .in(SecurityScheme.In.HEADER)
                                .name("Token")
                                .description("与业务请求头 Token 一致；也可使用 Bearer Authorization")));
    }
}
