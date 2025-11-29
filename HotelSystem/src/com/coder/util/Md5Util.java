package com.coder.util;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Md5Util {
    /**
     * 使用Md5进行加密
     * @param text 明文
     * @return 密文
     */
    public static String getMd5(String text) {

        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] digest = messageDigest.digest(text.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            String hex;
            for (int i = 0; i < digest.length; i++) {
                hex = Integer.toHexString( digest[i]&0xff);
                hexString.append(hex.length() == 1 ? 0 : hex);
            }
            return hexString.toString();
        } catch ( NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }

    }

//    public static void main(String[] args) {
//        System.out.println(getMd5("123456"));
//    }
}
