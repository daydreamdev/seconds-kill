package com.daydreamdev.secondskill.common.utils;

import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Redis工具类的Mock实现
 * 用于测试环境，模拟Redis的基本操作
 * @auther G.Fukang
 * @date 6/10 15:36
 */
@Slf4j
public class MockRedisPoolUtil {

    private static Map<String, String> mockRedis = new HashMap<>();

    /**
     * 设置 key - value 值
     *
     * @param key
     * @param value
     */
    public static String set(String key, String value) {
        log.info("Mock Redis set key:{} value:{}", key, value);
        mockRedis.put(key, value);
        return "OK";
    }

    /**
     * 获取 key - value 值
     *
     * @param key
     */
    public static String get(String key) {
        log.info("Mock Redis get key:{}", key);
        return mockRedis.get(key);
    }

    /**
     * 删除 key - value 值
     *
     * @param key
     */
    public static Long del(String key) {
        log.info("Mock Redis del key:{}", key);
        if (mockRedis.remove(key) != null) {
            return 1L;
        }
        return 0L;
    }

    /**
     * key - value 自增
     */
    public static Long incr(String key) {
        log.info("Mock Redis incr key:{}", key);
        String value = mockRedis.get(key);
        long num = 0;
        if (value != null) {
            num = Long.parseLong(value);
        }
        num++;
        mockRedis.put(key, String.valueOf(num));
        return num;
    }

    /**
     * key - value 自减
     */
    public static Long decr(String key) {
        log.info("Mock Redis decr key:{}", key);
        String value = mockRedis.get(key);
        long num = 0;
        if (value != null) {
            num = Long.parseLong(value);
        }
        num--;
        mockRedis.put(key, String.valueOf(num));
        return num;
    }

    /**
     * List - get 操作
     */
    public static List<String> listGet(String key) {
        log.info("Mock Redis listGet key:{}", key);
        // 简单模拟list操作
        String value = mockRedis.get(key);
        List<String> result = new ArrayList<>();
        if (value != null) {
            result.add(value);
        }
        return result;
    }

    /**
     * List - put 操作
     */
    public static Long listPut(String key, String count, String sale, String version) {
        log.info("Mock Redis listPut key:{}, count:{}, sale:{}, version:{}", key, count, sale, version);
        // 简单模拟list操作
        mockRedis.put(key + "_count", count);
        mockRedis.put(key + "_sale", sale);
        mockRedis.put(key + "_version", version);
        return 3L;
    }
}