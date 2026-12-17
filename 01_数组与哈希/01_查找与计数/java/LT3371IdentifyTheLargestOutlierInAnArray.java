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
 * LeetCode 3371 · 识别数组中的最大异常值 / Identify the Largest Outlier in an Array · Medium
 * 配套笔记  ../LT_3371_数组与哈希_识别数组中的最大异常值.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,5,10]] → 10
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #591
 * https://leetcode.cn/problems/identify-the-largest-outlier-in-an-array/
 * 哈希表 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3371.Identify%20the%20Largest%20Outlier%20in%20an%20Array/README.md
 */
public class LT3371IdentifyTheLargestOutlierInAnArray {
    public int getLargestOutlier(int[] nums) {
        return new Method1.Solution().getLargestOutlier(nums);
    }

    /**
     * 解法 1 · 哈希表 + 枚举
     * 数组由若干普通元素、它们的和、以及一个异常值构成。 $n ≤ 10^5$，枚举异常值并 $O(1)$ 验证。 总和为 $s$。若 $x$ 是异常值，则 $s-x$ 必须是偶数，且 $(s-x)/2$ 作为「和」必须在其余元素中出现。 哈希表计频率：当「和」等于 $x$ 时需至少两份。取满足条件的最大 $x$。 我们用一个哈希表 $cnt$ 记录数组 $nums$ 中每个元素出现的次数。 接下来，我们枚举数组 $nums$ 中的每个元素 $x$ 作为可能的异常值，对于每个 $x$，我们计算数组 $nums$ 中除了 $x$ 之外的所有元素的和 $t$，如果 $t$ 不是偶数，或者 $t$ 的一半不在 $cnt$ 中，那么 $x$ 不满足条件，我们跳过这个 $x$。否则，如果 $x$ 不等于 $t$ 的一半，或者 $x$ 在 $cnt$ 中出现的次数大于 $1$，那么 $x$ 是一个可能的异常值，我们更新答案。 枚举结束后，返回答案即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3371.Identify%20the%20Largest%20Outlier%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int getLargestOutlier(int[] nums) {
                // 数组由若干普通元素、它们的和、以及一个异常值构成。 n \le 10^5，枚举异常值并 O(1) 验证。 总和为 s。若 x 是异常值，则 s-x 必须是偶数，且 (s-x)/2 作为「和」必须在其余元素中出现。 哈希表计频率：当「和」等于 x 时需至少两份。取满足条件的最大 x。
                int s = 0;
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int x : nums) {
                    // 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                    cnt.merge(x, 1, Integer::sum);
                }
                // 2. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = Integer.MIN_VALUE;
                for (Map.Entry<Integer,Integer> e : cnt.entrySet()) {
                    int x = e.getKey(), v = e.getValue();
                    int t = s - x;
                    if (t % 2 != 0 || !cnt.containsKey(t / 2)) {
                        continue;
                    }
                    if (x != t / 2 || v > 1) {
                        // 3. ans 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                        ans = Math.max(ans, x);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 计数表
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3301_3400/s3371_identify_the_largest_outlier_in_an_array/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int getLargestOutlier(int[] nums) {
                int[] cnt = new int[2001];
                int sum = 0;
                for (int i : nums) {
                    // 1. 本轮对 sum 的贡献是 i。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += i;
                    cnt[i + 1000]++;
                }
                for (int i = cnt.length - 1; i >= 0; --i) {
                    int j = i - 1000;
                    if (cnt[i] == 0) {
                        continue;
                    }
                    sum -= j;
                    int csum = (sum >> 1) + 1000;
                    // 2. cnt 以 i 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    cnt[i]--;
                    if (sum % 2 == 0 && csum >= 0 && csum < cnt.length && cnt[csum] > 0) {
                        return j;
                    }
                    // 3. 本轮对 sum 的贡献是 j。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += j;
                    cnt[i]++;
                }
                return 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3371, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3371,\"name\":\"getLargestOutlier\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,5,10]],\"expected\":10},{\"inputs\":[[-2,-1,-3,-6,4]],\"expected\":4},{\"inputs\":[[1,1,1,1,1,5,5]],\"expected\":5}]}";
}
