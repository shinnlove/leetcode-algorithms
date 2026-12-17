package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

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
 * LeetCode 3016 · 输入单词需要的最少按键次数 II / Minimum Number of Pushes to Type Word II · Medium
 * 配套笔记  ../LT_3016_贪心_输入单词需要的最少按键次数_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["abcde"] → 5
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1143
 * https://leetcode.cn/problems/minimum-number-of-pushes-to-type-word-ii/
 * 贪心 + 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3016.Minimum%20Number%20of%20Pushes%20to%20Type%20Word%20II/README.md
 */
public class LT3016MinimumNumberOfPushesToTypeWordIi {
    public int minimumPushes(String word) {
        return new Method1.Solution().minimumPushes(word);
    }

    /**
     * 解法 1 · 贪心 + 排序
     * 与 I 不同，字母可重复且 $n ≤ 10^5$。同一字母必须放在同一键上，代价等于其频次乘以该键上的按压档位。 高频字母应占用更靠前的档位。先统计 $26$ 个频次，从大到小排序后，第 $i$ 个字母的档位为 $⌊ i/8 ⌋ + 1$。 排序后按这一公式加权求和即可。
     * 时间复杂度 O(n + ／\Sigma／ log ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 word 的长度，而 \Sigma 是字符串 word 中出现的字母集合。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3016.Minimum%20Number%20of%20Pushes%20to%20Type%20Word%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumPushes(String word) {
                int[] cnt = new int[26];
                for (int i = 0; i < word.length(); ++i) {
                    // 1. cnt 以 word.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[word.charAt(i) - 'a'];
                }
                // 2. 先确定 cnt 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(cnt);
                int ans = 0;
                for (int i = 0; i < 26; ++i) {
                    // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 3 → 4。
                    ans += (i / 8 + 1) * cnt[26 - i - 1];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 计数表
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3001_3100/s3016_minimum_number_of_pushes_to_type_word_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minimumPushes(String word) {
                var count = new int[26];
                var l = word.length();
                for (var i = 0; i < l; ++i) {
                    // 1. count 以 word.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++count[word.charAt(i) - 'a'];
                }
                int j = 8;
                int result = 0;
                while (true) {
                    var mi = 0;
                    for (var i = 0; i < 26; ++i) {
                        if (count[mi] < count[i]) {
                            mi = i;
                        }
                    }
                    if (count[mi] == 0) {
                        break;
                    }
                    // 2. 样例 1 中，观察本行执行后 result 的变化（节选）  1 → 2 → 3 → 4。
                    result += (j / 8) * count[mi];
                    count[mi] = 0;
                    ++j;
                }
                return result;
            }
        }
    }

    /**
     * 解法 3 · 优先队列、哈希表、队列
     * 按操作计，时间 O(L+H log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3016.java
     */
    public static class Method3 {
        public static class Solution {
        public int minimumPushes(String word) {
            Map<Character, Integer> map = new HashMap<>();
            for (char c : word.toCharArray()) {
                // 1. 查 map 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                map.put(c, map.getOrDefault(c, 0) + 1);
            }
            PriorityQueue<Map.Entry<Character, Integer>> maxHeap =
                    new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());
            for (Map.Entry<Character, Integer> entry : map.entrySet()) {
                maxHeap.offer(entry);
            }
            int[] possibleSets = new int[] {1, 2, 3, 4};
            int digitsLength = 8; // a total of 8 digits that can be assigned
            Map<Character, Integer> assigned = new HashMap<>();
            for (int j = 0; j < possibleSets.length && !maxHeap.isEmpty(); j++) {
                for (int i = 0; i < digitsLength && !maxHeap.isEmpty(); i++) {
                    Map.Entry<Character, Integer> curr = maxHeap.poll();
                    // 2. 样例 1 中，观察本行执行后 assigned 的变化（节选）  {a:1} → {a:1,e:1} → {a:1,d:1,e:1} → {a:1,c:1,d:1,e:1}。
                    assigned.put(curr.getKey(), possibleSets[j]);
                }
            }
            int ans = 0;
            for (Map.Entry<Character, Integer> entry : map.entrySet()) {
                ans += entry.getValue() * assigned.get(entry.getKey());
            }
            return ans;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3016, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3016,\"name\":\"minimumPushes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcde\"],\"expected\":5},{\"inputs\":[\"xyzxyzxyzxyz\"],\"expected\":12},{\"inputs\":[\"aabbccddeeffgghhiiiiii\"],\"expected\":24}]}";
}
