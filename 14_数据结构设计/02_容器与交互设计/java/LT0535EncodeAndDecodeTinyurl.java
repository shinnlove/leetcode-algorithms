package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 535 · TinyURL 的加密与解密 / Encode and Decode TinyURL · Medium
 * 配套笔记  ../LT_0535_数据结构设计_TinyURL_的加密与解密.md
 * 手算样例 1（参数列表 → 参考结果）  ["https://leetcode.com/problems/design-tinyurl"] → "https://leetcode.com/problems/design-tinyurl"
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #618
 * https://leetcode.cn/problems/encode-and-decode-tinyurl/
 * 哈希表、List
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0535.Encode%20and%20Decode%20TinyURL/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/encode-and-decode-tinyurl.md
 */
public class LT0535EncodeAndDecodeTinyurl {
    /**
     * 解法 1 · 哈希表
     * 需要可逆的短链：编码后能解码回原 URL。哈希到固定短串可能碰撞，也要处理冲突表。 本题不要求短码不可预测，递增整数即可。哈希表保存 `id -> 长链`，短链是域名加上该 id；解码时取最后一段当键。编码、解码都是常数时间。
     * 哈希索引在正常散列下每次查找、插入期望 O(1) 次桶访问，字符串读写另计字符数。存储随已编码 URL 的总长度增长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0535.Encode%20and%20Decode%20TinyURL/README.md
     */
    public static class Method1 {
        public static class Codec {
            private Map<String, String> m = new HashMap<>();
            private int idx = 0;
            private String domain = "https://tinyurl.com/";

            // Encodes a URL to a shortened URL.
            public String encode(String longUrl) {
                String v = String.valueOf(++idx);
                m.put(v, longUrl);
                return domain + v;
            }

            // Decodes a shortened URL to its original URL.
            public String decode(String shortUrl) {
                int i = shortUrl.lastIndexOf('/') + 1;
                return m.get(shortUrl.substring(i));
            }
        }

        // Your Codec object will be instantiated and called as such:
        // Codec codec = new Codec();
        // codec.decode(codec.encode(url));
    }

    /**
     * 解法 2 · List
     * The simplest way to create a URL shortener is to assign each long URL a unique integer ID based on its position in a list. The short URL is just the base URL plus this index. When decoding, we extract the index from the short URL and retrieve the original URL from the list. This approach is straightforward but the short URL length grows with the number of stored URLs.
     * 时间: O(1) for encode() and decode(). 空间: O(n * m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/encode-and-decode-tinyurl.md
     */
    public static class Method2 {
        public static class Solution {
            private List<String> urls;

            public Solution() {
                urls = new ArrayList<>();
            }

            public String encode(String longUrl) {
                urls.add(longUrl);
                return "http://tinyurl.com/" + (urls.size() - 1);
            }

            public String decode(String shortUrl) {
                int index = Integer.parseInt(shortUrl.substring(shortUrl.lastIndexOf('/') + 1));
                return urls.get(index);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(535, new Class<?>[]{Method1.Codec.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":535,\"name\":\"CodecDriver\",\"systemdesign\":true,\"examples\":[{\"inputs\":[\"https://leetcode.com/problems/design-tinyurl\"],\"expected\":\"https://leetcode.com/problems/design-tinyurl\"}]}";
}
