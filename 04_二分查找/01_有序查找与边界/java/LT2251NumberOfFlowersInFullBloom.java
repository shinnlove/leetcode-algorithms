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
 * LeetCode 2251 · 花期内花的数目 / Number of Flowers in Full Bloom · Hard
 * 配套笔记  ../LT_2251_二分查找_花期内花的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,6],[3,7],[9,12],[4,13]],[2,3,7,11]] → [1,2,2,2]
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1845
 * https://leetcode.cn/problems/number-of-flowers-in-full-bloom/
 * 排序 + 二分查找、差分 + 排序 + 离线查询、Two Min-Heaps
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2251.Number%20of%20Flowers%20in%20Full%20Bloom/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-flowers-in-full-bloom.md
 */
public class LT2251NumberOfFlowersInFullBloom {
    public int[] fullBloomFlowers(int[][] flowers, int[] people) {
        return new Method1.Solution().fullBloomFlowers(flowers, people);
    }

    public int[] fullBloomFlowersV2(int[][] flowers, int[] people) {
        return new Method2.Solution().fullBloomFlowers(flowers, people);
    }

    public int[] fullBloomFlowersV3(int[][] flowers, int[] people) {
        return new Method3.Solution().fullBloomFlowers(flowers, people);
    }

    /**
     * 解法 1 · 排序 + 二分查找
     * 每位访客到达时，统计仍在花期的花数。花与人均为 $5× 10^4$，时间戳达 $10^9$，不能按天模拟。一朵花在 $t$ 开放当且仅当 $start ≤ t ≤ end$，即「已开放数减去已凋谢数」。 把所有 $start$、 $end$ 分别排序。对到达时刻 $p$，用 $bisect\_right$ 数出已开放的花，用 $bisect\_left$ 数出结束时间小于 $p$ 的花，二者之差即答案。
     * 时间复杂度 O((m + n) log n)，空间复杂度 O(n)。其中 n 和 m 分别是数组 flowers 和 people 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2251.Number%20of%20Flowers%20in%20Full%20Bloom/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] fullBloomFlowers(int[][] flowers, int[] people) {
                int n = flowers.length;
                int[] start = new int[n];
                int[] end = new int[n];
                for (int i = 0; i < n; ++i) {
                    start[i] = flowers[i][0];
                    end[i] = flowers[i][1];
                }
                // 1. 先使 start 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(start);
                Arrays.sort(end);
                int m = people.length;
                int[] ans = new int[m];
                for (int i = 0; i < m; ++i) {
                    ans[i] = search(start, people[i] + 1) - search(end, people[i]);
                }
                return ans;
            }

            private int search(int[] nums, int x) {
                int l = 0, r = nums.length;
                while (l < r) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    if (nums[mid] >= x) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 4. 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 2 → 3 → 1。
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 2 · 差分 + 排序 + 离线查询
     * 方法一对每个询问独立二分。也可以把花期差分离线处理：在 $start$ 加一、在 $end+1$ 减一，按时间排序后与按到达时间排序的询问一起扫描。 指针扫过不超过当前 $t$ 的差分点并累加，即可得到该时刻的开放数。时间同阶，少了对每次询问的两次二分。
     * 时间复杂度 O(m log m + n log n)，空间复杂度 O(n + m)。其中 n 和 m 分别是数组 flowers 和 people 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2251.Number%20of%20Flowers%20in%20Full%20Bloom/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] fullBloomFlowers(int[][] flowers, int[] people) {
                TreeMap<Integer, Integer> d = new TreeMap<>();
                for (int[] f : flowers) {
                    // 1. d 用 f[0] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    d.merge(f[0], 1, Integer::sum);
                    d.merge(f[1] + 1, -1, Integer::sum);
                }
                int s = 0;
                int m = people.length;
                Integer[] idx = new Integer[m];
                for (int i = 0; i < m; i++) {
                    idx[i] = i;
                }
                Arrays.sort(idx, Comparator.comparingInt(i -> people[i]));
                int[] ans = new int[m];
                for (int i : idx) {
                    int t = people[i];
                    while (!d.isEmpty() && d.firstKey() <= t) {
                        // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  1 → 2 → 3 → 2。
                        s += d.pollFirstEntry().getValue();
                    }
                    ans[i] = s;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · Two Min-Heaps
     * Instead of checking every flower for every person, we can process people in sorted order of their arrival times. By using two min-heaps (one for start times, one for end times), we can efficiently track how many flowers have started blooming and how many have finished. The difference gives us the count of flowers currently in bloom.
     * 时间: O(m log m + n log n) 空间: O(m + n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-flowers-in-full-bloom.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] fullBloomFlowers(int[][] flowers, int[] people) {
                int m = people.length;
                int[] res = new int[m];

                List<int[]> sortedPeople = new ArrayList<>();
                for (int i = 0; i < m; i++) {
                    sortedPeople.add(new int[]{people[i], i});
                }
                sortedPeople.sort(Comparator.comparingInt(a -> a[0]));

                PriorityQueue<Integer> startHeap = new PriorityQueue<>();
                PriorityQueue<Integer> endHeap = new PriorityQueue<>();
                for (int[] f : flowers) {
                    // 样例 1 中，观察本行执行后 startHeap 的变化（节选）  [1] → [1,3] → [1,3,9] → [1,3,9,4]。
                    startHeap.offer(f[0]);
                    endHeap.offer(f[1]);
                }

                int count = 0;
                for (int[] person : sortedPeople) {
                    int p = person[0], index = person[1];

                    while (!startHeap.isEmpty() && startHeap.peek() <= p) {
                        startHeap.poll();
                        count++;
                    }
                    while (!endHeap.isEmpty() && endHeap.peek() < p) {
                        endHeap.poll();
                        count--;
                    }

                    res[index] = count;
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2251, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2251,\"name\":\"fullBloomFlowers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,6],[3,7],[9,12],[4,13]],[2,3,7,11]],\"expected\":[1,2,2,2]},{\"inputs\":[[[1,10],[3,3]],[3,3,2]],\"expected\":[2,2,1]}]}";
}
