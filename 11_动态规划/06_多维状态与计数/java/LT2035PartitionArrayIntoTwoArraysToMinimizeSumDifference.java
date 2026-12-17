package com.shinnlove.springall.algorithm.leetcode.dp_11.states;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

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
 * LeetCode 2035 · 将数组分成两个数组并最小化数组和的差 / Partition Array Into Two Arrays to Minimize Sum Difference · Hard
 * 配套笔记  ../LT_2035_动态规划_将数组分成两个数组并最小化数组和的差.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,9,7,3]] → 2
 * 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
 * 11_动态规划 / 06_多维状态与计数 · 全局 #536
 * https://leetcode.cn/problems/partition-array-into-two-arrays-to-minimize-sum-difference/
 * 题解实现、DFS、二分查找、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2035.Partition%20Array%20Into%20Two%20Arrays%20to%20Minimize%20Sum%20Difference/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2035.%20Partition%20Array%20Into%20Two%20Arrays%20to%20Minimize%20Sum%20Difference
 */
public class LT2035PartitionArrayIntoTwoArraysToMinimizeSumDifference {
    public int minimumDifference(int[] nums) {
        return new Method1.Solution().minimumDifference(nums);
    }

    public int minimumDifferenceV2(int[] nums) {
        return new Method2.Solution().minimumDifference(nums);
    }

    /**
     * 解法 1 · 折半枚举与分组二分
     * $2n ≤ 30$，分成两个等长子集使和差最小。全集枚举 $C(30,15)$ 偏紧；折半后每半 $n ≤ 15$，可枚举选法。 对左右两半，按所选个数 $cnt$ 记录「选中减未选」的和集合。左边选 $i$ 个则右边须选 $n-i$ 个，目标和接近相反数。 将两边集合排序后二分配对，取 $|a+b|$ 最小。 $2^{15}$ 级枚举可接受。
     * 设原数组长 2n。各半枚举 2ⁿ 个子集，分组排序、二分合并，总时间 O(n·2ⁿ)，辅助 O(2ⁿ)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2035.Partition%20Array%20Into%20Two%20Arrays%20to%20Minimize%20Sum%20Difference/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumDifference(int[] nums) {
                int n = nums.length >> 1;
                Map<Integer, Set<Integer>> f = new HashMap<>();
                Map<Integer, Set<Integer>> g = new HashMap<>();
                for (int i = 0; i < (1 << n); ++i) {
                    int s = 0, cnt = 0;
                    int s1 = 0, cnt1 = 0;
                    for (int j = 0; j < n; ++j) {
                        // 1. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                        if ((i & (1 << j)) != 0) {
                            s += nums[j];
                            ++cnt;
                            s1 += nums[n + j];
                            ++cnt1;
                        } else {
                            // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  -3 → -12 → -6 → -3。
                            s -= nums[j];
                            s1 -= nums[n + j];
                        }
                    }
                    // 3. 只有第一次遇到键 cnt 才创建并写入 f，后续操作都复用同一份值。
                    f.computeIfAbsent(cnt, k -> new HashSet<>()).add(s);
                    g.computeIfAbsent(cnt1, k -> new HashSet<>()).add(s1);
                }
                // 4. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = Integer.MAX_VALUE;
                for (int i = 0; i <= n; ++i) {
                    List<Integer> fi = new ArrayList<>(f.get(i));
                    List<Integer> gi = new ArrayList<>(g.get(n - i));
                    Collections.sort(fi);
                    Collections.sort(gi);
                    for (int a : fi) {
                        int left = 0, right = gi.size() - 1;
                        int b = -a;
                        while (left < right) {
                            int mid = (left + right) >> 1;
                            if (gi.get(mid) >= b) {
                                right = mid;
                            } else {
                                left = mid + 1;
                            }
                        }
                        ans = Math.min(ans, Math.abs(a + gi.get(left)));
                        if (left > 0) {
                            ans = Math.min(ans, Math.abs(a + gi.get(left - 1)));
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · DFS、二分查找、排序
     * 时间 O(n · 2^{n/2})，空间 O(2^{n/2})
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2035.%20Partition%20Array%20Into%20Two%20Arrays%20to%20Minimize%20Sum%20Difference
     */
    public static class Method2 {
        public static class Solution {
          public int minimumDifference(int[] nums) {
            final int n = nums.length / 2;
            final int sum = Arrays.stream(nums).sum();
            final int goal = sum / 2;
            final int[] lNums = Arrays.copyOfRange(nums, 0, n);
            final int[] rNums = Arrays.copyOfRange(nums, n, nums.length);
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int ans = Integer.MAX_VALUE;
            List<Integer>[] lSums = new List[n + 1];
            List<Integer>[] rSums = new List[n + 1];

            for (int i = 0; i <= n; ++i) {
              lSums[i] = new ArrayList<>();
              rSums[i] = new ArrayList<>();
            }

            dfs(lNums, 0, 0, 0, lSums);
            dfs(rNums, 0, 0, 0, rSums);

            for (int lCount = 0; lCount <= n; ++lCount) {
              List<Integer> l = lSums[lCount];
              List<Integer> r = rSums[n - lCount];
              Collections.sort(r);
              for (final int lSum : l) {
                final int i = firstGreaterEqual(r, goal - lSum);
                if (i < r.size()) {
                  final int sumPartOne = sum - lSum - r.get(i);
                  final int sumPartTwo = sum - sumPartOne;
                  // 2. ans 是滚动维护的历史最小值。新候选 Math.abs(sumPartOne - sumPartTwo) 不能改进时保留原值。
                  ans = Math.min(ans, Math.abs(sumPartOne - sumPartTwo));
                }
                if (i > 0) {
                  final int sumPartOne = sum - lSum - r.get(i - 1);
                  final int sumPartTwo = sum - sumPartOne;
                  ans = Math.min(ans, Math.abs(sumPartOne - sumPartTwo));
                }
              }
            }

            return ans;
          }

          private void dfs(int[] arr, int i, int count, int path, List<Integer>[] sums) {
            if (i == arr.length) {
              sums[count].add(path);
              return;
            }
            dfs(arr, i + 1, count + 1, path + arr[i], sums);
            dfs(arr, i + 1, count, path, sums);
          }

          private int firstGreaterEqual(List<Integer> arr, int target) {
            final int i = Collections.binarySearch(arr, target);
            return i < 0 ? -i - 1 : i;
          }
        }
    }


    /**
     * 解法 3 · 二分查找、位掩码、排序
     * 设原数组长 2n。各半枚举 2ⁿ 个子集，分组排序、二分合并，总时间 O(n·2ⁿ)，辅助 O(2ⁿ)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2001_2100/s2035_partition_array_into_two_arrays_to_minimize_sum_difference/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int minimumDifference(int[] nums) {
                if (nums == null || nums.length == 0) {
                    return -1;
                }
                int n = nums.length / 2;
                int sum = 0;
                List<List<Integer>> arr1 = new ArrayList<>();
                List<List<Integer>> arr2 = new ArrayList<>();
                for (int i = 0; i <= n; i++) {
                    // 1. 样例 1 中，观察本行执行后 arr1 的变化（节选）  [[]] → [[],[]] → [[],[],[]]。
                    arr1.add(new ArrayList<>());
                    arr2.add(new ArrayList<>());
                    if (i < n) {
                        // 2. 本轮对 sum 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                        sum += nums[i];
                        sum += nums[i + n];
                    }
                }
                for (int state = 0; state < (1 << n); state++) {
                    int sum1 = 0;
                    int sum2 = 0;
                    for (int i = 0; i < n; i++) {
                        // 3. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                        if ((state & (1 << i)) == 0) {
                            continue;
                        }
                        int a1 = nums[i];
                        int a2 = nums[i + n];
                        sum1 += a1;
                        sum2 += a2;
                    }
                    int numOfEleInSet = Integer.bitCount(state);
                    arr1.get(numOfEleInSet).add(sum1);
                    arr2.get(numOfEleInSet).add(sum2);
                }
                for (int i = 0; i <= n; i++) {
                    Collections.sort(arr2.get(i));
                }
                // 4. 给 min 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int min = Integer.MAX_VALUE;
                for (int i = 0; i <= n; i++) {
                    List<Integer> sums1 = arr1.get(i);
                    List<Integer> sums2 = arr2.get(n - i);
                    for (int s1 : sums1) {
                        int idx = Collections.binarySearch(sums2, sum / 2 - s1);
                        if (idx < 0) {
                            idx = -(idx + 1);
                        }
                        if (idx < sums1.size()) {
                            min =
                                    Math.min(
                                            min,
                                            Math.abs((sum - s1 - sums2.get(idx)) - (sums2.get(idx) + s1)));
                        }
                        if (idx - 1 >= 0) {
                            min =
                                    Math.min(
                                            min,
                                            Math.abs(
                                                    (sum - s1 - sums2.get(idx - 1))
                                                            - (sums2.get(idx - 1) + s1)));
                        }
                    }
                }
                return min;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2035, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2035,\"name\":\"minimumDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,9,7,3]],\"expected\":2},{\"inputs\":[[-36,36]],\"expected\":72},{\"inputs\":[[2,-1,0,4,-2,-9]],\"expected\":0}]}";
}
