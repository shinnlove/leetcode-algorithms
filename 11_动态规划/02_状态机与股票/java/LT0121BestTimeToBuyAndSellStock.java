package com.shinnlove.springall.algorithm.leetcode.dp_11.stocks;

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
 * LeetCode 121 · 买卖股票的最佳时机 / Best Time to Buy and Sell Stock · Easy
 * 配套笔记  ../LT_0121_动态规划_买卖股票的最佳时机.md
 * 手算样例 1（参数列表 → 参考结果）  [[7,1,5,3,6,4]] → 5
 * 自测  价格只跌时答案为 0。每个卖出日都只能使用此前的买入价。
 * 11_动态规划 / 02_状态机与股票 · 全局 #23
 * https://leetcode.cn/problems/best-time-to-buy-and-sell-stock/
 * 枚举 + 维护前缀最小值、相邻日收益上的最大子数组、分治合并最低买价与最高卖价
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0121.Best%20Time%20to%20Buy%20and%20Sell%20Stock/README.md
 * 本版依据题面条件独立编写
 */
public class LT0121BestTimeToBuyAndSellStock {
    public int maxProfit(int[] prices) {
        return new Method1.Solution().maxProfit(prices);
    }

    public int maxProfitV2(int[] a) {
        return new Method2.Solution().maxProfit(a);
    }

    public int maxProfitV3(int[] a) {
        return new Method3.Solution().maxProfit(a);
    }

    /**
     * 解法 1 · 枚举 + 维护前缀最小值
     * 只能买卖一次，枚举所有买入卖出下标对是 $O(n^2)$； $n$ 可达 $10^5$。对固定卖出日，最优买入价是它之前的最低价。扫描时维护前缀最小值，用当天价格减它更新答案，再把当天纳入前缀最小。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0121.Best%20Time%20to%20Buy%20and%20Sell%20Stock/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxProfit(int[] prices) {
                // 把今天当作卖出日，历史最低买入价能给出截至今天的最佳买卖差额。
                int ans = 0, mi = prices[0];
                for (int v : prices) {
                    ans = Math.max(ans, v - mi);
                    mi = Math.min(mi, v);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 相邻日收益上的最大子数组
     * 买卖收益等于持有期间每日涨跌之和。维护以今天收盘结尾的最大收益，负收益可以通过今天重新开始交易而清零。
     * 时间 O(n)，辅助 O(1)。
     * 本版依据题面条件独立编写
     */
    public static class Method2 {
        public static class Solution {
            public int maxProfit(int[] a){
                int ending=0,best=0;
                for(int i=1;i<a.length;i++){
                    // best 是滚动维护的历史最大值。新候选 ending 不能改进时保留原值。
                    ending=Math.max(0,ending+a[i]-a[i-1]);best=Math.max(best,ending);
                }
                return best;
            }
        }
    }

    /**
     * 解法 3 · 分治合并最低买价与最高卖价
     * 区间返回最低价、最高价和内部最大利润。跨区间交易只能在左半买、右半卖，因此额外候选只有右侧最高价减左侧最低价。
     * 时间 O(n)，递归栈 O(log n)。
     * 本版依据题面条件独立编写
     */
    public static class Method3 {
        public static class Solution {
            private int[] split(int[] a,int l,int r){
                if(r-l==1)return new int[]{a[l],a[l],0};
                int m=l+(r-l)/2;int[] x=split(a,l,m),y=split(a,m,r);
                return new int[]{Math.min(x[0],y[0]),Math.max(x[1],y[1]),Math.max(y[1]-x[0],Math.max(x[2],y[2]))};
            }
            public int maxProfit(int[] a){return a.length==0?0:split(a,0,a.length)[2];}
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(121, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":121,\"name\":\"maxProfit\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[7,1,5,3,6,4]],\"expected\":5},{\"inputs\":[[7,6,4,3,1]],\"expected\":0},{\"inputs\":[[6,9,3]],\"expected\":3},{\"inputs\":[[8,6,3]],\"expected\":0},{\"inputs\":[[5,8,5]],\"expected\":3},{\"inputs\":[[3,3,3,8]],\"expected\":5},{\"inputs\":[[2,5,5,5,8]],\"expected\":6},{\"inputs\":[[2,8,4,8,9,9]],\"expected\":7},{\"inputs\":[[5,7,5,4,4]],\"expected\":2},{\"inputs\":[[5]],\"expected\":0},{\"inputs\":[[3,0,4,6,1,7]],\"expected\":7},{\"inputs\":[[6,7,9,0,5,1,1,4,9]],\"expected\":9},{\"inputs\":[[8,8,3,2,2,0,7,6,9]],\"expected\":9},{\"inputs\":[[2,7,0,1,5,9,6]],\"expected\":9},{\"inputs\":[[4,5,7,9,4,1,3]],\"expected\":5},{\"inputs\":[[4,7,1,6,2,9,2]],\"expected\":8},{\"inputs\":[[2,0]],\"expected\":0},{\"inputs\":[[8,6,8,7,0,7]],\"expected\":7},{\"inputs\":[[8,1,6,0,8,9,8]],\"expected\":9},{\"inputs\":[[2,4,0,7]],\"expected\":7},{\"inputs\":[[9,7,3,2,4,5,4,5,8]],\"expected\":6},{\"inputs\":[[6,9,3,9,9,6]],\"expected\":6},{\"inputs\":[[8,5,8,1]],\"expected\":3},{\"inputs\":[[4,7,4,4,4,7,3,7,5]],\"expected\":4},{\"inputs\":[[6,6,7,6,3,8]],\"expected\":5},{\"inputs\":[[9,2,1,2,9,0,7]],\"expected\":8},{\"inputs\":[[7,9,3,0,3]],\"expected\":3},{\"inputs\":[[1,8,1,5,7]],\"expected\":7},{\"inputs\":[[4,7,2,5]],\"expected\":3},{\"inputs\":[[4,8]],\"expected\":4},{\"inputs\":[[5,2,5,6,3,7,6,0,5]],\"expected\":5},{\"inputs\":[[9,5,1,2,2,6]],\"expected\":5},{\"inputs\":[[4,8,6,9,7]],\"expected\":5},{\"inputs\":[[7,9,1,0,1,8,4]],\"expected\":8}]}";
}
