package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 2401 · 最长优雅子数组 / Longest Nice Subarray · Medium
 * 配套笔记  ../LT_2401_滑动窗口_最长优雅子数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,8,48,10]] → 3
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #846
 * https://leetcode.cn/problems/longest-nice-subarray/
 * 双指针、逐项迭代、暴力枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2401.Longest%20Nice%20Subarray/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2401.%20Longest%20Nice%20Subarray
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/309/c/README.md
 */
public class LT2401LongestNiceSubarray {
    public int longestNiceSubarray(int[] nums) {
        return new Method1.Solution().longestNiceSubarray(nums);
    }

    public int longestNiceSubarrayV2(int[] nums) {
        return new Method2.Solution().longestNiceSubarray(nums);
    }

    public int longestNiceSubarrayV3(int[] nums) {
        return new Method3.Solution().longestNiceSubarray(nums);
    }

    /**
     * 解法 1 · 双指针
     * 枚举全部子数组再检查两两按位与是否为 $0$，子数组有 $O(n^2)$ 个， $n ≤ 10^5$ 无法通过。对每个右端点向左扫描，最坏仍是平方级。 「任意两数按位与为 $0$」等价于各数置 $1$ 的二进制位互不重叠，因此窗口内所有数的按位或即可作为占用位集合。窗口一旦与新元素冲突，必须从左侧移出元素直至冲突消失，故左端点单调右移。 用 $mask$ 维护窗口按位或，右指针扫描；冲突时用异或撤销左端元素。每个下标进出窗口至多一次，即可在线性时间内得到最长合法窗口。 根据题目描述，子数组的每个元素的二进制位上的 $1$ 的位置不能相同，这样才能保证任意两个元素的按位与结果为 $0$。 因此，我们可以使用双指针 $l$ 和 $r$ 维护一个滑动窗口，使得窗口内的元素满足题目条件。 我们用一个变量 $mask$ 来表示窗口内的元素的按位或的结果，接下来，遍历数组的每个元素。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2401.Longest%20Nice%20Subarray/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestNiceSubarray(int[] nums) {
                // 枚举全部子数组再检查两两按位与是否为 0，子数组有 O(n^2) 个， n \le 10^5 无法通过。对每个右端点向左扫描，最坏仍是平方级。 「任意两数按位与为 0」等价于各数置 1 的二进制位互不重叠，因此窗口内所有数的按位或即可作为占用位集合。窗口一旦与新元素冲突，必须从左侧移出元素直至冲突消失，故左端点单调右移。 用 mask 维护窗口按位或，右指针扫描；冲突时用异或撤销左端元素。每个下标进出窗口至多一次，即可在线性时间内得到最长合法窗口。
                int ans = 0, mask = 0;
                for (int l = 0, r = 0; r < nums.length; ++r) {
                    while ((mask & nums[r]) != 0) {
                        // 1. 样例 1 中，观察本行执行后 mask 的变化（节选）  0 → 56 → 48。
                        mask ^= nums[l++];
                    }
                    mask |= nums[r];
                    // 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                    ans = Math.max(ans, r - l + 1);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2401.%20Longest%20Nice%20Subarray
     */
    public static class Method2 {
        public static class Solution {
          public int longestNiceSubarray(int[] nums) {
            int ans = 0;
            int used = 0;

            for (int l = 0, r = 0; r < nums.length; ++r) {
              while ((used & nums[r]) > 0)
                used ^= nums[l++];
              used |= nums[r];
              // 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
              ans = Math.max(ans, r - l + 1);
            }

            return ans;
          }
        }
    }

    /**
     * 解法 3 · 暴力枚举
     * 子数组中任意两个数按位与均为 $0$，意味着任意两个数对应的集合的交集为空（见 从集合论到位运算，常见位运算技巧分类总结）。 这意味着子数组中的从低到高的第 $i$ 个比特位上，至多有一个比特 $1$，其余均为比特 $0$。例如子数组不可能有两个奇数（最低位为 $1$)，否则这两个数按位与是大于 $0$ 的。 根据鸽巢原理（抽屉原理），在本题数据范围下，优雅子数组的长度不会超过 $30$。例如子数组为 $[2^0,2^1,2^2,…,2^{29}]$，我们无法再加入一个数 $x$，使 $x$ 与子数组中的任何一个数按位与均为 $0$。 既然长度不会超过 $30$，直接暴力枚举子数组的右端点 $i$ 即可。 代码实现时，可以把在子数组中的元素按位或起来（求并集），这样可以 $O(1)$ 判断当前元素是否与前面的元素按位与的结果为 $0$（交集为空）。
     * 向前枚举直至发生冲突，至多容纳 W 个互不相交的非零位集合。时间 O(nW)，辅助 O(1)，题面 W≤30。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/309/c/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int longestNiceSubarray(int[] nums) {
                int ans = 0;
                for (int i = 0; i < nums.length; i++) { // 枚举子数组右端点 i
                    int or = 0;
                    int j = i;
                    while (j >= 0 && (or & nums[j]) == 0) { // nums[j] 与子数组中的任意元素 AND 均为 0
                        or |= nums[j--]; // 加到子数组中
                    }
                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, i - j);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2401, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2401,\"name\":\"longestNiceSubarray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,8,48,10]],\"expected\":3},{\"inputs\":[[3,1,5,11,13]],\"expected\":1}]}";
}
