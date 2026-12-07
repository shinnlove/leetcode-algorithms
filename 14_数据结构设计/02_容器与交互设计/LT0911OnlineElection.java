package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 911 · 在线选举 / Online Election · Medium
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1610
 * https://leetcode.cn/problems/online-election/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0911.Online%20Election/README.md
 */
public class LT0911OnlineElection {
    /**
     * 解法 1 · 二分查找
     * 查询时刻 $t$ 的领先者，票数随投票变化。每次从前往后扫到 $t$ 为线性，查询次数较多时偏慢。 $times$ 严格递增，可预处理每个投票时刻的胜者：平票时取最近投票人。 查询时二分找到 $≤ t$ 的最后一次投票，直接返回该时刻记录的胜者。
     * 时间复杂度方面，初始化时，我们需要 O(n) 的时间，查询时，我们需要 O(log n) 的时间。空间复杂度为 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0911.Online%20Election/README.md
     */
    public static class Method1 {
        public static class TopVotedCandidate {
            private int[] times;
            private int[] wins;

            public TopVotedCandidate(int[] persons, int[] times) {
                int n = persons.length;
                wins = new int[n];
                this.times = times;
                int[] cnt = new int[n];
                int cur = 0;
                for (int i = 0; i < n; ++i) {
                    int p = persons[i];
                    ++cnt[p];
                    if (cnt[cur] <= cnt[p]) {
                        cur = p;
                    }
                    wins[i] = cur;
                }
            }

            public int q(int t) {
                int i = Arrays.binarySearch(times, t + 1);
                i = i < 0 ? -i - 2 : i - 1;
                return wins[i];
            }
        }

        /**
         * Your TopVotedCandidate object will be instantiated and called as such:
         * TopVotedCandidate obj = new TopVotedCandidate(persons, times);
         * int param_1 = obj.q(t);
         */
    }


    /**
     * 解法 2 · 二分查找、哈希计数
     * 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 Constructor: O(n) q(t: int): O(log n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/911.%20Online%20Election
     */
    public static class Method2 {
        public static class TopVotedCandidate {
          public TopVotedCandidate(int[] persons, int[] times) {
            this.times = times;
            int lead = -1;
            Map<Integer, Integer> count = new HashMap<>(); // {person: voted}

            for (int i = 0; i < persons.length; ++i) {
              if (count.merge(persons[i], 1, Integer::sum) >= count.getOrDefault(lead, 0))
                lead = persons[i];
              timeToLead.put(times[i], lead);
            }
          }

          public int q(int t) {
            final int i = Arrays.binarySearch(times, t);
            return i < 0 ? timeToLead.get(times[-i - 2]) : timeToLead.get(times[i]);
          }

          private final int[] times;
          private Map<Integer, Integer> timeToLead = new HashMap<>();
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(911, new Class<?>[]{Method1.TopVotedCandidate.class, Method2.TopVotedCandidate.class}, CASES);
    }

    private static final String CASES = "{\"id\":911,\"name\":\"TopVotedCandidate\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"TopVotedCandidate\",\"q\",\"q\",\"q\",\"q\",\"q\",\"q\"],[[[0,1,1,0,0,1,0],[0,5,10,15,20,25,30]],[3],[12],[25],[15],[24],[8]]],\"expected\":[null,0,1,1,0,0,1]}]}";
}
