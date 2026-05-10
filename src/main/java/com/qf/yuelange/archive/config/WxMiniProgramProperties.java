package com.qf.yuelange.archive.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "archive.wx-mini")
public class WxMiniProgramProperties {

    /**
     * 微信小程序 AppId
     */
    private String appId = "";

    /**
     * 微信小程序 AppSecret
     */
    private String appSecret = "";

    /**
     * 为 true 时不请求微信接口，用 mock openid（仅本地联调）
     */
    private boolean mock = true;

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getAppSecret() {
        return appSecret;
    }

    public void setAppSecret(String appSecret) {
        this.appSecret = appSecret;
    }

    public boolean isMock() {
        return mock;
    }

    public void setMock(boolean mock) {
        this.mock = mock;
    }
}
