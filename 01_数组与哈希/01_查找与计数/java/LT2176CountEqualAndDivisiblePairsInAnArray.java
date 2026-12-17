package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 2176 · 统计数组中相等且可以被整除的数对 / Count Equal and Divisible Pairs in an Array · Easy
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1332
 * https://leetcode.cn/problems/count-equal-and-divisible-pairs-in-an-array/
 * 枚举、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2176.Count%20Equal%20and%20Divisible%20Pairs%20in%20an%20Array/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2176.%20Count%20Equal%20and%20Divisible%20Pairs%20in%20an%20Array
 */
public class LT2176CountEqualAndDivisiblePairsInAnArray {
    public int countPairs(int[] nums, int k) {
        return new Method1.Solution().countPairs(nums, k);
    }

    public int countPairsV2(int[] nums, int k) {
        return new Method2.Solution().countPairs(nums, k);
    }

    /**
     * 解法 1 · 枚举
     * 统计 $i<j$、 $nums[i]=nums[j]$ 且 $i· j$ 能被 $k$ 整除的对数。 $n≤ 100$，二重枚举即可。 固定 $j$ 再扫前面的 $i$，同时检查值相等与乘积取模。 无需额外下标结构。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2176.Count%20Equal%20and%20Divisible%20Pairs%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countPairs(int[] nums, int k) {
                int ans = 0;
                for (int j = 1; j < nums.length; ++j) {
                    for (int i = 0; i < j; ++i) {
                        ans += nums[i] == nums[j] && (i * j % k) == 0 ? 1 : 0;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(n√{k})，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2176.%20Count%20Equal%20and%20Divisible%20Pairs%20in%20an%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int countPairs(int[] nums, int k) {
            int ans = 0;
            Map<Integer, List<Integer>> numToIndices = new HashMap<>();

            for (int i = 0; i < nums.length; ++i) {
              numToIndices.putIfAbsent(nums[i], new ArrayList<>());
              numToIndices.get(nums[i]).add(i);
            }

            for (List<Integer> indices : numToIndices.values()) {
              Map<Integer, Integer> gcds = new HashMap<>();
              for (final int i : indices) {
                final int gcd_i = gcd(i, k);
                for (final int gcd_j : gcds.keySet())
                  if (gcd_i * gcd_j % k == 0)
                    ans += gcds.get(gcd_j);
                gcds.merge(gcd_i, 1, Integer::sum);
              }
            }

            return ans;
          }

          private int gcd(int a, int b) {
            return b == 0 ? a : gcd(b, a % b);
          }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 代码使用散列表。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2176.java
     */
    public static class Method3 {
        public static class Solution {
        public int countPairs(int[] nums, int k) {
            Map<Integer, List<Integer>> map = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                List<Integer> list = map.getOrDefault(nums[i], new ArrayList<>());
                list.add(i);
                map.put(nums[i], list);
            }
            int ans = 0;
            for (int key : map.keySet()) {
                List<Integer> list = map.get(key);
                for (int i = 0; i < list.size() - 1; i++) {
                    for (int j = i + 1; j < list.size(); j++) {
                        if ((list.get(i) * list.get(j)) % k == 0) {
                            ans++;
                        }
                    }
                }
            }
            return ans;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2176, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2176,\"name\":\"countPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1,2,2,2,1,3],2],\"expected\":4},{\"inputs\":[[1,2,3,4],1],\"expected\":0}]}";
}
