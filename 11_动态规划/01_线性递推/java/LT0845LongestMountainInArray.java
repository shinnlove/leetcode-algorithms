package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 845 · 数组中的最长山脉 / Longest Mountain in Array · Medium
 * 配套笔记  ../LT_0845_动态规划_数组中的最长山脉.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,4,7,3,2,5]] → 5
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #573
 * https://leetcode.cn/problems/longest-mountain-in-array/
 * 预处理 + 枚举、一次遍历（枚举左侧山脚）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0845.Longest%20Mountain%20in%20Array/README.md
 */
public class LT0845LongestMountainInArray {
    public int longestMountain(int[] arr) {
        return new Method1.Solution().longestMountain(arr);
    }

    public int longestMountainV2(int[] arr) {
        return new Method2.Solution().longestMountain(arr);
    }

    /**
     * 解法 1 · 预处理 + 枚举
     * 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 山形子数组先严格上升再严格下降，长度至少为 $3$。 $n≤ 10^4$，枚举峰并分别向两侧扩展可行，但会重复走同一段坡。 预处理 $f[i]$ 为以 $i$ 结尾的最长上升长度， $g[i]$ 为以 $i$ 开头的最长下降长度。仅当两侧都大于 $1$ 时， $f[i]+g[i]-1$ 才是一座山。 我们定义两个数组 $f$ 和 $g$，其中 $f[i]$ 表示以 $arr[i]$ 结尾的最长上升子序列的长度，而 $g[i]$ 表示以 $arr[i]$ 开头的最长下降子序列的长度。那么对于每个下标 $i$，如果 $f[i] \gt 1$ 且 $g[i] \gt 1$，那么以 $arr[i]$ 为山顶的山脉的长度为 $f[i] + g[i] - 1$，我们只需要枚举所有的 $i$，找出最大的那个值即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0845.Longest%20Mountain%20in%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestMountain(int[] arr) {
                // 山形子数组先严格上升再严格下降，长度至少为 3。 n\le 10^4，枚举峰并分别向两侧扩展可行，但会重复走同一段坡。 预处理 f[i] 为以 i 结尾的最长上升长度， g[i] 为以 i 开头的最长下降长度。仅当两侧都大于 1 时， f[i]+g[i]-1 才是一座山。
                int n = arr.length;
                int[] f = new int[n];
                int[] g = new int[n];
                Arrays.fill(f, 1);
                Arrays.fill(g, 1);
                for (int i = 1; i < n; ++i) {
                    if (arr[i] > arr[i - 1]) {
                        f[i] = f[i - 1] + 1;
                    }
                }
                int ans = 0;
                for (int i = n - 2; i >= 0; --i) {
                    if (arr[i] > arr[i + 1]) {
                        g[i] = g[i + 1] + 1;
                        if (f[i] > 1) {
                            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                            ans = Math.max(ans, f[i] + g[i] - 1);
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 一次遍历（枚举左侧山脚）
     * 两个辅助数组可以省掉。从左山脚出发一次扫描：先爬升到峰，再下降到右山脚，用区间长度更新答案，然后把左指针移到当前右端。 无法形成峰的位置直接前进。整段数组每个元素至多被左右指针各经过常数次。 我们可以枚举山脉的左侧山脚，然后向右寻找山脉的右侧山脚。我们可以使用两个指针 $l$ 和 $r$，其中 $l$ 表示左侧山脚的下标， $r$ 表示右侧山脚的下标，初始时 $l=0$,$r=0$，然后我们向右移动 $r$，找到山顶的位置，此时判断 $r$ 是否满足 $r + 1 \lt n$ 并且 $arr[r] \gt arr[r + 1]$，如果满足，我们向右继续移动 $r$，直到找到右侧山脚的位置，此时山脉的长度为 $r - l + 1$，我们更新答案，然后将 $l$ 的值更新为 $r$，继续寻找下一个山脉。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0845.Longest%20Mountain%20in%20Array/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int longestMountain(int[] arr) {
                // 两个辅助数组可以省掉。从左山脚出发一次扫描：先爬升到峰，再下降到右山脚，用区间长度更新答案，然后把左指针移到当前右端。 无法形成峰的位置直接前进。整段数组每个元素至多被左右指针各经过常数次。
                int n = arr.length;
                int ans = 0;
                for (int l = 0, r = 0; l + 2 < n; l = r) {
                    // 1. 样例 1 中，观察本行执行后 r 的变化（节选）  1 → 2。
                    r = l + 1;
                    if (arr[l] < arr[r]) {
                        while (r + 1 < n && arr[r] < arr[r + 1]) {
                            ++r;
                        }
                        if (r + 1 < n && arr[r] > arr[r + 1]) {
                            while (r + 1 < n && arr[r] > arr[r + 1]) {
                                ++r;
                            }
                            // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                            ans = Math.max(ans, r - l + 1);
                        } else {
                            ++r;
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(845, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":845,\"name\":\"longestMountain\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,4,7,3,2,5]],\"expected\":5},{\"inputs\":[[2,2,2]],\"expected\":0}]}";
}
