package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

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
 * LeetCode 3304 · 找出第 K 个字符 I / Find the K-th Character in String Game I · Easy
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #674
 * https://leetcode.cn/problems/find-the-k-th-character-in-string-game-i/
 * 模拟、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3304.Find%20the%20K-th%20Character%20in%20String%20Game%20I/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3304.%20Find%20the%20K-th%20Character%20in%20String%20Game%20I
 */
public class LT3304FindTheKThCharacterInStringGameI {
    public char kthCharacter(int k) {
        return new Method1.Solution().kthCharacter(k);
    }

    public char kthCharacterV2(int k) {
        return new Method2.Solution().kthCharacter(k);
    }

    /**
     * 解法 1 · 模拟
     * 每次操作把当前串每位字母后移一位再拼到末尾，长度翻倍。 $k ≤ 500$，直接模拟直到长度不小于 $k$ 即可。 不必真正维护字符串对象：用 $0..25$ 表示相对 $a$ 的偏移，复制时统一加一并对 $26$ 取模。 长度足够后取下标 $k-1$ 对应的字母。 我们可以使用一个数组 $word$ 来存储每次操作后的字符串，当 $word$ 的长度小于 $k$ 时，我们不断地对 $word$ 进行操作。 最后返回 $word[k - 1]$ 即可。
     * 时间复杂度 O(k)，空间复杂度 O(k)。其中 k 为输入参数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3304.Find%20the%20K-th%20Character%20in%20String%20Game%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public char kthCharacter(int k) {
                List<Integer> word = new ArrayList<>();
                word.add(0);
                while (word.size() < k) {
                    for (int i = 0, m = word.size(); i < m; ++i) {
                        word.add((word.get(i) + 1) % 26);
                    }
                }
                return (char) ('a' + word.get(k - 1));
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * 完整实现位于本题的 Java 文件。返回处 `return (char) ('a' + Integer.bitCount(k - 1))` 给出了这一版最终取值的位置。
     * 时间 O(log k)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3304.%20Find%20the%20K-th%20Character%20in%20String%20Game%20I
     */
    public static class Method2 {
        public static class Solution {
          public char kthCharacter(int k) {
            return (char) ('a' + Integer.bitCount(k - 1));
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3304, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3304,\"name\":\"kthCharacter\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5],\"expected\":\"b\"},{\"inputs\":[10],\"expected\":\"c\"}]}";
}
