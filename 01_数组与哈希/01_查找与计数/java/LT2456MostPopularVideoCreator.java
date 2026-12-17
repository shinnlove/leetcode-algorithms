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
 * LeetCode 2456 · 最流行的视频创作者 / Most Popular Video Creator · Medium
 * 配套笔记  ../LT_2456_数组与哈希_最流行的视频创作者.md
 * 手算样例 2（参数列表 → 参考结果）  [["alice","alice","alice"],["a","b","c"],[1,2,2]] → [["alice","b"]]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1770
 * https://leetcode.cn/problems/most-popular-video-creator/
 * 哈希表、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2456.Most%20Popular%20Video%20Creator/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2456.%20Most%20Popular%20Video%20Creator
 */
public class LT2456MostPopularVideoCreator {
    public List<List<String>> mostPopularCreator(String[] creators, String[] ids, int[] views) {
        return new Method1.Solution().mostPopularCreator(creators, ids, views);
    }

    public List<List<String>> mostPopularCreatorV2(String[] creators, String[] ids, int[] views) {
        return new Method2.Solution().mostPopularCreator(creators, ids, views);
    }

    /**
     * 解法 1 · 哈希表
     * $n ≤ 10^5$，按创作者聚合总播放量，并记录其播放最高、字典序最小的视频。哈希表 $cnt$ 累加播放， $d$ 保存当前最优视频下标；再取总播放的最大值，筛出并列的创作者。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为视频数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2456.Most%20Popular%20Video%20Creator/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<String>> mostPopularCreator(String[] creators, String[] ids, int[] views) {
                int n = ids.length;
                Map<String, Long> cnt = new HashMap<>(n);
                Map<String, Integer> d = new HashMap<>(n);
                for (int k = 0; k < n; ++k) {
                    String c = creators[k], i = ids[k];
                    long v = views[k];
                    cnt.merge(c, v, Long::sum);
                    if (!d.containsKey(c) || views[d.get(c)] < v
                        || (views[d.get(c)] == v && ids[d.get(c)].compareTo(i) > 0)) {
                        // 1. 样例 1 中，观察本行执行后 d 的变化（节选）  {"alice":0} → {"bob":1,"alice":0} → {"bob":1,"alice":0,"chris":3}。
                        d.put(c, k);
                    }
                }
                long mx = 0;
                for (long x : cnt.values()) {
                    // 2. mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    mx = Math.max(mx, x);
                }
                List<List<String>> ans = new ArrayList<>();
                for (var e : cnt.entrySet()) {
                    if (e.getValue() == mx) {
                        String c = e.getKey();
                        ans.add(List.of(c, ids[d.get(c)]));
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数与位运算
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2456.%20Most%20Popular%20Video%20Creator
     */
    public static class Method2 {
        public static class Creator {
          public long popularity; // the popularity sum
          public String videoId;  // the video id that has the maximum view
          public int maxView;     // the maximum view of the creator
          public Creator(long popularity, String videoId, int maxView) {
            this.popularity = popularity;
            this.videoId = videoId;
            this.maxView = maxView;
          }
        }

        public static class Solution {
          public List<List<String>> mostPopularCreator(String[] creators, String[] ids, int[] views) {
            List<List<String>> ans = new ArrayList<>();
            Map<String, Creator> nameToCreator = new HashMap<>();
            long maxPopularity = 0;

            for (int i = 0; i < creators.length; ++i) {
              if (!nameToCreator.containsKey(creators[i])) {
                nameToCreator.put(creators[i], new Creator(views[i], ids[i], views[i]));
                // 1. maxPopularity 是滚动维护的历史最大值。新候选 (long) views[i] 不能改进时保留原值。
                maxPopularity = Math.max(maxPopularity, (long) views[i]);
                continue;
              }
              Creator creator = nameToCreator.get(creators[i]);
              creator.popularity += views[i];
              // 2. maxPopularity 是滚动维护的历史最大值。新候选 (long) creator.popularity 不能改进时保留原值。
              maxPopularity = Math.max(maxPopularity, (long) creator.popularity);
              if (creator.maxView < views[i] ||
                  creator.maxView == views[i] && creator.videoId.compareTo(ids[i]) > 0) {
                creator.videoId = ids[i];
                creator.maxView = views[i];
              }
            }

            for (Map.Entry<String, Creator> entry : nameToCreator.entrySet())
              if (entry.getValue().popularity == maxPopularity)
                ans.add(Arrays.asList(entry.getKey(), entry.getValue().videoId));

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2456, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2456,\"name\":\"mostPopularCreator\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"alice\",\"bob\",\"alice\",\"chris\"],[\"one\",\"two\",\"three\",\"four\"],[5,10,5,4]],\"expected\":[[\"alice\",\"one\"],[\"bob\",\"two\"]]},{\"inputs\":[[\"alice\",\"alice\",\"alice\"],[\"a\",\"b\",\"c\"],[1,2,2]],\"expected\":[[\"alice\",\"b\"]]}]}";
}
