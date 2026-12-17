// LeetCode 975 · 奇偶跳 / Odd Even Jump · Hard
// 配套笔记  ../LT_0975_高级查询数据结构_奇偶跳.md
// 手算样例 1（参数列表 → 参考结果）  [[10,13,12,14,15]] → 2
// 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
// 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1141
// https://leetcode.cn/problems/odd-even-jump/
// 有序集合 + 记忆化搜索、有序集合 + 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0975.Odd%20Even%20Jump/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 有序集合 + 记忆化搜索
// 以 dfs(g[i][k], k ^ 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 奇数跳去右侧不小于当前值的最小者，偶数跳去不大于当前值的最大者，问有多少起点能到终点。从每个位置模拟跳跃会重复经过同一状态。从右往左用有序集合记下已出现的值与下标，即可 $O(log n)$ 求出下一步 $g[i][0/1]$。能否到达只取决于 $(i,\text{奇偶})$，记忆化搜索即可。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0975.Odd%20Even%20Jump/README.md
namespace method1 {
class Solution {
public:
    int oddEvenJumps(vector<int>& arr) {
        int n = arr.size();
        map<int, int> d;
        int f[n][2];
        int g[n][2];
        memset(f, 0, sizeof(f));
        for (int i = n - 1; ~i; --i) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            auto it = d.lower_bound(arr[i]);
            g[i][1] = it == d.end() ? -1 : it->second;
            // 相等项也划归左侧。这个插入位置和左边界之差就是相等项的数量。
            it = d.upper_bound(arr[i]);
            g[i][0] = it == d.begin() ? -1 : prev(it)->second;
            d[arr[i]] = i;
        }
        function<int(int, int)> dfs = [&](int i, int k) -> int {
            if (i == n - 1) {
                return 1;
            }
            if (g[i][k] == -1) {
                return 0;
            }
            if (f[i][k] != 0) {
                return f[i][k];
            }
            return f[i][k] = dfs(g[i][k], k ^ 1);
        };
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            ans += dfs(i, 1);
        }
        return ans;
    }
};
}

// 解法 2 · 有序集合 + 动态规划
// 奇数跳去右侧不小于当前值的最小者，偶数跳去不大于当前值的最大者，问有多少起点能到终点。 $n$ 可以到 $2 × 10^4$。全部元素相等时，每一步都落到紧邻的下一个下标，调用链长度就是 $n$，会超出默认递归上限。 从右往左扫描时，有序集合里只有更靠右的下标，所以下一步 $g[i][0/1]$ 要么是更大的下标，要么是 $-1$。 能否到达只取决于 $(i,\text{奇偶})$，并且只依赖更靠右的位置。令 $f[i][k]$ 表示从 $i$ 出发、下一次按奇偶 $k$ 跳能否到终点。 $f[n-1]$ 的两格都为真， $i$ 从 $n-2$ 递减到 $0$，有后继就把 $f[i][k]$ 设成后继上相反奇偶的结果。起点统计 $f[i][1]$。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0975.Odd%20Even%20Jump/README.md
namespace method2 {
class Solution {
public:
    int oddEvenJumps(vector<int>& arr) {
        int n = arr.size();
        map<int, int> d;
        int g[n][2];
        for (int i = n - 1; ~i; --i) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            auto it = d.lower_bound(arr[i]);
            g[i][1] = it == d.end() ? -1 : it->second;
            // 1. 相等项也划归左侧。这个插入位置和左边界之差就是相等项的数量。
            it = d.upper_bound(arr[i]);
            g[i][0] = it == d.begin() ? -1 : prev(it)->second;
            d[arr[i]] = i;
        }
        int f[n][2];
        memset(f, 0, sizeof(f));
        f[n - 1][0] = f[n - 1][1] = 1;
        for (int i = n - 2; ~i; --i) {
            for (int k = 0; k < 2; ++k) {
                int j = g[i][k];
                if (j != -1) {
                    f[i][k] = f[j][k ^ 1];
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            // 2. 本轮对 ans 的贡献是 f[i][1]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += f[i][1];
        }
        return ans;
    }
};
}

// 解法 3 · 排序、栈
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/odd-even-jump.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

class Solution {
public:
    int oddEvenJumps(vector<int>& A) {
        vector<int> idx(A.size());
        iota(idx.begin(), idx.end(), 0);
        
        sort(idx.begin(), idx.end(),
             [&](int a, int b) {
                 return A[a] != A[b] ? A[a] < A[b] : a < b;
             });
        const auto& next_higher = findNext(idx);
        sort(idx.begin(), idx.end(),
             [&](int a, int b) {
                 return A[a] != A[b] ? A[a] > A[b] : a < b;
             });
        const auto& next_lower = findNext(idx);

        vector<bool> odd(A.size()), even(A.size());
        odd.back() = even.back() = true;
        for (int i = A.size() - 2; i >= 0; --i) {
            if (next_higher[i] != -1) {
                odd[i] = even[next_higher[i]];
            }
            if (next_lower[i] != -1) {
                even[i] = odd[next_lower[i]];
            }
        }
        return count(odd.cbegin(), odd.cend(), true);
    }

private:
    vector<int> findNext(const vector<int>& idx) {
        vector<int> result(idx.size(), -1);
        vector<int> stack;
        for (const auto& i : idx) {
            while (!stack.empty() && stack.back() < i) {
                result[stack.back()] = i, stack.pop_back();
            }
            stack.emplace_back(i);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
