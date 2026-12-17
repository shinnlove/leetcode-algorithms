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
 * LeetCode 2342 · 数位和相等数对的最大和 / Max Sum of a Pair With Equal Sum of Digits · Medium
 * 01_数组与哈希 / 01_查找与计数 · 全局 #678
 * https://leetcode.cn/problems/max-sum-of-a-pair-with-equal-sum-of-digits/
 * 哈希表、排序、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2342.Max%20Sum%20of%20a%20Pair%20With%20Equal%20Sum%20of%20Digits/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2342.%20Max%20Sum%20of%20a%20Pair%20With%20Equal%20Sum%20of%20Digits
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/302/b/2342.md
 */
public class LT2342MaxSumOfAPairWithEqualSumOfDigits {
    public int maximumSum(int[] nums) {
        return new Method1.Solution().maximumSum(nums);
    }

    public int maximumSumV2(int[] nums) {
        return new Method2.Solution().maximumSum(nums);
    }

    public int maximumSumV3(int[] nums) {
        return new Method3.Solution().maximumSum(nums);
    }

    /**
     * 解法 1 · 哈希表
     * 要在数位和相同的数中选两个使和最大。 $n ≤ 10^5$，不能两两比较。同一数位和只需记住迄今最大值。 遍历时算出数位和 $x$，若 $x$ 已有记录则用「记录值 $+\,v$」更新答案，再把记录改成更大的那个。数位和不超过 $81$，也可用数组代替哈希表。 我们可以用一个哈希表 $d$ 记录每个数位和对应的最大值，初始化一个答案变量 $ans = -1$。 接下来，我们遍历数组 $nums$，对于每个数 $v$，我们计算它的数位和 $x$，如果 $x$ 在哈希表 $d$ 中存在，那么我们就更新答案 $ans = max(ans, d[x] + v)$。然后更新哈希表 $d[x] = max(d[x], v)$。 最后返回答案 $ans$ 即可。 由于 $nums$ 中的元素最大为 $10^9$，因此数位和最大为 $9 × 9 = 81$，我们可以直接定义一个长度为 $100$ 的数组 $d$ 来代替哈希表。
     * 时间复杂度 O(n log M)，空间复杂度 O(D)。其中 n 是数组 nums 的长度，而 M 和 D 分别是数组 nums 中的元素的最大值和数位和的最大值。本题中 M ≤ 10^9， D ≤ 81。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2342.Max%20Sum%20of%20a%20Pair%20With%20Equal%20Sum%20of%20Digits/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumSum(int[] nums) {
                // 要在数位和相同的数中选两个使和最大。 n \le 10^5，不能两两比较。同一数位和只需记住迄今最大值。 遍历时算出数位和 x，若 x 已有记录则用「记录值 +\,v」更新答案，再把记录改成更大的那个。数位和不超过 81，也可用数组代替哈希表。
                int[] d = new int[100];
                int ans = -1;
                for (int v : nums) {
                    int x = 0;
                    for (int y = v; y > 0; y /= 10) {
                        x += y % 10;
                    }
                    if (d[x] > 0) {
                        ans = Math.max(ans, d[x] + v);
                    }
                    d[x] = Math.max(d[x], v);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2342.%20Max%20Sum%20of%20a%20Pair%20With%20Equal%20Sum%20of%20Digits
     */
    public static class Method2 {
        public static class Solution {
          public int maximumSum(int[] nums) {
            final int MAX = 9 * 9; // 999,999,999
            int ans = -1;
            List<Integer>[] count = new List[MAX + 1];

            for (int i = 0; i <= MAX; ++i)
              count[i] = new ArrayList<>();

            for (final int num : nums)
              count[getDigitSum(num)].add(num);

            for (List<Integer> groupNums : count) {
              if (groupNums.size() < 2)
                continue;
              // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
              Collections.sort(groupNums, Collections.reverseOrder());
              ans = Math.max(ans, groupNums.get(0) + groupNums.get(1));
            }

            return ans;
          }

          private int getDigitSum(int num) {
            int digitSum = 0;
            while (num > 0) {
              digitSum += num % 10;
              num /= 10;
            }
            return digitSum;
          }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * n 个整数逐位处理，设最大值 M。时间 O(n log₁₀(M+1))，散列表空间 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/302/b/2342.md
     */
    public static class Method3 {
        public static class Solution {
            public int maximumSum(int[] nums) {
                int ans = -1;
                int[] mx = new int[82]; // 至多 9 个 9 相加
                Arrays.fill(mx, Integer.MIN_VALUE);
                for (int num : nums) { // 枚举 num = nums[j]
                    int s = 0; // num 的数位和
                    for (int x = num; x > 0; x /= 10) { // 枚举 num 的每个数位
                        s += x % 10;
                    }
                    ans = Math.max(ans, mx[s] + num); // 左边找一个数位和也为 s 的最大的 nums[i]
                    mx[s] = Math.max(mx[s], num); // 维护数位和等于 s 的最大元素
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2342, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2342,\"name\":\"maximumSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[18,43,36,13,7]],\"expected\":54},{\"inputs\":[[10,12,19,14]],\"expected\":-1}]}";
}
