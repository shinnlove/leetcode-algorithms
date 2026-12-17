// LeetCode 1383 · 最大的团队表现值 / Maximum Performance of a Team · Hard
// 配套笔记  ../LT_1383_堆与TopK_最大的团队表现值.md
// 手算样例 1（参数列表 → 参考结果）  [6,[2,10,3,1,5,8],[5,4,3,9,7,2],2] → 60
// 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
// 09_堆与TopK / 01_TopK与选择 · 全局 #1113
// https://leetcode.cn/problems/maximum-performance-of-a-team/
// 贪心 + 优先队列（小根堆）、枚举所有候选 (递归)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1383.Maximum%20Performance%20of%20a%20Team/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-performance-of-a-team.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 优先队列（小根堆）
// 至多 $k$ 人，表现值为速度和乘以效率最小值。 $n ≤ 10^5$，枚举子集不可行。按效率从高到低加入：当前效率即团队效率下界，只需在已加入的人中保留速度最大的至多 $k$ 个。小根堆在人数达到 $k$ 时弹出最慢者，同时维护速度和，用和乘当前效率更新答案。
// 时间复杂度 O(n log n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1383.Maximum%20Performance%20of%20a%20Team/README.md
namespace method1 {
class Solution {
public:
    int maxPerformance(int n, vector<int>& speed, vector<int>& efficiency, int k) {
        vector<pair<int, int>> t(n);
        for (int i = 0; i < n; ++i) t[i] = {-efficiency[i], speed[i]};
        // 1. 先确定 t 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        sort(t.begin(), t.end());
        priority_queue<int, vector<int>, greater<int>> q;
        long long ans = 0, tot = 0;
        int mod = 1e9 + 7;
        for (auto& x : t) {
            int s = x.second, e = -x.first;
            // 2. 本轮对 tot 的贡献是 s。手推时保留累加前后的两个值，检查是否多算了一次。
            tot += s;
            ans = max(ans, tot * e);
            q.push(s);
            if (q.size() == k) {
                tot -= q.top();
                q.pop();
            }
        }
        return (int) (ans % mod);
    }
};
}

// 解法 2 · 枚举所有候选 (递归)
// 以 dfs(0, k, INT_MAX, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// The simplest approach is to try all possible subsets of engineers with size at most `k`. For each subset, we compute the sum of speeds and multiply by the minimum efficiency in that subset. We track the maximum performance across all valid subsets. This works because performance is defined as (sum of speeds) \* (minimum efficiency), so we need to consider every combination to find the optimal team.
// 时间: O(2 ^ n) 空间: O(n) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-performance-of-a-team.md
namespace method2 {
class Solution {
private:
    static constexpr int MOD = 1000000007;
    vector<int> speed, efficiency;
    int n;
    long long res;

public:
    int maxPerformance(int n, vector<int>& speed, vector<int>& efficiency, int k) {
        this->n = n;
        this->speed = speed;
        this->efficiency = efficiency;
        res = 0;

        dfs(0, k, INT_MAX, 0);
        return int(res % MOD);
    }

private:
    void dfs(int i, int k, int minEff, long long speedSum) {
        // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
        res = max(res, speedSum * minEff);
        if (i == n || k == 0) return;

        dfs(i + 1, k, minEff, speedSum);
        dfs(i + 1, k - 1, min(minEff, efficiency[i]), speedSum + speed[i]);
    }
};
}

using Solution = method1::Solution;
