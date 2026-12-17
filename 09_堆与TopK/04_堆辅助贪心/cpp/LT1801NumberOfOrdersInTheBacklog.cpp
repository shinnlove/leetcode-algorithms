// LeetCode 1801 · 积压订单中的订单总数 / Number of Orders in the Backlog · Medium
// 配套笔记  ../LT_1801_堆与TopK_积压订单中的订单总数.md
// 手算样例 1（参数列表 → 参考结果）  [[[10,5,0],[15,2,1],[25,1,1],[30,4,0]]] → 6
// 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
// 09_堆与TopK / 04_堆辅助贪心 · 全局 #1860
// https://leetcode.cn/problems/number-of-orders-in-the-backlog/
// 优先队列（大小根堆） + 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1801.Number%20of%20Orders%20in%20the%20Backlog/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 优先队列（大小根堆） + 模拟
// 每笔订单都可能与当前积压中价格更优的对手盘成交，剩余部分再进入积压。若每次成交都线性扫描全部积压订单，单次匹配可至 $O(n)$，整体为 $O(n^2)$。 $n ≤ 10^5$，无法接受。 采购只要不高于报价的最低卖单，销售只要不低于报价的最高买单。为此分别用小根堆维护卖单、大根堆维护买单，堆顶即当前最优对手价。按输入顺序弹出并扣减数量，未成交部分再入堆，最后统计两堆剩余数量并对 $10^9+7$ 取模。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是 orders 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1801.Number%20of%20Orders%20in%20the%20Backlog/README.md
namespace method1 {
class Solution {
public:
    int getNumberOfBacklogOrders(vector<vector<int>>& orders) {
        using pii = pair<int, int>;
        // 1. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pii, vector<pii>, greater<pii>> sell;
        priority_queue<pii> buy;
        for (auto& e : orders) {
            int p = e[0], a = e[1], t = e[2];
            if (t == 0) {
                while (a && !sell.empty() && sell.top().first <= p) {
                    auto [x, y] = sell.top();
                    sell.pop();
                    if (a >= y) {
                        a -= y;
                    } else {
                        sell.push({x, y - a});
                        a = 0;
                    }
                }
                if (a) {
                    buy.push({p, a});
                }
            } else {
                while (a && !buy.empty() && buy.top().first >= p) {
                    auto [x, y] = buy.top();
                    buy.pop();
                    if (a >= y) {
                        a -= y;
                    } else {
                        buy.push({x, y - a});
                        a = 0;
                    }
                }
                if (a) {
                    sell.push({p, a});
                }
            }
        }
        long ans = 0;
        while (!buy.empty()) {
            // 2. 本轮对 ans 的贡献是 buy.top().second。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += buy.top().second;
            buy.pop();
        }
        while (!sell.empty()) {
            // 3. 本轮对 ans 的贡献是 sell.top().second。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += sell.top().second;
            sell.pop();
        }
        const int mod = 1e9 + 7;
        return ans % mod;
    }
};
}

using Solution = method1::Solution;
