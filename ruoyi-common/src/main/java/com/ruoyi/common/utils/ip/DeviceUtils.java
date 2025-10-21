package com.ruoyi.common.utils.ip;

import com.ruoyi.common.utils.ServletUtils;
import jakarta.servlet.http.HttpServletRequest;

import java.util.regex.Pattern;

public class DeviceUtils {

    // 预编译正则表达式提高性能
    private static final Pattern WECHAT_PATTERN = Pattern.compile("(?i)micromessenger");
    private static final Pattern ALIPAY_PATTERN = Pattern.compile("(?i)alipayclient");
    private static final Pattern VERSION_PATTERN = Pattern.compile("(?i)(micromessenger|alipayclient)/([\\d.]+)");


    public static String getDevice() {
        return getDevice(ServletUtils.getRequest());
    }

    public static String getDevice(HttpServletRequest request) {
        return getDevice(request.getHeader("User-Agent"));
    }

    /**
     * 检测设备类型
     *
     * @param request HttpServletRequest对象
     * @return 设备类型（ios、android、pc、other）
     */
    public static String getDevice(String userAgent) {
        if (userAgent == null || userAgent.isEmpty()) {
            return "other";
        }
        String ua = userAgent.toLowerCase();
        // iOS设备
        if (ua.contains("iphone") || ua.contains("ipad") || ua.contains("ipod")) {
            return "ios";
        }
        // Android设备
        if (ua.contains("android")) {
            return "android";
        }
        // Windows设备
        if (ua.contains("windows") || ua.contains("mac") || ua.contains("linux")) {
            return "pc";
        }
        return "other";
    }

    public static String getBrowser(String userAgent) {
        if (userAgent == null) {
            return "Unknown";
        }

        if (userAgent.contains("msie") || userAgent.contains("trident")) {
            return "Internet Explorer";
        } else if (userAgent.contains("edge")) {
            return "Microsoft Edge";
        } else if (userAgent.contains("chrome")) {
            return "Chrome";
        } else if (userAgent.contains("firefox")) {
            return "Firefox";
        } else if (userAgent.contains("safari")) {
            return "Safari";
        } else if (userAgent.contains("opera")) {
            return "Opera";
        } else {
            return "Unknown";
        }
    }

    public static String deviceEnv() {
        return getDevice(ServletUtils.getRequest());
    }

    /**
     * 检测请求来源环境
     */
    public static String deviceEnv(HttpServletRequest request) {
        String userAgent = request.getHeader("User-Agent");
        if (userAgent == null) {
            return "other";
        }
        // 检测环境
        String env;
        if (WECHAT_PATTERN.matcher(userAgent).find()) {
            env = "wechat";
        } else if (ALIPAY_PATTERN.matcher(userAgent).find()) {
            env = "alipay";
        } else {
            env = "other";
        }
        return env;
    }
}
