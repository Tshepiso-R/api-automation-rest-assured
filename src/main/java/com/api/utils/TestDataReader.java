package com.api.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestDataReader {
    
    private static Properties properties;
    
    static {
        try {
            properties = new Properties();
            FileInputStream fis = new FileInputStream("src/test/resources/testdata.properties");
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load test data properties file");
        }
    }
    
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
    
    public static String getBaseUrl() {
        return properties.getProperty("base.url");
    }
    
    public static String getPostsEndpoint() {
        return properties.getProperty("endpoint.posts");
    }
    
    public static String getUsersEndpoint() {
        return properties.getProperty("endpoint.users");
    }
    
    public static String getCommentsEndpoint() {
        return properties.getProperty("endpoint.comments");
    }
    
    public static String getPostTitle() {
        return properties.getProperty("post.title");
    }
    
    public static String getPostBody() {
        return properties.getProperty("post.body");
    }
    
    public static String getPostUserId() {
        return properties.getProperty("post.userId");
    }
    
    public static String getUpdateTitle() {
        return properties.getProperty("update.title");
    }
    
    public static String getUpdateBody() {
        return properties.getProperty("update.body");
    }
}
