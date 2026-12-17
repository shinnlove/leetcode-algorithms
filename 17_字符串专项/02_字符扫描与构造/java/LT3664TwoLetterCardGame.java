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
 * LeetCode 3664 · 两个字母卡牌游戏 / Two-Letter Card Game · Medium
 * 配套笔记  ../LT_3664_字符串专项_两个字母卡牌游戏.md
 * 手算样例 1（参数列表 → 参考结果）  [["aa","ab","ba","ac"],"a"] → 2
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1866
 * https://leetcode.cn/problems/two-letter-card-game/
 * 按匹配位置分组计数、优化前
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/two-letter-card-game.cpp
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/164/b/README.md
 */
public class LT3664TwoLetterCardGame {
    public int score(String[] cards,char x) {
        return new Method1.Solution().score(cards, x);
    }

    public int scoreV2(String[] cards, char x) {
        return new Method2.Solution().score(cards, x);
    }

    /**
     * 解法 1 · 按匹配位置分组计数
     * x 在首位和末位的牌分开组对。每组最多配 min(总数/2, 总数−最高频) 对；xx 先匹配余牌，再用两张 xx 拆开一个已有牌对。
     * 时间 O(n + 26)，空间 O(26)
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/two-letter-card-game.cpp
     */
    public static class Method1 {
        public static class Solution {
            public int score(String[] cards,char x){
                int[][] counts=new int[2][26];int both=0;
                for(String s:cards){char a=s.charAt(0),b=s.charAt(1);
                    if(a==x && b==x)both++;else if(a==x)counts[0][b-'a']++;else if(b==x)counts[1][a-'a']++;
                }
                int pairs=0,left=0;for(int[] row:counts){int sum=0,largest=0;for(int v:row){sum+=v;largest=Math.max(largest,v);}
                    int pc=Math.min(sum/2,sum-largest);pairs+=pc;left+=sum-2*pc;}
                int add=Math.min(left,both);return pairs+add+Math.min(pairs,(both-add)/2);
            }
        }
    }

    /**
     * 解法 2 · 优化前
     * 注意字符串长度只有 $2$。 题目要求所选字符串必须包含 $x$，所以我们能选的字符串有两组： - 第一组：字符串的第一个字母是 $x$，即 $xa,xb,xc,\ldots$ - 第二组：字符串的第二个字母是 $x$，即 $ax,bx,cx,\ldots$ 比如从第一组中选一个 $xa$ 和 $xb$，这两个字符串恰好有一个下标上的字母不同，根据题意，它们是兼容的，可以消除，得分加一。 比如从第一组中选一个 $xa$，从第二组中选一个 $bx$，这两个字符串有两个下标上的字母不同，不符合要求，所以不能这么选。 看上去，第一组和第二组互相独立？然而字符串 $xx$ 在两组中都有。 从特殊到一般。首先思考，在没有 $xx$ 字符串的情况下，要怎么做。 在这种情况下，第一组和第二组是互相独立的，可以分别计算。 对于每一组，问题相当于： - 给定数组 $a$，每次操作，删除 $a$ 中的两个不同元素（配对）。
     * 时间复杂度：O(n + ／\Sigma／)，其中 n 是 cards 的长度，／\Sigma／=10 是字符集合的大小。 空间复杂度：O(／\Sigma／)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/164/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int score(String[] cards, char x) {
                int[] cnt1 = new int[10]; // 题目保证只有前 10 个小写字母
                int[] cnt2 = new int[10];
                for (String s : cards) {
                    // 1. 样例 1 中，观察本行执行后 c0 的变化（节选）  a → a → b → a。
                    char c0 = s.charAt(0);
                    char c1 = s.charAt(1);
                    if (c0 == x) {
                        cnt1[c1 - 'a']++; // 统计形如 x? 的每个 ? 的出现次数
                    } else if (c1 == x) {
                        cnt2[c0 - 'a']++; // 统计形如 ?x 的每个 ? 的出现次数（不含 xx）
                    }
                }

                int[] res1 = getSumAndMax(cnt1, x);
                int[] res2 = getSumAndMax(cnt2, x);
                int sum1 = res1[0], max1 = res1[1];
                int sum2 = res2[0], max2 = res2[1];

                int cntXX = cnt1[x - 'a'];
                int ans = 0;
                // 枚举分配 k 个 xx 给第一组，其余的 xx 给第二组
                for (int k = 0; k <= cntXX; k++) {
                    int score1 = calcScore(sum1, max1, k);
                    int score2 = calcScore(sum2, max2, cntXX - k);
                    // 2. ans 是滚动维护的历史最大值。新候选 score1 + score2 不能改进时保留原值。
                    ans = Math.max(ans, score1 + score2);
                }
                return ans;
            }

            // 计算除了 x 以外的出现次数之和 sum，出现次数最大值 mx
            private int[] getSumAndMax(int[] cnt, char x) {
                int sum = 0, mx = 0;
                for (int i = 0; i < cnt.length; i++) {
                    if (i != x - 'a') {
                        sum += cnt[i];
                        // 3. mx 是滚动维护的历史最大值。新候选 cnt[i] 不能改进时保留原值。
                        mx = Math.max(mx, cnt[i]);
                    }
                }
                return new int[]{sum, mx};
            }

            // 计算这一组在得到 k 个 xx 后的得分
            private int calcScore(int sum, int mx, int k) {
                sum += k;
                // 4. mx 是滚动维护的历史最大值。新候选 k 不能改进时保留原值。
                mx = Math.max(mx, k);
                return Math.min(sum / 2, sum - mx);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3664, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3664,\"name\":\"score\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"aa\",\"ab\",\"ba\",\"ac\"],\"a\"],\"expected\":2},{\"inputs\":[[\"aa\",\"ab\",\"ba\"],\"a\"],\"expected\":1},{\"inputs\":[[\"aa\",\"ab\",\"ba\",\"ac\"],\"b\"],\"expected\":0}]}";
}
