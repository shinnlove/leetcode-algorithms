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
 * LeetCode 2824 · 统计和小于目标的下标对数目 / Count Pairs Whose Sum is Less than Target · Easy
 * 配套笔记  ../LT_2824_双指针_统计和小于目标的下标对数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[-1,1,2,3,1],2] → 3
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #588
 * https://leetcode.cn/problems/count-pairs-whose-sum-is-less-than-target/
 * 排序 + 二分查找、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2824.Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2824.%20Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target
 */
public class LT2824CountPairsWhoseSumIsLessThanTarget {
    public int countPairs(List<Integer> nums, int target) {
        return new Method1.Solution().countPairs(nums, target);
    }

    public int countPairsV2(List<Integer> nums, int target) {
        return new Method2.Solution().countPairs(nums, target);
    }

    /**
     * 解法 1 · 排序 + 二分查找
     * $n$ 不大时两重循环亦可，但排序后对每个右端点 $j$ 二分查找满足 $nums[i]+nums[j]<target$ 的 $i$ 的个数，可将比较化为有序前缀上的下界查询。 我们先对数组 $nums$ 进行排序，然后枚举 $j$，在 $[0, j)$ 的范围内使用二分查找第一个大于等于 $target - nums[j]$ 的下标 $i$，那么 $[0, i)$ 的范围内的所有下标 $k$ 都满足条件，因此答案增加 $i$。 遍历结束后，我们返回答案。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2824.Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countPairs(List<Integer> nums, int target) {
                Collections.sort(nums);
                int ans = 0;
                for (int j = 0; j < nums.size(); ++j) {
                    int x = nums.get(j);
                    int i = search(nums, target - x, j);
                    // 1. 本轮对 ans 的贡献是 i。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += i;
                }
                return ans;
            }

            private int search(List<Integer> nums, int x, int r) {
                int l = 0;
                while (l < r) {
                    // 2. 样例 1 中，观察本行执行后 mid 的变化（节选）  0 → 1 → 0 → 1。
                    int mid = (l + r) >> 1;
                    if (nums.get(mid) >= x) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n^2)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2824.%20Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target
     */
    public static class Method2 {
        public static class Solution {
          public int countPairs(List<Integer> nums, int target) {
            int ans = 0;

            for (int i = 0; i < nums.size(); ++i)
              // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
              for (int j = i + 1; j < nums.size(); ++j)
                if (nums.get(i) + nums.get(j) < target)
                  ++ans;

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2824, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2824,\"name\":\"countPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-1,1,2,3,1],2],\"expected\":3},{\"inputs\":[[-6,2,5,-2,-7,-1,3],-2],\"expected\":10}]}";
}
