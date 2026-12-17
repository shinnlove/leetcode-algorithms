package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 3605 · 数组的最小稳定性因子 / Minimum Stability Factor of Array · Hard
 * 配套笔记  ../LT_3605_二分查找_数组的最小稳定性因子.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,5,10],1] → 1
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1881
 * https://leetcode.cn/problems/minimum-stability-factor-of-array/
 * 二分答案与区间 GCD
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-stability-factor-of-array.cpp
 */
public class LT3605MinimumStabilityFactorOfArray {
    public int minStable(int[] nums,int maxC) {
        return new Method1.Solution().minStable(nums, maxC);
    }

    /**
     * 解法 1 · 二分答案与区间 GCD
     * 对候选长度 L 检查每个 L+1 窗口。GCD 大于 1 的坏窗口必须被修改，从左到右选择其右端点可同时覆盖最多后续窗口。
     * 时间 O(nlogn * logr)，空间 O(nlogn)
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-stability-factor-of-array.cpp
     */
    public static class Method1 {
        public static class Solution {
            private int gcd(int x,int y){while(y!=0){int t=x%y;x=y;y=t;}return x;}
            public int minStable(int[] nums,int maxC){
                int n=nums.length,K=32-Integer.numberOfLeadingZeros(n);int[][] st=new int[K][n];st[0]=nums.clone();
                for(int k=1;k<K;k++)for(int i=0;i+(1<<k)<=n;i++)st[k][i]=gcd(st[k-1][i],st[k-1][i+(1<<(k-1))]);
                int lo=0,hi=n;while(lo<hi){int m=(lo+hi)/2,len=m+1,k=31-Integer.numberOfLeadingZeros(len),edits=0;
                    for(int i=0;i+len<=n;){int g=gcd(st[k][i],st[k][i+len-(1<<k)]);if(g>1){edits++;i+=len;}else i++;}
                    // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                    if(edits<=maxC)hi=m;else lo=m+1;
                }return lo;
            }
        }
    }


    /**
     * 解法 2 · 优化前
     * 一个月前，出过类似的题目 3574. 最大子数组 GCD 分数。 看到最小化最大值，想到二分答案。关于二分算法的原理，请看 二分查找 红蓝染色法【基础算法精讲 04】。 原问题转化成一个判定性问题： - 给定上界 $upper$，能否通过至多 $maxC$ 次修改，让 $nums$ 的稳定性因子（最长稳定子数组的长度）不超过 $upper$？ 如果可以做到，说明答案 $≤ upper$（上界可能更小），否则答案 $> upper$（上界必须增大）。这也是为什么我们可以二分答案。 前置知识：LogTrick 入门教程。 遍历 $nums$，遍历到 $nums[i]$ 时，计算以 $i$ 为右端点的所有子数组的最大公因数（GCD）。对于 GCD $≥ 2$ 的以 $i$ 为右端点的最长子数组，如果其长度 $> upper$，那么必须修改。 修改谁呢？ 如果修改 $i$ 左边的元素，那么 $nums[i]$ 可能与后续元素组成不符合要求的子数组。
     * 时间复杂度：O(nlog Ulog M)，其中 n 是 nums 的长度，U=max(nums)，M=n/maxC。每次二分是 O(nlog U)。外层循环每次会增加一个区间，这个区间在整个算法过程中，要么合并到其他区间中（消失啦），要么其 GCD 一共减少 O(log U) 次，所以每个区间的 GCD 的计算过程会贡献 O(log U) 个循环次数，所以每次二分的循环次数是 O(nlog U)。 空间复杂度：O(log U)。intervals 的长度为 O(log U)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/160/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minStable(int[] nums, int maxC) {
                int left = -1;
                int right = nums.length / (maxC + 1);
                while (left + 1 < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = left + (right - left) / 2;
                    if (check(nums, maxC, mid)) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        left = mid;
                    }
                }
                return right;
            }

            private boolean check(int[] nums, int maxC, int upper) {
                List<int[]> intervals = new ArrayList<>(); // 每个元素是 (子数组 GCD，最小左端点)
                for (int i = 0; i < nums.length; i++) {
                    int x = nums[i];

                    // 计算以 i 为右端点的子数组 GCD
                    for (int[] interval : intervals) {
                        interval[0] = gcd(interval[0], x);
                    }
                    // nums[i] 单独一个数作为子数组
                    intervals.add(new int[]{x, i});

                    // 去重（合并 GCD 相同的区间）
                    int idx = 1;
                    for (int j = 1; j < intervals.size(); j++) {
                        if (intervals.get(j)[0] != intervals.get(j - 1)[0]) {
                            intervals.set(idx, intervals.get(j));
                            idx++;
                        }
                    }
                    intervals.subList(idx, intervals.size()).clear();

                    // intervals 的性质：越靠左，GCD 越小

                    // 我们只关心 GCD >= 2 的子数组
                    if (intervals.get(0)[0] == 1) {
                        intervals.remove(0);
                    }

                    // intervals[0] 的 GCD >= 2 且最长，取其区间左端点作为子数组的最小左端点
                    if (!intervals.isEmpty() && i - intervals.get(0)[1] + 1 > upper) {
                        if (maxC == 0) {
                            return false;
                        }
                        maxC--;
                        intervals.clear(); // 修改后 GCD 均为 1，直接清空
                    }
                }
                return true;
            }

            private int gcd(int a, int b) {
                while (a != 0) {
                    int tmp = a;
                    a = b % a;
                    b = tmp;
                }
                return b;
            }
        }
    }


    /**
     * 解法 3 · 二分查找、位掩码
     * 按操作计，时间 O(L+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3601_3700/s3605_minimum_stability_factor_of_array/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int minStable(int[] nums, int maxC) {
                int n = nums.length;
                int cnt = 0;
                int idx = 0;
                while (idx < n) {
                    // 1. 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 2 → 3。
                    cnt += nums[idx] >= 2 ? 1 : 0;
                    idx++;
                }
                if (cnt <= maxC) {
                    return 0;
                }
                int[] logs = new int[n + 1];
                int maxLog = 0;
                int temp = n;
                while (temp > 0) {
                    maxLog++;
                    temp >>= 1;
                }
                int[][] table = new int[maxLog + 1][n];
                buildLogs(logs, n);
                buildTable(table, nums, n, maxLog);
                return binarySearch(nums, maxC, n, logs, table);
            }

            private void buildLogs(int[] logs, int n) {
                int i = 2;
                while (i <= n) {
                    logs[i] = logs[i >> 1] + 1;
                    i++;
                }
            }

            private void buildTable(int[][] table, int[] nums, int n, int maxLog) {
                System.arraycopy(nums, 0, table[0], 0, n);
                int level = 1;
                while (level <= maxLog) {
                    int start = 0;
                    while (start + (1 << level) <= n) {
                        table[level][start] =
                                gcd(table[level - 1][start], table[level - 1][start + (1 << (level - 1))]);
                        start++;
                    }
                    level++;
                }
            }

            private int binarySearch(int[] nums, int maxC, int n, int[] logs, int[][] table) {
                int left = 1;
                int right = n;
                int result = n;
                while (left <= right) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = left + ((right - left) >> 1);
                    boolean valid = isValid(nums, maxC, mid, logs, table);
                    result = valid ? mid : result;
                    int newLeft = valid ? left : mid + 1;
                    int newRight = valid ? mid - 1 : right;
                    left = newLeft;
                    right = newRight;
                }
                return result;
            }

            private boolean isValid(int[] arr, int limit, int segLen, int[] logs, int[][] table) {
                int n = arr.length;
                int window = segLen + 1;
                int cuts = 0;
                int prevCut = -1;
                int pos = 0;
                while (pos + window - 1 < n && cuts <= limit) {
                    int rangeGcd = getRangeGcd(pos, pos + window - 1, logs, table);
                    if (rangeGcd >= 2) {
                        boolean shouldCut = prevCut < pos;
                        cuts += shouldCut ? 1 : 0;
                        prevCut = shouldCut ? pos + window - 1 : prevCut;
                    }
                    pos++;
                }
                return cuts <= limit;
            }

            private int getRangeGcd(int left, int right, int[] logs, int[][] table) {
                int k = logs[right - left + 1];
                return gcd(table[k][left], table[k][right - (1 << k) + 1]);
            }

            private int gcd(int a, int b) {
                return b == 0 ? a : gcd(b, a % b);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3605, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3605,\"name\":\"minStable\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,10],1],\"expected\":1},{\"inputs\":[[2,6,8],2],\"expected\":1},{\"inputs\":[[2,4,9,6],1],\"expected\":2}]}";
}
