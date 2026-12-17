// LeetCode 3666 · 使二进制字符串全为 1 的最少操作次数 / Minimum Operations to Equalize Binary String · Hard
// 配套笔记  ../LT_3666_高级查询数据结构_使二进制字符串全为_1_的最少操作次数.md
// 手算样例 1（参数列表 → 参考结果）  ["110",1] → 1
// 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
// 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1502
// https://leetcode.cn/problems/minimum-operations-to-equalize-binary-string/
// BFS + 有序集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3666.Minimum%20Operations%20to%20Equalize%20Binary%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS + 有序集合
// 一次翻转恰好 $k$ 个位置，目标是全 $1$。状态可用「当前 $0$ 的个数」表示，因为具体哪些位为 $0$ 不影响可翻转范围。 从 $cur$ 个 $0$ 出发，可翻 $x$ 个 $0$（其余翻 $1$），新的 $0$ 个数为 $cur+k-2x$，且 $x$ 落在 $[max(k-n+cur,0),min(cur,k)]$。到达的 $0$ 个数构成一段同奇偶区间。 按奇偶分两个有序集合存放尚未访问的计数。BFS 弹出 $cur$，把 $[l,r]$ 内同奇偶的值全部入队并删除。到达 $0$ 的层数即为最少操作；集合空则无解。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 O(n) 是 BFS 过程中可能访问的状态数量，而 O(log n) 是在有序集合中插入和删除元素的时间复杂度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3666.Minimum%20Operations%20to%20Equalize%20Binary%20String/README.md
namespace method1 {
class Solution {
public:
    int minOperations(string s, int k) {
        int n = s.size();

        set<int> ts[2];
        for (int i = 0; i <= n; i++) {
            ts[i % 2].insert(i);
        }

        int cnt0 = count(s.begin(), s.end(), '0');
        ts[cnt0 % 2].erase(cnt0);

        queue<int> q;
        q.push(cnt0);

        int ans = 0;

        while (!q.empty()) {
            for (int size = q.size(); size > 0; --size) {
                int cur = q.front();
                q.pop();
                if (cur == 0) {
                    return ans;
                }

                int l = cur + k - 2 * min(cur, k);
                int r = cur + k - 2 * max(k - n + cur, 0);

                auto& t = ts[l % 2];
                // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                auto it = t.lower_bound(l);

                while (it != t.end() && *it <= r) {
                    q.push(*it);
                    it = t.erase(it);
                }
            }
            ans++;
        }

        return -1;
    }
};
}

// 解法 2 · 数学
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-operations-to-equalize-binary-string.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

// math
class Solution {
public:
    int minOperations(string s, int k) {
        const auto& ceil_divide = [](int a, int b) {
            return (a + b - 1) / b;
        };

        const int zero = ranges::count(s, '0');
        if (size(s) == k) {
            return zero == 0 ? 0 : (zero == size(s) ? 1 : -1);
        }
        int result = size(s) + 1;
        if ((k & 1) == (zero & 1)) {
            int i = max(ceil_divide(zero, k), ceil_divide(size(s) - zero, size(s) - k));
            if ((i & 1) == 0) {
                ++i;
            }
            // result 是滚动维护的历史最小值。新候选 i 不能改进时保留原值。
            result = min(result, i);
        }
        if ((zero & 1) == 0) {
            int i = max(ceil_divide(zero, k), ceil_divide(zero, size(s) - k));
            if ((i & 1) == 1) {
                ++i;
            }
            result = min(result, i);
        }
        return result <= size(s) ? result : -1;
    }
};
}

using Solution = method1::Solution;
