// LeetCode 1833 · 雪糕的最大数量 / Maximum Ice Cream Bars · Medium
// 配套笔记  ../LT_1833_贪心_雪糕的最大数量.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,2,4,1],7] → 4
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1345
// https://leetcode.cn/problems/maximum-ice-cream-bars/
// 贪心 + 排序、状态遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1833.Maximum%20Ice%20Cream%20Bars/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/237/b/1833.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 排序
// 预算固定，买尽可能多支雪糕，顺序不限。若优先买贵的，数量一定不会更多。 按价格升序购买，直到下一支超过剩余硬币。排序后一次扫描即得最大支数。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 costs 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1833.Maximum%20Ice%20Cream%20Bars/README.md
namespace method1 {
class Solution {
public:
    int maxIceCream(vector<int>& costs, int coins) {
        // 先确定 costs 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        sort(costs.begin(), costs.end());
        int n = costs.size();
        for (int i = 0; i < n; ++i) {
            if (coins < costs[i]) return i;
            coins -= costs[i];
        }
        return n;
    }
};
}

// 解法 2 · 逐项维护状态
// - 时间复杂度：$O(nlog n)$，其中 $n$ 是 $costs$ 的长度。 - 空间复杂度：$O(1)$。忽略排序的栈开销。
// 时间复杂度：O(n + U)，其中 n 是 costs 的长度，U=max(costs)。 空间复杂度：O(U)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/237/b/1833.md
namespace method2 {
class Solution {
public:
    int maxIceCream(vector<int>& costs, int coins) {
        int mx = ranges::max(costs);
        vector<int> cnt(mx + 1);
        for (int cost : costs) {
            // 1. cnt 以 cost 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[cost]++;
        }

        // 按照价格从低到高买
        int ans = 0;
        for (int cost = 1; cost <= mx && cost <= coins; cost++) {
            int num = min(cnt[cost], coins / cost);
            coins -= cost * num; // 买 num 根雪糕
            // 2. 本轮对 ans 的贡献是 num。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += num;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
