// LeetCode 1665 · 完成所有任务的最少初始能量 / Minimum Initial Energy to Finish Tasks · Hard
// 配套笔记  ../LT_1665_贪心_完成所有任务的最少初始能量.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,4],[4,8]]] → 8
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1407
// https://leetcode.cn/problems/minimum-initial-energy-to-finish-tasks/
// 贪心 + 自定义排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1665.Minimum%20Initial%20Energy%20to%20Finish%20Tasks/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 自定义排序
// 每项任务有实际消耗 $a_i$ 与门槛 $m_i$，顺序可任选，求最小初始能量。 $n$ 达 $10^5$，应确定最优次序再一次扫描。 完成最后一项时， $E-\sum_{i<n}a_i ≥ m_n$，整理后发现应让最后一项的 $m-a$ 尽量小，即按 $a-m$ 升序排列。 排序后若当前能量不足门槛则补齐，再减去 $a$，累计补齐量即答案。
// 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为任务数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1665.Minimum%20Initial%20Energy%20to%20Finish%20Tasks/README.md
namespace method1 {
class Solution {
public:
    int minimumEffort(vector<vector<int>>& tasks) {
        sort(tasks.begin(), tasks.end(), [&](const auto& a, const auto& b) { return a[0] - a[1] < b[0] - b[1]; });
        int ans = 0, cur = 0;
        for (auto& task : tasks) {
            int a = task[0], m = task[1];
            if (cur < m) {
                // 本轮对 ans 的贡献是 m - cur。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += m - cur;
                cur = m;
            }
            cur -= a;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
