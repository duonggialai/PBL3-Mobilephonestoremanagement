package com.devteria.demo03.utils;

public final class ImageUrl {
    private ImageUrl() {}

    public static String forClient(String stored) {
        if (stored == null) return null;
        String url = stored.replace("http://localhost:8080/api/images/", "/api/images/")
                .replace("http://127.0.0.1:8080/api/images/", "/api/images/");
        if (!url.startsWith("/api/images/")) return url;
        return url.replace("honorx8chinh .jpg", "honorx8chinh.jpg")
                .replace("iphone14promaxchinh .jpg", "iphone14promaxchinh.jpg")
                .replace("phone14promaxchinh.jpg", "iphone14promaxchinh.jpg")
                .replace("vivov25phu01.jpg", "vivov25chinhphu01.jpg")
                .replace("vivov25phu02.jpg", "vivov25chinhphu02.jpg");
    }
}
