package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 611 · 有效三角形的个数 / Valid Triangle Number · Medium
 * 配套笔记  ../LT_0611_双指针_有效三角形的个数.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,2,3,4]] → 3
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #561
 * https://leetcode.cn/problems/valid-triangle-number/
 * 排序 + 二分查找、枚举最短边 + 同向双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0611.Valid%20Triangle%20Number/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/611.md
 */
public class LT0611ValidTriangleNumber {
    public int triangleNumber(int[] nums) {
        return new Method1.Solution().triangleNumber(nums);
    }

    public int triangleNumberV2(int[] nums) {
        return new Method2.Solution().triangleNumber(nums);
    }

    /**
     * 解法 1 · 排序 + 二分查找
     * 三重循环枚举边在 $n≤ 10^3$ 时尚可，但可压到 $O(n^2 log n)$。排序后 $a≤ b≤ c$ 只需 $a+b>c$。 固定较小两边 $i,j$，在右侧二分第一处 $≥ nums[i]+nums[j]$ 的位置，其间下标都可作为第三边。 一个有效三角形需要满足：任意两边之和大于第三边。即： $$a + b \gt c \tag{1}$$ $$a + c \gt b \tag{2}$$ $$b + c \gt a \tag{3}$$ 如果我们将边按从小到大顺序排列，即 $a ≤ b ≤ c$，那么显然 (2)(3) 成立，我们只需要确保 (1) 也成立，就可以形成一个有效三角形。
     * 时间复杂度 O(n^2 log n)，空间复杂度 O(log n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0611.Valid%20Triangle%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int triangleNumber(int[] nums) {
                // 三重循环枚举边在 n\le 10^3 时尚可，但可压到 O(n^2 \log n)。排序后 a\le b\le c 只需 a+b>c。 固定较小两边 i,j，在右侧二分第一处 \ge nums[i]+nums[j] 的位置，其间下标都可作为第三边。
                // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                int ans = 0;
                for (int i = 0, n = nums.length; i < n - 2; ++i) {
                    // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n - 1; ++j) {
                        int left = j + 1, right = n;
                        while (left < right) {
                            // 3. 样例 1 中，观察本行执行后 mid 的变化（节选）  3 → 2 → 3 → 3。
                            int mid = (left + right) >> 1;
                            if (nums[mid] >= nums[i] + nums[j]) {
                                right = mid;
                            } else {
                                left = mid + 1;
                            }
                        }
                        // 4. 本轮对 ans 的贡献是 left - j - 1。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += left - j - 1;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举最短边 + 同向双指针
     * - 时间复杂度：$O(n^2)$，其中 $n$ 为 $nums$ 的长度。 - 空间复杂度：$O(1)$。忽略排序的栈开销。 枚举最短边 $a$，问题变成计算满足 $c-b<a$ 的 $(b,c)$ 个数。 这个条件意味着，当 $a$ 固定不变时，$b$ 和 $c$ 不能隔太远。 这可以用同向双指针解决，原理见 滑动窗口【基础算法精讲 03】。 1. 枚举 $a=nums[i]$，其中 $i=0,1,2,\ldots,n-3$。 2. 如果 $a=0$，则跳过。 3. 现在计算，对于 $k=i+2,i+3,\ldots,n-1$，有多少个符合要求的 $j$？。 4. 枚举 $k$ 的同时，维护指针 $j$，初始值为 $i+1$。 5. 如果发现 $nums[k]-nums[j]≥ a$，说明 $b$ 和 $c$ 隔太远了，那么把 $j$ 不断加一，直到 $c-b<a$，也就是 $nums[k]-nums[j]< a$ 为止。
     * 固定一边后另两指针单调移动。排序 O(n log n)，扫描 O(n²)，排序工作空间最多 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/611.md
     */
    public static class Method2 {
        public static class Solution {
            public int triangleNumber(int[] nums) {
                // 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                int n = nums.length;
                int ans = 0;
                for (int i = 0; i < n - 2; i++) {
                    int a = nums[i];
                    if (a == 0) { // 三角形的边不能是 0
                        continue;
                    }
                    int j = i + 1;
                    for (int k = i + 2; k < n; k++) {
                        while (nums[k] - nums[j] >= a) {
                            j++;
                        }
                        // 如果 a=nums[i] 和 c=nums[k] 固定不变
                        // 那么 b 可以是 nums[j],nums[j+1],...,nums[k-1]，一共有 k-j 个
                        ans += k - j;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 计数表
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0611_valid_triangle_number/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int triangleNumber(int[] nums) {
                int n;
                int max = 0;
                int[] count = new int[1001];
                for (int i : nums) {
                    // 1. count 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    count[i]++;
                    max = Math.max(max, i);
                }
                count[0] = 0;
                int idx = 0;
                for (int i = 1; i <= max; ++i) {
                    for (int j = 0; j < count[i]; ++j, ++idx) {
                        nums[idx] = i;
                    }
                    count[i] += count[i - 1];
                }
                n = idx;
                int r = 0;
                for (int i = 0; i < n - 2; ++i) {
                    // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n - 1; ++j) {
                        if (nums[i] + nums[j] > max) {
                            // 3. 样例 1 中，观察本行执行后 r 的变化（节选）  2 → 3。
                            r += (n - j) * (n - j - 1) / 2;
                            break;
                        }
                        r += count[nums[i] + nums[j] - 1] - j - 1;
                    }
                }
                return r;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(611, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":611,\"name\":\"triangleNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,2,3,4]],\"expected\":3},{\"inputs\":[[4,2,3,4]],\"expected\":4}]}";
}
