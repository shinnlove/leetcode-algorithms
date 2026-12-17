package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 1366 · 通过投票对团队排名 / Rank Teams by Votes · Medium
 * 配套笔记  ../LT_1366_字符串专项_通过投票对团队排名.md
 * 手算样例 1（参数列表 → 参考结果）  [["ABC","ACB","ABC","ACB","ACB"]] → "ACB"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1385
 * https://leetcode.cn/problems/rank-teams-by-votes/
 * 计数 + 自定义排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1366.Rank%20Teams%20by%20Votes/README.md
 */
public class LT1366RankTeamsByVotes {
    public String rankTeams(String[] votes) {
        return new Method1.Solution().rankTeams(votes);
    }

    /**
     * 解法 1 · 计数 + 自定义排序
     * 多名候选人按各排名上的得票依次比较，并列再按字母。直接对每对候选人扫全部选票是 $O(m^2 n)$。先按人统计每个名次的票数向量，再对该向量与字母的相反序做一次排序，向量较大者靠前。
     * 时间复杂度 O(nm + m^2 log m)，空间复杂度 O(m^2)。其中 n 是 votes 的长度，而 m 是候选人的数量，即 votes[0] 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1366.Rank%20Teams%20by%20Votes/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String rankTeams(String[] votes) {
                int m = votes[0].length();
                int[][] cnt = new int[26][m + 1];
                for (var vote : votes) {
                    for (int i = 0; i < m; ++i) {
                        // cnt 以 vote.charAt(i) - 'A'][i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        ++cnt[vote.charAt(i) - 'A'][i];
                    }
                }
                Character[] s = new Character[m];
                for (int i = 0; i < m; ++i) {
                    s[i] = votes[0].charAt(i);
                }
                Arrays.sort(s, (a, b) -> {
                    int i = a - 'A', j = b - 'A';
                    for (int k = 0; k < m; ++k) {
                        if (cnt[i][k] != cnt[j][k]) {
                            return cnt[j][k] - cnt[i][k];
                        }
                    }
                    return a - b;
                });
                StringBuilder ans = new StringBuilder();
                for (var c : s) {
                    ans.append(c);
                }
                return ans.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1366, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1366,\"name\":\"rankTeams\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"ABC\",\"ACB\",\"ABC\",\"ACB\",\"ACB\"]],\"expected\":\"ACB\"},{\"inputs\":[[\"WXYZ\",\"XYZW\"]],\"expected\":\"XWYZ\"},{\"inputs\":[[\"ZMNAGUEDSJYLBOPHRQICWFXTVK\"]],\"expected\":\"ZMNAGUEDSJYLBOPHRQICWFXTVK\"}]}";
}
