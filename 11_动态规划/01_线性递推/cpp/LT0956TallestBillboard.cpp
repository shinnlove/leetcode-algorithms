// LeetCode 956 · 最高的广告牌 / Tallest Billboard · Hard
// 配套笔记  ../LT_0956_动态规划_最高的广告牌.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,6]] → 6
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1894
// https://leetcode.cn/problems/tallest-billboard/
// 记忆化搜索、动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0956.Tallest%20Billboard/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 记忆化搜索
// 三分配钢筋：左柱、右柱或丢弃，使两柱等高且尽量高。 $n$ 不大但子集和较大，枚举 $3^n$ 不可行。状态只需“用到第 $i$ 根、当前高度差 $j$”的最大共同高度。三选一转移，差为 $0$ 时即为可行高度。记忆化避免重复。
// 时间复杂度 O(n × S)，空间复杂度 O(n × S)。其中 n 和 S 分别为 rods 的长度和 rods 中所有元素的和。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0956.Tallest%20Billboard/README.md
namespace method1 {
class Solution {
public:
    int tallestBillboard(vector<int>& rods) {
        int s = accumulate(rods.begin(), rods.end(), 0);
        int n = rods.size();
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[n][s + 1];
        memset(f, -1, sizeof(f));
        function<int(int, int)> dfs = [&](int i, int j) -> int {
            if (i >= n) {
                return j == 0 ? 0 : -(1 << 30);
            }
            if (f[i][j] != -1) {
                // 2. 需要交出的状态是 f[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[i][j];
            }
            int ans = max(dfs(i + 1, j), dfs(i + 1, j + rods[i]));
            // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, dfs(i + 1, abs(j - rods[i])) + min(j, rods[i]));
            return f[i][j] = ans;
        };
        return dfs(0, 0);
    }
};
}

// 解法 2 · 动态规划
// 搜索可改成自底向上： $f[i][j]$ 为前 $i$ 根、高度差 $j$ 的最大共同高度。转移与搜索相同，避免递归常数，答案为 $f[n][0]$。
// 时间复杂度 O(n × S)，空间复杂度 O(n × S)。其中 n 和 S 分别为 rods 的长度和 rods 中所有元素的和。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0956.Tallest%20Billboard/README.md
namespace method2 {
class Solution {
public:
    int tallestBillboard(vector<int>& rods) {
        int n = rods.size();
        int s = accumulate(rods.begin(), rods.end(), 0);
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[n + 1][s + 1];
        memset(f, -0x3f, sizeof(f));
        f[0][0] = 0;
        for (int i = 1, t = 0; i <= n; ++i) {
            int x = rods[i - 1];
            t += x;
            for (int j = 0; j <= t; ++j) {
                f[i][j] = f[i - 1][j];
                if (j >= x) {
                    // 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i][j] = max(f[i][j], f[i - 1][j - x]);
                }
                if (j + x <= t) {
                    f[i][j] = max(f[i][j], f[i - 1][j + x] + x);
                }
                if (j < x) {
                    f[i][j] = max(f[i][j], f[i - 1][x - j] + x - j);
                }
            }
        }
        // 3. 需要交出的状态是 f[n][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n][0];
    }
};
}

// 解法 3 · 动态规划、哈希计数
// 时间 O(n * 3^(n/2))，空间 O(3^(n/2))
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/tallest-billboard.cpp
namespace method3 {
// Time:  O(n * 3^(n/2))
// Space: O(3^(n/2))

class Solution {
public:
    int tallestBillboard(vector<int>& rods) {
        auto left = dp(rods.cbegin(), rods.cbegin() + rods.size() / 2);
        auto right = dp(rods.cbegin() + rods.size() / 2, rods.cend());
        int result = 0;
        for (const auto& kvp : left) {
            if (right.count(kvp.first)) {
                result = max(result,
                             left[kvp.first] + right[kvp.first] + kvp.first);
            }
        }
        return result;
    }
                              
private:
    unordered_map<int, int> dp(vector<int>::const_iterator it,
                               vector<int>::const_iterator end) {
        unordered_map<int, int> lookup;
        lookup[0] = 0;
        for (; it != end; ++it) {
            unordered_map<int, int> tmp(lookup);
            for (const auto& kvp : tmp) {
                lookup[kvp.first + *it] = max(lookup[kvp.first + *it], kvp.second);
                lookup[abs(kvp.first - *it)] = max(lookup[abs(kvp.first - *it)],
                                                   kvp.second + min(kvp.first, *it));
            }
        }
        return lookup;
    }
};
}

using Solution = method1::Solution;
