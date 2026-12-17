package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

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
 * LeetCode 2390 · 从字符串中移除星号 / Removing Stars From a String · Medium
 * 配套笔记  ../LT_2390_栈与队列_从字符串中移除星号.md
 * 星号删除最近的有效字符。
 * 手算样例 1（参数列表 → 参考结果）  ["leet**cod*e"] → "lecoe"
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #399
 * https://leetcode.cn/problems/removing-stars-from-a-string/
 * 栈模拟、双指针、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2390.Removing%20Stars%20From%20a%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/removing-stars-from-a-string.md
 */
public class LT2390RemovingStarsFromAString {
    public String removeStars(String s) {
        return new Method1.Solution().removeStars(s);
    }

    public String removeStarsV2(String s) {
        return new Method2.Solution().removeStars(s);
    }

    public String removeStarsV3(String s) {
        return new Method3.Solution().removeStars(s);
    }

    /**
     * 解法 1 · 栈模拟
     * 每个星号删除其左侧最近的非星号。 $n ≤ 10^5$，模拟多次扫描字符串会重复移动。 栈中只保留尚未被删的字母：遇字母入栈，遇星号弹栈。最后拼接即为结果。 我们可以使用栈模拟操作过程。遍历字符串 $s$，如果当前字符不是星号，则将其入栈；如果当前字符是星号，则将栈顶元素出栈。 最后我们将栈中元素拼接成字符串返回即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2390.Removing%20Stars%20From%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String removeStars(String s) {
                // 每个星号删除其左侧最近的非星号。 n \le 10^5，模拟多次扫描字符串会重复移动。 栈中只保留尚未被删的字母：遇字母入栈，遇星号弹栈。最后拼接即为结果。
                StringBuilder ans = new StringBuilder();
                for (int i = 0; i < s.length(); ++i) {
                    if (s.charAt(i) == '*') {
                        ans.deleteCharAt(ans.length() - 1);
                    } else {
                        ans.append(s.charAt(i));
                    }
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * We can avoid extra space by using the input array itself. A left pointer `l` tracks where the next valid character should be placed, while a right pointer `r` scans through the string. For stars, we decrement `l` to "undo" the last character. For regular characters, we write them at position `l` and increment `l`. The result is the substring from `0` to `l`.
     * 时间: O(n) 空间: O(1) or O(n) depending on the language.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/removing-stars-from-a-string.md
     */
    public static class Method2 {
        public static class Solution {
            public String removeStars(String s) {
                char[] arr = s.toCharArray();
                int l = 0;

                for (int r = 0; r < arr.length; r++) {
                    if (arr[r] == '*') {
                        l--;
                    } else {
                        arr[l] = arr[r];
                        // 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 2 → 3 → 4。
                        l++;
                    }
                }
                return new String(arr, 0, l);
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * Each star removes the closest non-star character to its left. The simplest approach is to simulate this process directly: scan for a star, remove it along with the character before it, then repeat until no more removals are possible. This is straightforward but inefficient because each removal requires rebuilding the string. In the loop, we iterate with index `i` to find each star.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/removing-stars-from-a-string.md
     */
    public static class Method3 {
        public static class Solution {
            public String removeStars(String s) {
                while (true) {
                    boolean flag = false;
                    StringBuilder sb = new StringBuilder(s);
                    for (int i = 1; i < sb.length(); i++) {
                        if (sb.charAt(i) == '*' && sb.charAt(i - 1) != '*') {
                            sb.delete(i - 1, i + 1);
                            flag = true;
                            break;
                        }
                    }
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  "lee*cod*e" → "lecod*e" → "lecoe" → "lecoe"。
                    s = sb.toString();
                    if (!flag) {
                        break;
                    }
                }
                return s;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2390, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2390,\"name\":\"removeStars\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"leet**cod*e\"],\"expected\":\"lecoe\"},{\"inputs\":[\"erase*****\"],\"expected\":\"\"}]}";
}
