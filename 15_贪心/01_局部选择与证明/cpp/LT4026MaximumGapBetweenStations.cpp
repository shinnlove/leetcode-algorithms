// LeetCode 4026 · 工位的最大间隔 / Maximum Gap Between Stations · Medium
// 配套笔记  ../LT_4026_贪心_工位的最大间隔.md
// 手算样例 1（参数列表 → 参考结果）  ["aa","aaaa"] → 3
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1493
// https://leetcode.cn/problems/maximum-gap-between-stations/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/4000-4099/4026.Maximum%20Gap%20Between%20Stations/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 最大间隔只可能出现在某对相邻工人之间。要拉大 $(i,i+1)$，左侧工人应尽量靠左、右侧尽量靠右，且技能必须与工位匹配。 从右向左预处理每人在「更右侧工人已占更右工位」时能分到的最右匹配位置，再从左向右把当前工人放到最左匹配工位，用二者之差更新答案。 只有一名工人时不存在间隔，答案为 $0$。
// 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 和 m 分别是字符串 skill 和 station 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/4000-4099/4026.Maximum%20Gap%20Between%20Stations/README.md
namespace method1 {
class Solution {
public:
    int maximumGap(string skill, string station) {
        int n = skill.size();
        int m = station.size();

        vector<int> suf(n);
        int j = m - 1;

        for (int i = n - 1; i > 0; i--) {
            while (station[j] != skill[i]) {
                j--;
            }

            suf[i] = j;
            j--;
        }

        int ans = 0;
        int pre = 0;

        for (int i = 0; i < n - 1; i++) {
            while (station[pre] != skill[i]) {
                pre++;
            }

            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, suf[i + 1] - pre);
            pre++;
        }

        return ans;
    }
};
}

using Solution = method1::Solution;
