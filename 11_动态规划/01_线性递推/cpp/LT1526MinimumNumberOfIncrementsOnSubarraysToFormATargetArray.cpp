// LeetCode 1526 · 形成目标数组的子数组最少增加次数 / Minimum Number of Increments on Subarrays to Form a Target Array · Hard
// 配套笔记  ../LT_1526_动态规划_形成目标数组的子数组最少增加次数.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,2,1]] → 3
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1010
// https://leetcode.cn/problems/minimum-number-of-increments-on-subarrays-to-form-a-target-array/
// 动态规划、线段树
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1526.Minimum%20Number%20of%20Increments%20on%20Subarrays%20to%20Form%20a%20Target%20Array/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-increments-on-subarrays-to-form-a-target-array.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 每次可将一段连续下标同时加一，要把全零数组变成 $target$。 $n$ 与 $target[i]$ 均可达 $10^5$，不能按高度一层层模拟。 一次覆盖 $[i,j]$ 的操作，对前缀 $target[0..i]$ 而言，等价于在更短前缀的最优方案上，仅当 $target[i]$ 高于左侧时才多出高度差这么多次。因此 $f[i]=f[i-1]+max(0,target[i]-target[i-1])$，而 $f[0]=target[0]$。递推只用到前一项，压缩成一次相邻差扫描即可。 我们定义 $f[i]$ 表示得到 $target[0,..i]$ 的最少操作次数，初始时 $f[0] = target[0]$。 对于 $target[i]$，如果 $target[i] ≤ target[i-1]$，则 $f[i] = f[i-1]$；否则 $f[i] = f[i-1] + target[i] - target[i-1]$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 target 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1526.Minimum%20Number%20of%20Increments%20on%20Subarrays%20to%20Form%20a%20Target%20Array/README.md
namespace method1 {
class Solution {
public:
    int minNumberOperations(vector<int>& target) {
        int f = target[0];
        for (int i = 1; i < target.size(); ++i) {
            if (target[i] > target[i - 1]) {
                f += target[i] - target[i - 1];
            }
        }
        return f;
    }
};
}

// 解法 2 · 线段树
// The simulation approach is slow because finding the minimum in each range takes O(n) time. A segment tree allows O(log `n`) range minimum queries, speeding up the overall algorithm. The logic remains the same: divide at the minimum, but now we query the segment tree instead of scanning linearly. This reduces the total time from O(n^2) to O(n log `n`).
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-increments-on-subarrays-to-form-a-target-array.md
namespace method2 {
class SegmentTree {
public:
    int n;
    vector<int> A, tree;
    // 给 INF 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
    const int INF = INT_MAX;

    SegmentTree(vector<int>& arr) {
        A = arr;
        n = arr.size();
        while (__builtin_popcount(n) != 1) {
            A.push_back(INF);
            n++;
        }
        tree.resize(2 * n);
        build();
    }

    void build() {
        for (int i = 0; i < n; ++i) {
            tree[n + i] = i;
        }
        for (int j = n - 1; j >= 1; --j) {
            int a = tree[j << 1], b = tree[(j << 1) | 1];
            tree[j] = A[a] <= A[b] ? a : b;
        }
    }

    int query(int ql, int qh) {
        return _query(1, 0, n - 1, ql, qh);
    }

    int _query(int node, int l, int h, int ql, int qh) {
        if (ql > h || qh < l) return -1;
        if (l >= ql && h <= qh) return tree[node];
        int mid = (l + h) >> 1;
        int a = _query(node << 1, l, mid, ql, qh);
        int b = _query((node << 1) | 1, mid + 1, h, ql, qh);
        if (a == -1) return b;
        if (b == -1) return a;
        return A[a] <= A[b] ? a : b;
    }
};

class Solution {
public:
    int minNumberOperations(vector<int>& target) {
        SegmentTree seg(target);
        return rec(0, target.size() - 1, 0, target, seg);
    }

    int rec(int l, int r, int h, vector<int>& target, SegmentTree& seg) {
        if (l > r) return 0;
        int minIdx = seg.query(l, r);
        int res = target[minIdx] - h;
        res += rec(l, minIdx - 1, target[minIdx], target, seg);
        res += rec(minIdx + 1, r, target[minIdx], target, seg);
        return res;
    }
};
}

// 解法 3 · 模拟
// Think of building the target array as painting horizontal layers. Each operation increments a contiguous subarray by `1`, which is like painting one layer. We can recursively find the minimum element in a range, paint up to that height, then solve the left and right portions independently. The minimum element acts as a "floor" that separates the problem into independent subproblems. We paint `min_value - current_height` lay…
// 时间: O(n ^ 2) 空间: O(n) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-increments-on-subarrays-to-form-a-target-array.md
namespace method3 {
class Solution {
public:
    int minNumberOperations(vector<int>& target) {
        return rec(target, 0, target.size() - 1, 0);
    }

private:
    int rec(vector<int>& target, int l, int r, int h) {
        if (l > r) return 0;

        int minIdx = l;
        for (int i = l + 1; i <= r; i++) {
            if (target[i] < target[minIdx]) {
                minIdx = i;
            }
        }

        int res = target[minIdx] - h;
        res += rec(target, l, minIdx - 1, target[minIdx]);
        res += rec(target, minIdx + 1, r, target[minIdx]);

        return res;
    }
};
}

using Solution = method1::Solution;
