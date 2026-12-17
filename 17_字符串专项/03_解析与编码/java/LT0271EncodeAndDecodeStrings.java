package com.shinnlove.springall.algorithm.leetcode.string_17.encoding;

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
 * LeetCode 271 · 字符串的编码与解码 / Encode and Decode Strings · Medium
 * 配套笔记  ../LT_0271_字符串专项_字符串的编码与解码.md
 * 编码需要可逆的边界协议，普通分隔符会与内容冲突。
 * 手算样例 1（参数列表 → 参考结果）  [["Hello","World"]] → ["Hello","World"]
 * 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
 * 17_字符串专项 / 03_解析与编码 · 全局 #422
 * https://leetcode.cn/problems/encode-and-decode-strings/
 * 编码字符串长度
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0271.Encode%20and%20Decode%20Strings/README.md
 */
public class LT0271EncodeAndDecodeStrings {
    /**
     * 解法 1 · 编码字符串长度
     * 直接用分隔符拼接会与串内相同字符冲突。先写入定长的长度信息，再跟原文，即可无歧义切开。 编码时把长度格式化为 $4$ 位再拼接；解码时读 $4$ 位得到长度并截取。 编码时，将字符串的长度转成固定 $4$ 位的字符串，加上字符串本身，依次拼接到结果字符串。 解码时，先取前四位字符串，得到长度，再通过长度截取后面的字符串。依次截取，最终得到字符串列表。
     * 时间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0271.Encode%20and%20Decode%20Strings/README.md
     */
    public static class Method1 {
        public static class Codec {

            // Encodes a list of strings to a single string.
            public String encode(List<String> strs) {
                // 直接用分隔符拼接会与串内相同字符冲突。先写入定长的长度信息，再跟原文，即可无歧义切开。 编码时把长度格式化为 4 位再拼接；解码时读 4 位得到长度并截取。
                StringBuilder ans = new StringBuilder();
                for (String s : strs) {
                    ans.append((char) s.length()).append(s);
                }
                return ans.toString();
            }

            // Decodes a single string to a list of strings.
            public List<String> decode(String s) {
                List<String> ans = new ArrayList<>();
                int i = 0, n = s.length();
                // 1. 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (i < n) {
                    int size = s.charAt(i++);
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  ["Hello"] → ["Hello","World"]。
                    ans.add(s.substring(i, i + size));
                    i += size;
                }
                return ans;
            }
        }

        // Your Codec object will be instantiated and called as such:
        // Codec codec = new Codec();
        // codec.decode(codec.encode(strs));
    }

    public static void main(String[] args) {
        ExampleRunner.run(271, new Class<?>[]{Method1.Codec.class}, CASES);
    }

    private static final String CASES = "{\"id\":271,\"name\":\"encode\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Hello\",\"World\"]],\"expected\":[\"Hello\",\"World\"]},{\"inputs\":[[\"\"]],\"expected\":[\"\"]}]}";
}
