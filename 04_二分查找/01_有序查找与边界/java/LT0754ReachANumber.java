package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 754 · 到达终点数字 / Reach a Number · Medium
 * 配套笔记  ../LT_0754_二分查找_到达终点数字.md
 * 手算样例 1（参数列表 → 参考结果）  [2] → 3
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1401
 * https://leetcode.cn/problems/reach-a-number/
 * 数学分析
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0754.Reach%20a%20Number/README.md
 */
public class LT0754ReachANumber {
    public int reachNumber(int target) {
        return new Method1.Solution().reachNumber(target);
    }

    /**
     * 解法 1 · 数学分析
     * 第 $i$ 步必须走 $i$，方向自选，求到达 $target$ 的最少步数。目标可达 $10^9$，搜索步数序列不可行。 方向关于原点对称，可先取绝对值。连续向右走 $k$ 步到达三角数 $s$；若 $s-target$ 为偶数，把其中 $\frac{s-target}{2}$ 这一步反向即可，步数不变。 增大 $k$ 直到 $s≥ target$ 且差为偶数。 $k$ 为 $O(\sqrt{|target|})$。
     * 时间复杂度 O(√{ ／ target ／ })，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0754.Reach%20a%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int reachNumber(int target) {
                target = Math.abs(target);
                int s = 0, k = 0;
                while (true) {
                    if (s >= target && (s - target) % 2 == 0) {
                        return k;
                    }
                    ++k;
                    // 本轮对 s 的贡献是 k。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += k;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(754, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":754,\"name\":\"reachNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2],\"expected\":3},{\"inputs\":[3],\"expected\":2}]}";
}
