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
 * LeetCode 4026 · 工位的最大间隔 / Maximum Gap Between Stations · Medium
 * 配套笔记  ../LT_4026_贪心_工位的最大间隔.md
 * 手算样例 1（参数列表 → 参考结果）  ["aa","aaaa"] → 3
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1493
 * https://leetcode.cn/problems/maximum-gap-between-stations/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/4000-4099/4026.Maximum%20Gap%20Between%20Stations/README.md
 */
public class LT4026MaximumGapBetweenStations {
    public int maximumGap(String skill, String station) {
        return new Method1.Solution().maximumGap(skill, station);
    }

    /**
     * 解法 1 · 贪心
     * 最大间隔只可能出现在某对相邻工人之间。要拉大 $(i,i+1)$，左侧工人应尽量靠左、右侧尽量靠右，且技能必须与工位匹配。 从右向左预处理每人在「更右侧工人已占更右工位」时能分到的最右匹配位置，再从左向右把当前工人放到最左匹配工位，用二者之差更新答案。 只有一名工人时不存在间隔，答案为 $0$。
     * 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 和 m 分别是字符串 skill 和 station 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/4000-4099/4026.Maximum%20Gap%20Between%20Stations/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumGap(String skill, String station) {
                int n = skill.length();
                int m = station.length();

                int[] suf = new int[n];
                int j = m - 1;

                for (int i = n - 1; i > 0; i--) {
                    while (station.charAt(j) != skill.charAt(i)) {
                        j--;
                    }

                    suf[i] = j;
                    j--;
                }

                int ans = 0;
                int pre = 0;

                for (int i = 0; i < n - 1; i++) {
                    while (station.charAt(pre) != skill.charAt(i)) {
                        pre++;
                    }

                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, suf[i + 1] - pre);
                    pre++;
                }

                return ans;
            }
        }
    }


    /**
     * 解法 2 · 字符排序键、递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g4001_4100/s4026_maximum_gap_between_stations/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int maximumGap(String skill, String station) {
                if (skill.length() == 1) {
                    return 0;
                }
                return maximumGap(skill.toCharArray(), station.toCharArray());
            }

            private static int maximumGap(char[] skill, char[] station) {
                int n = skill.length;
                int[] last = new int[n];
                int pos = station.length - 1;
                for (int i = n - 1; i >= 0; --i) {
                    while (station[pos] != skill[i]) {
                        --pos;
                    }
                    last[i] = (pos--);
                }
                int result = 0;
                pos = 0;
                for (int i = 0, limit = n - 1; i < limit; ++i) {
                    while (station[pos] != skill[i]) {
                        ++pos;
                    }
                    // result 是滚动维护的历史最大值。新候选 last[i + 1] - pos 不能改进时保留原值。
                    result = Math.max(result, last[i + 1] - pos);
                    ++pos;
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(4026, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":4026,\"name\":\"maximumGap\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aa\",\"aaaa\"],\"expected\":3},{\"inputs\":[\"xyz\",\"xyzz\"],\"expected\":2},{\"inputs\":[\"cbc\",\"cbcdbc\"],\"expected\":4}]}";
}
