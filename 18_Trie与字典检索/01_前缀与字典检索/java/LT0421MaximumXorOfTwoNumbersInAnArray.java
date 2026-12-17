package com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary;
import java.util.HashMap;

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
 * LeetCode 421 · 数组中两个数的最大异或值 / Maximum XOR of Two Numbers in an Array · Medium
 * 配套笔记  ../LT_0421_Trie与字典检索_数组中两个数的最大异或值.md
 * 二进制 Trie 每位优先走相反位以增大异或值。
 * 手算样例 1（参数列表 → 参考结果）  [[3,10,5,25,2,8]] → 28
 * 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
 * 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #489
 * https://leetcode.cn/problems/maximum-xor-of-two-numbers-in-an-array/
 * 前缀树、Bit 字典树
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0421.Maximum%20XOR%20of%20Two%20Numbers%20in%20an%20Array/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/421.%20Maximum%20XOR%20of%20Two%20Numbers%20in%20an%20Array
 */
public class LT0421MaximumXorOfTwoNumbersInAnArray {
    public int findMaximumXOR(int[] nums) {
        return new Method1.Solution().findMaximumXOR(nums);
    }

    public int findMaximumXORV2(int[] nums) {
        return new Method2.Solution().findMaximumXOR(nums);
    }

    /**
     * 解法 1 · 前缀树
     * 两两求异或最大值是 $O(n^2)$， $n$ 可达 $2× 10^5$。异或希望从高位起尽量取相反位。 把每个数按二进制从高到低插入前缀树，查询 $x$ 时优先走向相反位，才能在该位得到 $1$。 $31$ 位足够覆盖题目范围。 先插入再建查询，或边插边查均可；对每个 $x$ 在树中走一遍，相当于在已插入的数里找最大异或对象。 题目是求两个元素的异或最大值，可以从最高位开始考虑。 我们把数组中的每个元素 $x$ 看作一个 $32$ 位的 $01$ 串，按二进制从高位到低位的顺序，插入前缀树（最低位为叶子节点）。 搜索 $x$ 时，尽量走相反的 $01$ 字符指针的策略，因为异或运算的法则是相同得 $0$，不同得 $1$，所以我们尽可能往与 $x$ 当前位相反的字符方向走，才能得到能和 $x$ 产生最大异或值的结果。
     * 时间复杂度 O(n log M)，空间复杂度 O(n log M)。其中 n 是数组 nums 的长度，而 M 是数组中元素的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0421.Maximum%20XOR%20of%20Two%20Numbers%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Trie {
            private Trie[] children = new Trie[2];

            public Trie() {
            }

            public void insert(int x) {
                // 两两求异或最大值是 O(n^2)， n 可达 2\times 10^5。异或希望从高位起尽量取相反位。 把每个数按二进制从高到低插入前缀树，查询 x 时优先走向相反位，才能在该位得到 1。 31 位足够覆盖题目范围。 先插入再建查询，或边插边查均可；对每个 x 在树中走一遍，相当于在已插入的数里找最大异或对象。
                Trie node = this;
                for (int i = 30; i >= 0; --i) {
                    int v = x >> i & 1;
                    if (node.children[v] == null) {
                        node.children[v] = new Trie();
                    }
                    node = node.children[v];
                }
            }

            public int search(int x) {
                Trie node = this;
                int ans = 0;
                for (int i = 30; i >= 0; --i) {
                    int v = x >> i & 1;
                    if (node.children[v ^ 1] != null) {
                        // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  8 → 9 → 8 → 12。
                        ans |= 1 << i;
                        node = node.children[v ^ 1];
                    } else {
                        node = node.children[v];
                    }
                }
                return ans;
            }
        }

        public static class Solution {
            public int findMaximumXOR(int[] nums) {
                Trie trie = new Trie();
                int ans = 0;
                for (int x : nums) {
                    trie.insert(x);
                    // 2. ans 是滚动维护的历史最大值。新候选 trie.search(x) 不能改进时保留原值。
                    ans = Math.max(ans, trie.search(x));
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Bit 字典树
     * 时间 O(nlog_2(max(nums)))，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/421.%20Maximum%20XOR%20of%20Two%20Numbers%20in%20an%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int findMaximumXOR(int[] nums) {
            final int maxNum = Arrays.stream(nums).max().getAsInt();
            if (maxNum == 0)
              return 0;
            final int maxBit = (int) (Math.log(maxNum) / Math.log(2));
            int ans = 0;
            int prefixMask = 0; // Grows like: 10000 -> 11000 -> ... -> 11111.

            // If ans is 11100 when i = 2, it means that before we reach the last two
            // bits, 11100 is the maximum XOR we have, and we're going to explore if we
            // can get another two 1s and put them into `ans`.
            for (int i = maxBit; i >= 0; --i) {
              // 样例 1 中，观察本行执行后 prefixMask 的变化（节选）  16 → 24 → 28 → 30。
              prefixMask |= 1 << i;
              Set<Integer> prefixes = new HashSet<>();
              // We only care about the left parts,
              // If i = 2, nums = {1110, 1011, 0111}
              //    . prefixes = {1100, 1000, 0100}
              for (final int num : nums)
                prefixes.add(num & prefixMask);
              // If i = 1 and before this iteration, the ans is 10100, it means that we
              // want to grow the ans to 10100 | 1 << 1 = 10110 and we're looking for
              // XOR of two prefixes = candidate.
              final int candidate = ans | 1 << i;
              for (final int prefix : prefixes)
                if (prefixes.contains(prefix ^ candidate)) {
                  ans = candidate;
                  break;
                }
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 字典树、位掩码、哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/23-trie/0421-maximum-xor-of-two-numbers-in-an-array/src/Solution.java
     */
    public static class Method3 {
        public static class Solution {

            // 官方题解

            class TrieNode {
                HashMap<Character, TrieNode> children = new HashMap<Character, TrieNode>();
                public TrieNode() {}
            }

            public int findMaximumXOR(int[] nums) {
                // Compute length L of max number in a binary representation
                int maxNum = nums[0];
                // 1. maxNum 是滚动维护的历史最大值。新候选 num 不能改进时保留原值。
                for(int num : nums) maxNum = Math.max(maxNum, num);
                int L = (Integer.toBinaryString(maxNum)).length();

                // zero left-padding to ensure L bits for each number
                int n = nums.length, bitmask = 1 << L;
                String [] strNums = new String[n];
                for(int i = 0; i < n; ++i) {
                    strNums[i] = Integer.toBinaryString(bitmask | nums[i]).substring(1);
                }

                TrieNode trie = new TrieNode();
                int maxXor = 0;
                for (String num : strNums) {
                    TrieNode node = trie, xorNode = trie;
                    int currXor = 0;
                    for (Character bit : num.toCharArray()) {
                        // insert new number in trie
                        if (node.children.containsKey(bit)) {
                            node = node.children.get(bit);
                        } else {
                            TrieNode newNode = new TrieNode();
                            node.children.put(bit, newNode);
                            node = newNode;
                        }

                        // compute max xor of that new number
                        // with all previously inserted
                        Character toggledBit = bit == '1' ? '0' : '1';
                        if (xorNode.children.containsKey(toggledBit)) {
                            currXor = (currXor << 1) | 1;
                            xorNode = xorNode.children.get(toggledBit);
                        } else {
                            // 2. 样例 1 中，观察本行执行后 currXor 的变化（节选）  0 → 0 → 0 → 0。
                            currXor = currXor << 1;
                            xorNode = xorNode.children.get(bit);
                        }
                    }
                    // 3. maxXor 是滚动维护的历史最大值。新候选 currXor 不能改进时保留原值。
                    maxXor = Math.max(maxXor, currXor);
                }

                return maxXor;
            }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(421, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":421,\"name\":\"findMaximumXOR\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,10,5,25,2,8]],\"expected\":28},{\"inputs\":[[14,70,53,83,49,91,36,80,92,51,66,70]],\"expected\":127}]}";
}
