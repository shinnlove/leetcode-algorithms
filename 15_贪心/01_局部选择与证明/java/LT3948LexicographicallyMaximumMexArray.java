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
 * LeetCode 3948 · 字典序最大的 MEX 数组 / Lexicographically Maximum MEX Array · Hard
 * 配套笔记  ../LT_3948_贪心_字典序最大的_MEX_数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,0]] → [2,1]
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1699
 * https://leetcode.cn/problems/lexicographically-maximum-mex-array/
 * 后缀 MEX 与最早切分、BFS
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-maximum-mex-array.cpp
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/504/d/README.md
 */
public class LT3948LexicographicallyMaximumMexArray {
    public int[] maximumMEX(int[] nums) {
        return new Method1.Solution().maximumMEX(nums);
    }

    public int[] maximumMEXV2(int[] nums) {
        return new Method2.Solution().maximumMEX(nums);
    }

    /**
     * 解法 1 · 后缀 MEX 与最早切分
     * 后缀的 MEX 是首段可达到的最大值。取首次达到这个 MEX 的前缀，为下一段留下最多的元素。时间戳将每段的标记隔离。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-maximum-mex-array.cpp
     */
    public static class Method1 {
        public static class Solution {
            public int[] maximumMEX(int[] nums){
                int n=nums.length;int[] suffix=new int[n],seen=new int[n+1],out=new int[n];int mex=0;
                for(int i=n-1;i>=0;i--){if(nums[i]<=n) seen[nums[i]]=1;while(mex<=n && seen[mex]==1)mex++;suffix[i]=mex;}
                Arrays.fill(seen,-1);int k=0;
                for(int start=0;start<n;){int goal=suffix[start],j=start,local=0;
                    do{int v=nums[j++];if(v<=n)seen[v]=start;while(local<=n&&seen[local]==start)local++;}while(local<goal);
                    out[k++]=goal;start=j;
                }
                return Arrays.copyOf(out,k);
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 适用场景：按照题目要求，数组会被分割成若干组，每一组的判断/处理逻辑是相同的。 核心思想： - 外层循环负责遍历组之前的准备工作（记录开始位置），和遍历组之后的统计工作（更新答案）。 - 内层循环负责遍历组，找出这一组最远在哪结束。 这个写法的好处是，各个逻辑块分工明确，也不需要特判最后一组（易错点）。以我的经验，这个写法是所有写法中最不容易出 bug 的，推荐大家记住。 --- 本题相当于把 $nums$ 分成若干段，每段计算一个 $mex$（不在段中的最小非负整数），得到一个 $mex$ 序列，要求最大化这个序列的字典序。 想一想，第一刀切在哪？ 子数组 $mex$ 的性质是，子数组越长，$mex$ 越大（或者不变）。当 $mex$ 无法再增大时，切一刀是最合适的，因为剩下的元素越多，下一个 $mex$ 的值就越大。 如何快速判断 $mex$ 不会变大了？ 先统计每个元素 $x$ 的所有下标，记在 $pos[x]$ 中。
     * 时间复杂度：O(n)，其中 n 是 nums 的长度。注意 i 只会增大，不会减小或重置，以及 pos 至多有 n 个下标，所以三重循环的总循环次数为 O(n)。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/504/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] maximumMEX(int[] nums) {
                int n = nums.length;
                // mex 最大是 n，>= n 的数无需考虑
                ArrayDeque<Integer>[] pos = new ArrayDeque[n + 1]; // n 作为哨兵
                Arrays.setAll(pos, unusedKey -> new ArrayDeque<>());
                for (int i = 0; i < n; i++) {
                    int x = nums[i];
                    // 边界自测  令 x 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (x < n) {
                        pos[x].addLast(i);
                    }
                }

                int idx = 0;
                for (int i = 0; i < n; i++) {
                    int start = i; // 这一段的起点
                    // 枚举这一段的 mex，越大越好（字典序越大）
                    int mex = 0;
                    for (; ; mex++) {
                        // 清理在 start 之前的下标
                        while (!pos[mex].isEmpty() && pos[mex].peekFirst() < start) {
                            pos[mex].pollFirst();
                        }
                        if (pos[mex].isEmpty()) {
                            break;
                        }
                        // 这一段包含剩余元素中的最左边的 mex
                        i = Math.max(i, pos[mex].peekFirst());
                    }
                    nums[idx++] = mex;
                }
                return Arrays.copyOf(nums, idx);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3948, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3948,\"name\":\"maximumMEX\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,0]],\"expected\":[2,1]},{\"inputs\":[[1,0,2]],\"expected\":[3]},{\"inputs\":[[3,1]],\"expected\":[0,0]}]}";
}
