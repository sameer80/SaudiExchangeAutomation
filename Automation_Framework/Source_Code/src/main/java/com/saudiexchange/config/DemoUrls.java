package com.saudiexchange.config;

public final class DemoUrls {

    private DemoUrls() {
    }

    public static String getDemoPageUrl() {
        String url = ConfigReader.get("demo.base.url");
        if (url == null || url.isBlank()) {
            return "file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html";
        }
        return url.trim();
    }
}
