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
 * LeetCode 1013 · 将数组分成和相等的三个部分 / Partition Array Into Three Parts With Equal Sum · Easy
 * 配套笔记  ../LT_1013_贪心_将数组分成和相等的三个部分.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,2,1,-6,6,-7,9,1,2,0,1]] → true
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1652
 * https://leetcode.cn/problems/partition-array-into-three-parts-with-equal-sum/
 * 遍历求和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1013.Partition%20Array%20Into%20Three%20Parts%20With%20Equal%20Sum/README.md
 */
public class LT1013PartitionArrayIntoThreePartsWithEqualSum {
    public boolean canThreePartsEqualSum(int[] arr) {
        return new Method1.Solution().canThreePartsEqualSum(arr);
    }

    /**
     * 解法 1 · 遍历求和
     * 枚举两处切割点使三段和相等需要 $O(n^2)$，数组长度通常达 $10^4$ 量级，应当避免双重扫描。三段相等当且仅当总和能被 $3$ 整除，且存在至少三段各自累加到 $s=sum/3$。 从左到右累加，每达到一次 $s$ 就重置并计数。多出来的段可以并入最后一部分，因此计数不少于 $3$ 即可，而不必恰好切在两个固定下标。 先判断总和模 $3$，再用一次遍历维护当前段和与段数。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1013.Partition%20Array%20Into%20Three%20Parts%20With%20Equal%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canThreePartsEqualSum(int[] arr) {
                int s = Arrays.stream(arr).sum();
                if (s % 3 != 0) {
                    return false;
                }
                s /= 3;
                int cnt = 0, t = 0;
                for (int x : arr) {
                    t += x;
                    if (t == s) {
                        // 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 2 → 3。
                        cnt++;
                        t = 0;
                    }
                }
                return cnt >= 3;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1013, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1013,\"name\":\"canThreePartsEqualSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,2,1,-6,6,-7,9,1,2,0,1]],\"expected\":true},{\"inputs\":[[0,2,1,-6,6,7,9,-1,2,0,1]],\"expected\":false},{\"inputs\":[[3,3,6,5,-2,2,5,1,-9,4]],\"expected\":true}]}";
}
