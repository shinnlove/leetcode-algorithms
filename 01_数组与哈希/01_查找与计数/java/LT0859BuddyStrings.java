package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;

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
 * LeetCode 859 · 亲密字符串 / Buddy Strings · Easy
 * 配套笔记  ../LT_0859_数组与哈希_亲密字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["ab","ba"] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #698
 * https://leetcode.cn/problems/buddy-strings/
 * 字符统计、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0859.Buddy%20Strings/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/859.%20Buddy%20Strings
 */
public class LT0859BuddyStrings {
    public boolean buddyStrings(String s, String goal) {
        return new Method1.Solution().buddyStrings(s, goal);
    }

    public boolean buddyStringsV2(String s, String goal) {
        return new Method2.Solution().buddyStrings(s, goal);
    }

    /**
     * 解法 1 · 字符统计
     * 恰好交换 $s$ 中两个字符后等于 $goal$。长度不同或字母计数不同则不可能。 $n≤ 2· 10^4$，一次扫描数出不同位置即可。 不同位置恰为 $2$ 时，交换这两处即可（计数已保证字母可对齐）。完全相同则需要某个字母出现至少两次，才能做一次无效果交换。 首先，先理解亲密字符串的意思： - 若两个字符串的长度或字符出现的频数不等，一定不是亲密字符串； - 若两个字符串对应位置不相等的字符数量为 2，或者数量为 0 并且字符串存在两个相同字符，则是亲密字符串。 因此，我们先判断两个字符串长度，若不等，直接返回 `false`。 接着，统计两个字符串的字符频数，记为 `cnt1` 和 `cnt2`，若 `cnt1` 不等于 `cnt2`，直接返回 `false`。 然后枚举两个字符串，统计对应位置不相等的字符数量，若为 2，则返回 `true`；若为 0，且字符串存在两个相同字符，则返回 `true`。
     * 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 是字符串 s 或 goal 的长度；而 C 为字符集大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0859.Buddy%20Strings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean buddyStrings(String s, String goal) {
                int m = s.length(), n = goal.length();
                if (m != n) {
                    return false;
                }
                int diff = 0;
                int[] cnt1 = new int[26];
                int[] cnt2 = new int[26];
                for (int i = 0; i < n; ++i) {
                    int a = s.charAt(i), b = goal.charAt(i);
                    // cnt1 以 a - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt1[a - 'a'];
                    ++cnt2[b - 'a'];
                    if (a != b) {
                        ++diff;
                    }
                }
                boolean f = false;
                for (int i = 0; i < 26; ++i) {
                    if (cnt1[i] != cnt2[i]) {
                        return false;
                    }
                    if (cnt1[i] > 1) {
                        f = true;
                    }
                }
                return diff == 2 || (diff == 0 && f);
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/859.%20Buddy%20Strings
     */
    public static class Method2 {
        public static class Solution {
          public boolean buddyStrings(String s, String goal) {
            if (s.length() != goal.length())
              return false;
            if (s.equals(goal) && hasDuplicateLetters(s))
              return true;

            List<Integer> diffIndices = new ArrayList<>();

            for (int i = 0; i < s.length(); ++i)
              if (s.charAt(i) != goal.charAt(i))
                diffIndices.add(i);

            return diffIndices.size() == 2 &&
                s.charAt(diffIndices.get(0)) == goal.charAt(diffIndices.get(1)) &&
                s.charAt(diffIndices.get(1)) == goal.charAt(diffIndices.get(0));
          }

          private boolean hasDuplicateLetters(String s) {
            int[] count = new int[26];
            for (char c : s.toCharArray())
              // count 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
              ++count[c - 'a'];
            return Arrays.stream(count).anyMatch(freq -> freq > 1);
          }
        }
    }


    /**
     * 解法 3 · 哈希集合、字符排序键实现
     * L 为所有输入字符总数。字符频次或映射的处理通常期望 O(L)，辅助最多 O(L)；对每条字符串排序的实现可用 O(L log(L+1)) 作上界。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/28-string/1-Basic/0859-buddy-strings/src/Solution.java
     */
    public static class Method3 {
        public static class Solution {

            public boolean buddyStrings(String A, String B) {
                int alen = A.length();
                int blen = B.length();
                if (alen != blen) {
                    return false;
                }
                if (alen == 0 || alen == 1) {
                    return false;
                }
                List<Integer> indexes = new ArrayList<>();
                for (int i = 0; i < alen; i++) {
                    if (A.charAt(i) != B.charAt(i)) {
                        // 样例 1 中，观察本行执行后 indexes 的变化（节选）  [0] → [0,1]。
                        indexes.add(i);
                        if (indexes.size() > 2) {
                            return false;
                        }
                    }
                }

                if (indexes.size() == 0) {
                    // 说明两个字符串相等，能找到两个一样的字母就可以了
                    Set<Character> set = new HashSet<>();
                    for (Character c : A.toCharArray()) {
                        if (!set.add(c)) {
                            return true;
                        }
                    }
                    return false;
                }

                if (indexes.size() != 2) {
                    return false;
                }
                int index1 = indexes.get(0);
                int index2 = indexes.get(1);
                return A.charAt(index1) == B.charAt(index2) &&
                        A.charAt(index2) == B.charAt(index1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(859, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":859,\"name\":\"buddyStrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"ab\",\"ba\"],\"expected\":true},{\"inputs\":[\"ab\",\"ab\"],\"expected\":false},{\"inputs\":[\"aa\",\"aa\"],\"expected\":true}]}";
}
