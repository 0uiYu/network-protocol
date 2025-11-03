package com.lhy.redisdemo.utils;

import okhttp3.OkHttpClient;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

// 推荐：全局只创建一个 OkHttpClient 实例


@Configuration
public class OkHttpUtil {
    private static final OkHttpClient client = new OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .writeTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .build();
    public static OkHttpClient getClient() {
        return client;
    }
}