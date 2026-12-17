package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 2864 · 最大二进制奇数 / Maximum Odd Binary Number · Easy
 * 配套笔记  ../LT_2864_贪心_最大二进制奇数.md
 * 手算样例 1（参数列表 → 参考结果）  ["010"] → "001"
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1676
 * https://leetcode.cn/problems/maximum-odd-binary-number/
 * 贪心、排序、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2864.Maximum%20Odd%20Binary%20Number/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-odd-binary-number.md
 */
public class LT2864MaximumOddBinaryNumber {
    public String maximumOddBinaryNumber(String s) {
        return new Method1.Solution().maximumOddBinaryNumber(s);
    }

    public String maximumOddBinaryNumberV2(String s) {
        return new Method2.Solution().maximumOddBinaryNumber(s);
    }

    public String maximumOddBinaryNumberV3(String s) {
        return new Method3.Solution().maximumOddBinaryNumber(s);
    }

    /**
     * 解法 1 · 贪心
     * 奇数二进制数末位必须为 $1$，其余 $1$ 放在高位才能最大。统计 $1$ 的个数后，将 $cnt-1$ 个 $1$ 置于开头，中间填 $0$，末尾再放一个 $1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2864.Maximum%20Odd%20Binary%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String maximumOddBinaryNumber(String s) {
                int cnt = s.length() - s.replace("1", "").length();
                return "1".repeat(cnt - 1) + "0".repeat(s.length() - cnt) + "1";
            }
        }
    }

    /**
     * 解法 2 · 排序
     * A binary number is odd if and only if its last bit is `1`. To maximize the number, we want as many `1`s as possible in the higher-order positions (leftmost). We can sort the string in descending order to push all `1`s to the front. Then, we swap one `1` to the last position to ensure the number is odd. Since we sorted in descending order, the rightmost `1` is easy to find.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-odd-binary-number.md
     */
    public static class Method2 {
        public static class Solution {
            public String maximumOddBinaryNumber(String s) {
                char[] arr = s.toCharArray();
                // 1. 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(arr);
                reverse(arr);

                int n = arr.length;
                int i = n - 1;

                while (i >= 0 && arr[i] == '0') {
                    i--;
                }

                char temp = arr[i];
                arr[i] = arr[n - 1];
                arr[n - 1] = temp;

                return new String(arr);
            }

            private void reverse(char[] arr) {
                // 2. right 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int left = 0, right = arr.length - 1;
                while (left < right) {
                    char temp = arr[left];
                    arr[left++] = arr[right];
                    arr[right--] = temp;
                }
            }
        }
    }

    /**
     * 解法 3 · 双指针
     * We can rearrange the string in-place using a two-pointer technique similar to the partition step in quicksort. We move all `1`s to the left side of the array, then swap one `1` to the last position. This achieves the same result as sorting but with a single O(n) pass.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-odd-binary-number.md
     */
    public static class Method3 {
        public static class Solution {
            public String maximumOddBinaryNumber(String s) {
                char[] arr = s.toCharArray();
                int left = 0;

                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] == '1') {
                        char temp = arr[left];
                        arr[left] = arr[i];
                        arr[i] = temp;
                        left++;
                    }
                }

                char temp = arr[left - 1];
                arr[left - 1] = arr[arr.length - 1];
                arr[arr.length - 1] = temp;

                return new String(arr);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2864, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2864,\"name\":\"maximumOddBinaryNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"010\"],\"expected\":\"001\"},{\"inputs\":[\"0101\"],\"expected\":\"1001\"}]}";
}
