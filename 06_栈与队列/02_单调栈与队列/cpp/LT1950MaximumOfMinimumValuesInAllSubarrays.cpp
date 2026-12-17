// LeetCode 1950 · 所有子数组最小值中的最大值 / Maximum of Minimum Values in All Subarrays · Medium
// 配套笔记  ../LT_1950_栈与队列_所有子数组最小值中的最大值.md
// 手算样例 1（参数列表 → 参考结果）  [[0,1,2,4]] → [4,2,1,0]
// 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
// 06_栈与队列 / 02_单调栈与队列 · 全局 #1718
// https://leetcode.cn/problems/maximum-of-minimum-values-in-all-subarrays/
// 单调栈、滑动窗口 (Monotonic Deque)、并查集
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1950.Maximum%20of%20Minimum%20Values%20in%20All%20Subarrays/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-of-minimum-values-in-all-subarrays.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 单调栈
// 对每个长度 $k$ 求所有窗口最小值的最大值。滑动窗口最值再取 $max$ 为 $O(n)$ 每个 $k$，总 $O(n^2)$。 以 $nums[i]$ 为最小值的最长区间由其左右严格更小的位置决定，该区间长度 $m$ 意味着 $nums[i]$ 可充当所有 $≤ m$ 的答案候选。 单调栈求左右边界，写入 $ans[m-1]$，再从大到小用 $ans[i+1]$ 更新 $ans[i]$，因为更长窗口的最优值也可用于更短窗口。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1950.Maximum%20of%20Minimum%20Values%20in%20All%20Subarrays/README.md
namespace method1 {
class Solution {
public:
    vector<int> findMaximums(vector<int>& nums) {
        int n = nums.size();
        vector<int> left(n, -1);
        vector<int> right(n, n);
        // 1. 栈内保留尚有可能参与后续比较的项。观察压入的是下标还是数值，二者能恢复的信息不同。
        stack<int> stk;
        for (int i = 0; i < n; ++i) {
            // 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while (!stk.empty() && nums[stk.top()] >= nums[i]) {
                stk.pop();
            }
            if (!stk.empty()) {
                left[i] = stk.top();
            }
            stk.push(i);
        }
        stk = stack<int>();
        for (int i = n - 1; i >= 0; --i) {
            while (!stk.empty() && nums[stk.top()] >= nums[i]) {
                stk.pop();
            }
            if (!stk.empty()) {
                right[i] = stk.top();
            }
            stk.push(i);
        }
        vector<int> ans(n);
        for (int i = 0; i < n; ++i) {
            int m = right[i] - left[i] - 1;
            ans[m - 1] = max(ans[m - 1], nums[i]);
        }
        for (int i = n - 2; i >= 0; --i) {
            ans[i] = max(ans[i], ans[i + 1]);
        }
        return ans;
    }
};
}

// 解法 2 · 滑动窗口 (Monotonic Deque)
// 时间: O(n ^ 2) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-of-minimum-values-in-all-subarrays.md
namespace method2 {
class Solution {
public:
    vector<int> findMaximums(vector<int>& nums) {
        int n = nums.size();
        vector<int> res(n, 0);
        for (int k = 1; k <= n; k++) {
            deque<int> q;
            for (int r = 0; r < n; r++) {
                while (!q.empty() && nums[q.back()] >= nums[r]) {
                    q.pop_back();
                }
                q.push_back(r);
                if (q.front() <= r - k) {
                    q.pop_front();
                }
                if (r >= k - 1) {
                    res[k - 1] = max(res[k - 1], nums[q.front()]);
                }
            }
        }
        return res;
    }
};
}

// 解法 3 · 并查集
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-of-minimum-values-in-all-subarrays.md
namespace method3 {
class DSU {
public:
    vector<int> parent;
    vector<int> size;

    DSU(int n) {
        parent.resize(n);
        size.resize(n, 1);
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    int find(int node) {
        int cur = node;
        while (cur != parent[cur]) {
            parent[cur] = parent[parent[cur]];
            cur = parent[cur];
        }
        return cur;
    }

    bool unionSets(int u, int v) {
        int pu = find(u);
        int pv = find(v);
        if (pu == pv) {
            return false;
        }
        if (size[pv] > size[pu]) {
            swap(pu, pv);
        }
        parent[pv] = pu;
        size[pu] += size[pv];
        return true;
    }

    int getSize(int node) {
        return size[find(node)];
    }
};

class Solution {
public:
    vector<int> findMaximums(vector<int>& nums) {
        int n = nums.size();
        vector<int> order(n);
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        sort(order.begin(), order.end(), [&](int a, int b) {
            return nums[a] > nums[b];
        });

        DSU dsu(n);
        vector<bool> active(n, false);
        vector<int> res(n, 0);
        int filled = 0;
        for (int i : order) {
            active[i] = true;
            if (i > 0 && active[i - 1]) {
                dsu.unionSets(i, i - 1);
            }
            if (i < n - 1 && active[i + 1]) {
                dsu.unionSets(i, i + 1);
            }
            int size = dsu.getSize(i);
            // 边界自测  令 filled 恰好等于 size，不会进入循环体。若改变比较符号，最小反例是什么？
            while (filled < size) {
                res[filled] = nums[i];
                filled++;
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
