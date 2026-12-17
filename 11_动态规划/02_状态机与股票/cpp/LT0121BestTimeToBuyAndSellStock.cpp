// LeetCode 121 · 买卖股票的最佳时机 / Best Time to Buy and Sell Stock · Easy
// 配套笔记  ../LT_0121_动态规划_买卖股票的最佳时机.md
// 手算样例 1（参数列表 → 参考结果）  [[7,1,5,3,6,4]] → 5
// 自测  价格只跌时答案为 0。每个卖出日都只能使用此前的买入价。
// 11_动态规划 / 02_状态机与股票 · 全局 #23
// https://leetcode.cn/problems/best-time-to-buy-and-sell-stock/
// 枚举 + 维护前缀最小值、相邻日收益上的最大子数组、分治合并最低买价与最高卖价
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0121.Best%20Time%20to%20Buy%20and%20Sell%20Stock/README.md
// 本版依据题面条件独立编写
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举 + 维护前缀最小值
// 只能买卖一次，枚举所有买入卖出下标对是 $O(n^2)$； $n$ 可达 $10^5$。对固定卖出日，最优买入价是它之前的最低价。扫描时维护前缀最小值，用当天价格减它更新答案，再把当天纳入前缀最小。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0121.Best%20Time%20to%20Buy%20and%20Sell%20Stock/README.md
namespace method1 {
class Solution {
public:
    int maxProfit(vector<int>& prices) {
        // 把今天当作卖出日，历史最低买入价能给出截至今天的最佳买卖差额。
        int ans = 0, mi = prices[0];
        for (int& v : prices) {
            ans = max(ans, v - mi);
            mi = min(mi, v);
        }
        return ans;
    }
};
}

// 解法 2 · 相邻日收益上的最大子数组
// 买卖收益等于持有期间每日涨跌之和。维护以今天收盘结尾的最大收益，负收益可以通过今天重新开始交易而清零。
// 时间 O(n)，辅助 O(1)。
// 本版依据题面条件独立编写
namespace method2 {
class Solution {
public:
    int maxProfit(vector<int>& a){
        int ending=0,best=0;
        for(int i=1;i<(int)a.size();i++){
            // best 是滚动维护的历史最大值。新候选 ending 不能改进时保留原值。
            ending=max(0,ending+a[i]-a[i-1]);best=max(best,ending);
        }
        return best;
    }
};
}

// 解法 3 · 分治合并最低买价与最高卖价
// 区间返回最低价、最高价和内部最大利润。跨区间交易只能在左半买、右半卖，因此额外候选只有右侧最高价减左侧最低价。
// 时间 O(n)，递归栈 O(log n)。
// 本版依据题面条件独立编写
namespace method3 {
class Solution {
public:
    array<int,3> split(vector<int>& a,int l,int r){
        if(r-l==1)return {a[l],a[l],0};
        int m=l+(r-l)/2;auto x=split(a,l,m), y=split(a,m,r);
        return {min(x[0],y[0]),max(x[1],y[1]),max({x[2],y[2],y[1]-x[0]})};
    }
    int maxProfit(vector<int>& a){return a.empty()?0:split(a,0,a.size())[2];}
};
}

using Solution = method1::Solution;
