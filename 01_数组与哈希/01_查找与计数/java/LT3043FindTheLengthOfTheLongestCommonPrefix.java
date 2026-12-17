package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 3043 · 最长公共前缀的长度 / Find the Length of the Longest Common Prefix · Medium
 * 配套笔记  ../LT_3043_数组与哈希_最长公共前缀的长度.md
 * 整数十进制前缀转为集合或 Trie。
 * 手算样例 1（参数列表 → 参考结果）  [[1,10,100],[1000]] → 3
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #347
 * https://leetcode.cn/problems/find-the-length-of-the-longest-common-prefix/
 * 哈希表、字典树
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3043.Find%20the%20Length%20of%20the%20Longest%20Common%20Prefix/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3043.%20Find%20the%20Length%20of%20the%20Longest%20Common%20Prefix
 */
public class LT3043FindTheLengthOfTheLongestCommonPrefix {
    public int longestCommonPrefix(int[] arr1, int[] arr2) {
        return new Method1.Solution().longestCommonPrefix(arr1, arr2);
    }

    public int longestCommonPrefixV2(int[] arr1, int[] arr2) {
        return new Method2.Solution().longestCommonPrefix(arr1, arr2);
    }

    /**
     * 解法 1 · 哈希表
     * 把整数看作十进制串，求两数组间最长公共前缀长度。 $n ≤ 5 × 10^4$，对每对数字比前缀过慢。 一个数的全部前缀即不断整除 $10$ 得到的值。把 $arr_1$ 的前缀放进哈希集合后，对 $arr_2$ 的每个数从自身向短前缀查找。 命中的最大数值即最长前缀对应的整数，其十进制位数为答案。 我们可以使用哈希表来存储 `arr1` 中的所有数字的前缀，然后遍历 `arr2` 中的所有数字 $x$，对于每个数字 $x$，我们从最高位开始逐渐减小，判断是否存在于哈希表中，如果存在，那么我们就找到了一个公共前缀，此时更新答案即可。
     * 时间复杂度 O(m log M + n log N)，空间复杂度 O(m log M)。其中 m 和 n 分别是 arr1 和 arr2 的长度，而 M 和 N 分别是 arr1 和 arr2 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3043.Find%20the%20Length%20of%20the%20Longest%20Common%20Prefix/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestCommonPrefix(int[] arr1, int[] arr2) {
                // 把整数看作十进制串，求两数组间最长公共前缀长度。 n \le 5 \times 10^4，对每对数字比前缀过慢。 一个数的全部前缀即不断整除 10 得到的值。把 arr_1 的前缀放进哈希集合后，对 arr_2 的每个数从自身向短前缀查找。 命中的最大数值即最长前缀对应的整数，其十进制位数为答案。
                Set<Integer> s = new HashSet<>();
                for (int x : arr1) {
                    for (; x > 0; x /= 10) {
                        // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  [1] → [1,10] → [1,10] → [1,100,10]。
                        s.add(x);
                    }
                }
                int mx = 0;
                for (int x : arr2) {
                    for (; x > 0; x /= 10) {
                        if (s.contains(x)) {
                            // 2. mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                            mx = Math.max(mx, x);
                            break;
                        }
                    }
                }
                return mx > 0 ? String.valueOf(mx).length() : 0;
            }
        }
    }

    /**
     * 解法 2 · 字典树
     * 时间 O(／arr1／ + ／arr2／)，空间 O(／arr1／ + ／arr2／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3043.%20Find%20the%20Length%20of%20the%20Longest%20Common%20Prefix
     */
    public static class Method2 {
        public static class TrieNode {
          public TrieNode[] children = new TrieNode[10];
        }

        public static class Trie {
          public void insert(final String word) {
            TrieNode node = root;
            for (final char c : word.toCharArray()) {
              final int i = c - '0';
              if (node.children[i] == null)
                node.children[i] = new TrieNode();
              node = node.children[i];
            }
          }

          public int search(final String word) {
            int prefixLength = 0;
            TrieNode node = root;
            for (final char c : word.toCharArray()) {
              final int i = c - '0';
              if (node.children[i] == null)
                break;
              node = node.children[i];
              ++prefixLength;
            }
            return prefixLength;
          }

          private TrieNode root = new TrieNode();
        }

        public static class Solution {
          public int longestCommonPrefix(int[] arr1, int[] arr2) {
            int ans = 0;
            Trie trie = new Trie();

            for (final int num : arr1)
              trie.insert(Integer.toString(num));

            for (final int num : arr2)
              // ans 是滚动维护的历史最大值。新候选 trie.search(Integer.toString(num)) 不能改进时保留原值。
              ans = Math.max(ans, trie.search(Integer.toString(num)));

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3043, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3043,\"name\":\"longestCommonPrefix\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,10,100],[1000]],\"expected\":3},{\"inputs\":[[1,2,3],[4,4,4]],\"expected\":0}]}";
}
