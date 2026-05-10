package com.qf.yuelange.archive.controller;

import com.qf.yuelange.archive.service.TokenService;

import javax.servlet.http.HttpServletRequest;

public final class ArchiveRequest {

    private ArchiveRequest() {
    }

    public static Long userId(HttpServletRequest request) {
        Object v = request.getAttribute(TokenService.REQUEST_USER_ID);
        return v instanceof Long ? (Long) v : null;
    }

    public static String publicBase(HttpServletRequest request) {
        String scheme = request.getScheme();
        int port = request.getServerPort();
        String host = request.getServerName();
        StringBuilder sb = new StringBuilder();
        sb.append(scheme).append("://").append(host);
        if (("http".equalsIgnoreCase(scheme) && port != 80)
                || ("https".equalsIgnoreCase(scheme) && port != 443)) {
            sb.append(':').append(port);
        }
        sb.append(request.getContextPath() == null ? "" : request.getContextPath());
        return sb.toString();
    }
}
