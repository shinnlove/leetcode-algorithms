// LeetCode 911 · 在线选举 / Online Election · Medium
// 配套笔记  ../LT_0911_数据结构设计_在线选举.md
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1610
// https://leetcode.cn/problems/online-election/
// 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0911.Online%20Election/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 查询时刻 $t$ 的领先者，票数随投票变化。每次从前往后扫到 $t$ 为线性，查询次数较多时偏慢。 $times$ 严格递增，可预处理每个投票时刻的胜者：平票时取最近投票人。 查询时二分找到 $≤ t$ 的最后一次投票，直接返回该时刻记录的胜者。
// 时间复杂度方面，初始化时，我们需要 O(n) 的时间，查询时，我们需要 O(log n) 的时间。空间复杂度为 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0911.Online%20Election/README.md
namespace method1 {
class TopVotedCandidate {
public:
    TopVotedCandidate(vector<int>& persons, vector<int>& times) {
        int n = persons.size();
        this->times = times;
        wins.resize(n);
        vector<int> cnt(n);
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

    int q(int t) {
        // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        int i = upper_bound(times.begin(), times.end(), t) - times.begin() - 1;
        return wins[i];
    }

private:
    vector<int> times;
    vector<int> wins;
};

/**
 * Your TopVotedCandidate object will be instantiated and called as such:
 * TopVotedCandidate* obj = new TopVotedCandidate(persons, times);
 * int param_1 = obj->q(t);
 */
}

using TopVotedCandidate = method1::TopVotedCandidate;
