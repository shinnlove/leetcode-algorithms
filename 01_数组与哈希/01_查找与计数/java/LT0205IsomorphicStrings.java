package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.Set;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 205 · 同构字符串 / Isomorphic Strings · Easy
 * 配套笔记  ../LT_0205_数组与哈希_同构字符串.md
 * 字符之间要求双向一一映射。
 * 手算样例 1（参数列表 → 参考结果）  ["egg","add"] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #144
 * https://leetcode.cn/problems/isomorphic-strings/
 * 哈希表或数组
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0205.Isomorphic%20Strings/README.md
 */
public class LT0205IsomorphicStrings {
    public boolean isIsomorphic(String s, String t) {
        return new Method1.Solution().isIsomorphic(s, t);
    }

    /**
     * 解法 1 · 哈希表或数组
     * 同构要求 $s$ 与 $t$ 的字符一一对应；仅记录单向映射无法发现多对一。两串等长且字符集有限，一遍扫描即可判定。 为此维护 $d_1,d_2$ 分别记录 $s\to t$ 与 $t\to s$，一旦与已有映射冲突则返回否，否则更新后继续。 我们可以用两个哈希表或数组 $d_1$ 和 $d_2$ 记录 $s$ 和 $t$ 中字符的映射关系。 遍历 $s$ 和 $t$，如果 $d_1$ 和 $d_2$ 中对应的字符映射关系不同，则返回 `false`，否则更新 $d_1$ 和 $d_2$ 中对应的字符映射关系。遍历结束，说明 $s$ 和 $t$ 是同构的，返回 `true`。
     * 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为字符串 s 的长度；而 C 为字符集大小，本题中 C = 256。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0205.Isomorphic%20Strings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isIsomorphic(String s, String t) {
                Map<Character, Character> d1 = new HashMap<>();
                Map<Character, Character> d2 = new HashMap<>();
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    char a = s.charAt(i), b = t.charAt(i);
                    if (d1.containsKey(a) && d1.get(a) != b) {
                        return false;
                    }
                    if (d2.containsKey(b) && d2.get(b) != a) {
                        return false;
                    }
                    // 样例 1 中，观察本行执行后 d1 的变化（节选）  {e:a} → {e:a,g:d} → {e:a,g:d}。
                    d1.put(a, b);
                    d2.put(b, a);
                }
                return true;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 方法一的两张表语义正确，哈希实现带常数开销。字符集大小固定为 $256$，可用数组代替。 把“上次出现的位置”写成同一时间戳：若两字符已记录的下标不同，则映射不一致。
     * L 为所有输入字符总数。字符频次或映射的处理通常期望 O(L)，辅助最多 O(L)；对每条字符串排序的实现可用 O(L log(L+1)) 作上界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0205.Isomorphic%20Strings/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isIsomorphic(String s, String t) {
                int[] d1 = new int[256];
                int[] d2 = new int[256];
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    char a = s.charAt(i), b = t.charAt(i);
                    if (d1[a] != d2[b]) {
                        return false;
                    }
                    d1[a] = i + 1;
                    d2[b] = i + 1;
                }
                return true;
            }
        }
    }

    /**
     * 解法 3 · 哈希表、哈希集合
     * L 为所有输入字符总数。字符频次或映射的处理通常期望 O(L)，辅助最多 O(L)；对每条字符串排序的实现可用 O(L log(L+1)) 作上界。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/17-Hash-Table/2-Advance/0205-isomorphic-strings/src/Solution4.java
     */
    public static class Method3 {
        public static class Solution {

            public boolean isIsomorphic(String s, String t) {
                int n = s.length();
                if (n != t.length()) {
                    return false;
                }
                Set<Character> set = new HashSet<>();
                Map<Character, Character> map = new HashMap<>();
                Character curS;
                Character curT;
                for (int i = 0; i < n; i++) {
                    // 样例 1 中，观察本行执行后 curS 的变化（节选）  e → g → g。
                    curS = s.charAt(i);
                    curT = t.charAt(i);

                    if (map.containsKey(curS)) {
                        if (!curT.equals(map.get(curS))) {
                            return false;
                        }
                    } else {
                        if (set.contains(curT)) {
                            return false;
                        } else {
                            set.add(curT);
                            map.put(curS, curT);
                        }
                    }

                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(205, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":205,\"name\":\"isIsomorphic\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"egg\",\"add\"],\"expected\":true},{\"inputs\":[\"f11\",\"b23\"],\"expected\":false},{\"inputs\":[\"paper\",\"title\"],\"expected\":true}]}";
}
