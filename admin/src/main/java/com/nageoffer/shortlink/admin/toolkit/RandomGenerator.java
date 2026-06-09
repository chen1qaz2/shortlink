package com.nageoffer.shortlink.admin.toolkit;

import java.security.SecureRandom;

/**
 * 分组id随机生成器
 */
public final class RandomGenerator {

    /**
     * 数字 + 大写字母 + 小写字母
     */
    private static final String CHARACTERS =
            "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    /**
     * 默认随机长度
     */
    private static final int DEFAULT_LENGTH = 6;

    /**
     * 安全随机数生成器
     */
    private static final SecureRandom RANDOM = new SecureRandom();

    /**
     * 私有构造方法，防止工具类被实例化
     */
    private RandomGenerator() {
    }

    /**
     * 生成默认 6 位随机字符串
     *
     * @return 6 位数字和字母混合字符串
     */
    public static String generateRandom() {
        return generateRandomCode(DEFAULT_LENGTH);
    }

    /**
     * 生成指定长度的随机字符串
     *
     * @param length 随机字符串长度
     * @return 指定长度的数字和字母混合字符串
     */
    public static String generateRandomCode(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("随机字符串长度必须大于 0");
        }

        StringBuilder result = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int index = RANDOM.nextInt(CHARACTERS.length());
            result.append(CHARACTERS.charAt(index));
        }

        return result.toString();
    }
}