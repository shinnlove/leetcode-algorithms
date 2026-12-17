package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.TreeMap;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 881 · 救生艇 / Boats to Save People · Medium
 * 配套笔记  ../LT_0881_贪心_救生艇.md
 * 最重者必须上船，能与最轻者同船则配对。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2],3] → 1
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #341
 * https://leetcode.cn/problems/boats-to-save-people/
 * 贪心 + 双指针、计数 Sort
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0881.Boats%20to%20Save%20People/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/boats-to-save-people.md
 */
public class LT0881BoatsToSavePeople {
    public int numRescueBoats(int[] people, int limit) {
        return new Method1.Solution().numRescueBoats(people, limit);
    }

    public int numRescueBoatsV2(int[] people, int limit) {
        return new Method2.Solution().numRescueBoats(people, limit);
    }

    /**
     * 解法 1 · 贪心 + 双指针
     * 每艘船最多两人且体重和不超过 $limit$，求最少船数。 $n≤ 5· 10^4$，应让最重者尽量与最轻者同船。 排序后双指针：两端能同船则两人一起走，否则最重者独自走。每步消耗一艘船，直到指针交错。 排序后，使用双指针分别指向数组首尾，每次取两个指针指向的元素之和与 $limit$ 比较，如果小于等于 $limit$，则两个指针同时向中间移动一位，否则只移动右指针。累加答案即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 people 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0881.Boats%20to%20Save%20People/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numRescueBoats(int[] people, int limit) {
                // 每艘船最多两人且体重和不超过 limit，求最少船数。 n\le 5\cdot 10^4，应让最重者尽量与最轻者同船。 排序后双指针：两端能同船则两人一起走，否则最重者独自走。每步消耗一艘船，直到指针交错。
                // 先把 people 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(people);
                int ans = 0;
                for (int i = 0, j = people.length - 1; i <= j; --j) {
                    if (people[i] + people[j] <= limit) {
                        ++i;
                    }
                    ++ans;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 计数 Sort
     * When the range of weights is limited, counting sort can be faster than comparison-based sorting. We count the frequency of each weight, then reconstruct the sorted array. After sorting, we apply the same two-pointer greedy strategy as before.
     * 时间: O(n) 空间: O(m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/boats-to-save-people.md
     */
    public static class Method2 {
        public static class Solution {
            public int numRescueBoats(int[] people, int limit) {
                int m = Arrays.stream(people).max().getAsInt();
                int[] count = new int[m + 1];
                for (int p : people) {
                    // 1. count 以 p 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    count[p]++;
                }

                int idx = 0, i = 1;
                while (idx < people.length) {
                    while (count[i] == 0) {
                        i++;
                    }
                    people[idx++] = i;
                    // 2. count 以 i 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    count[i]--;
                }

                // 3. r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int res = 0, l = 0, r = people.length - 1;
                while (l <= r) {
                    int remain = limit - people[r--];
                    res++;
                    if (l <= r && remain >= people[l]) {
                        l++;
                    }
                }
                return res;
            }
        }
    }


    /**
     * 解法 3 · 双指针、哈希表
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_881.java
     */
    public static class Method3 {
        public static class Solution {
        public int numRescueBoats(int[] people, int limit) {
            TreeMap<Integer, Integer> map = new TreeMap<>();
            for (int w : people) {
                // 1. 查 map 时，键 w 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                map.put(w, map.getOrDefault(w, 0) + 1);
            }
            int boats = 0;
            List<Integer> uniqWeights = new ArrayList(map.keySet());
            int left = 0;
            // 2. right 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int right = uniqWeights.size() - 1;
            while (left < right) {
                int heavierWeight = uniqWeights.get(right);
                int lighterWeight = uniqWeights.get(left);
                if (heavierWeight + lighterWeight <= limit) {
                    int pairs = Math.min(map.get(heavierWeight), map.get(lighterWeight));
                    boats += pairs;
                    if (map.get(heavierWeight) == pairs && map.get(lighterWeight) == pairs) {
                        map.remove(heavierWeight);
                        map.remove(lighterWeight);
                        left++;
                        right--;
                    } else if (map.get(heavierWeight) == pairs) {
                        map.remove(heavierWeight);
                        map.put(lighterWeight, map.get(lighterWeight) - pairs);
                        right--;
                    } else {
                        map.remove(lighterWeight);
                        map.put(heavierWeight, map.get(heavierWeight) - pairs);
                        left++;
                    }
                } else {
                    boats += map.get(heavierWeight);
                    map.remove(heavierWeight);
                    right--;
                }
            }
            if (!map.isEmpty()) {
                int weight = uniqWeights.get(left);
                int remainingPeople = map.get(weight);
                if (remainingPeople == 1) {
                    boats++;
                } else {
                    if (weight * 2 <= limit) {
                        boats += (remainingPeople / 2 + ((remainingPeople % 2 == 0) ? 0 : 1));
                    } else {
                        boats += remainingPeople;
                    }
                }
            }
            return boats;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(881, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":881,\"name\":\"numRescueBoats\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2],3],\"expected\":1},{\"inputs\":[[3,2,2,1],3],\"expected\":3},{\"inputs\":[[3,5,3,4],5],\"expected\":4}]}";
}
