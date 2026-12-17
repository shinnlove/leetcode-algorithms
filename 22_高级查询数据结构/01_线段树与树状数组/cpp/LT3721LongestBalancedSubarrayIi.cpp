// LeetCode 3721 · 最长平衡子数组 II / Longest Balanced Subarray II · Hard
// 配套笔记  ../LT_3721_高级查询数据结构_最长平衡子数组_II.md
// 手算样例 1（参数列表 → 参考结果）  [[2,5,4,3]] → 4
// 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
// 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1315
// https://leetcode.cn/problems/longest-balanced-subarray-ii/
// 线段树 + 前缀和 + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3721.Longest%20Balanced%20Subarray%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 线段树 + 前缀和 + 哈希表
// 上一题的平方枚举在更长数组上不够。把奇数记 $+1$、偶数记 $-1$，平衡即某段贡献和为 $0$；同一值再次出现时须撤销旧贡献。贡献是区间加减，查询最早出现的前缀和，线段树同时维护区间最值与懒标记即可。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。每次修改和查询线段树操作的时间复杂度为 O(log n)，枚举右端点共 n 次。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3721.Longest%20Balanced%20Subarray%20II/README.md
namespace method1 {
/*
 * Segment tree node.
 * It maintains:
 *  - [l, r] : the covered index range
 *  - mn     : minimum prefix sum in this range
 *  - mx     : maximum prefix sum in this range
 *  - lazy   : lazy propagation value (range add)
 */
class Node {
public:
    int l = 0, r = 0;
    int mn = 0, mx = 0;
    int lazy = 0;
};

/*
 * Segment Tree that supports:
 *  1. Range add
 *  2. Query the smallest index whose prefix sum equals a given value
 */
class SegmentTree {
public:
    SegmentTree(int n) {
        tr.resize(n << 2);
        for (int i = 0; i < (int) tr.size(); ++i) {
            tr[i] = new Node();
        }
        // Build the tree on range [0, n]
        build(1, 0, n);
    }

    /*
     * Add value v to all prefix sums in range [l, r]
     */
    void modify(int u, int l, int r, int v) {
        if (tr[u]->l >= l && tr[u]->r <= r) {
            apply(u, v);
            return;
        }
        pushdown(u);
        int mid = (tr[u]->l + tr[u]->r) >> 1;
        if (l <= mid) modify(u << 1, l, r, v);
        if (r > mid) modify(u << 1 | 1, l, r, v);
        pushup(u);
    }

    /*
     * Binary search on the segment tree.
     * Find the smallest index pos such that prefix_sum[pos] == target.
     *
     * The key observation:
     * If target is within [mn, mx] of a segment, then such a position
     * must exist inside this segment.
     */
    int query(int u, int target) {
        if (tr[u]->l == tr[u]->r) {
            return tr[u]->l;
        }
        pushdown(u);
        int lc = u << 1, rc = u << 1 | 1;
        if (tr[lc]->mn <= target && target <= tr[lc]->mx) {
            return query(lc, target);
        }
        return query(rc, target);
    }

private:
    vector<Node*> tr;

    /*
     * Build an empty segment tree.
     * Initial prefix sums are all zero.
     */
    void build(int u, int l, int r) {
        tr[u]->l = l;
        tr[u]->r = r;
        tr[u]->mn = tr[u]->mx = 0;
        tr[u]->lazy = 0;
        if (l == r) return;
        int mid = (l + r) >> 1;
        build(u << 1, l, mid);
        build(u << 1 | 1, mid + 1, r);
    }

    /*
     * Apply a range add to node u.
     */
    void apply(int u, int v) {
        tr[u]->mn += v;
        tr[u]->mx += v;
        tr[u]->lazy += v;
    }

    /*
     * Push information from children to parent.
     */
    void pushup(int u) {
        tr[u]->mn = min(tr[u << 1]->mn, tr[u << 1 | 1]->mn);
        tr[u]->mx = max(tr[u << 1]->mx, tr[u << 1 | 1]->mx);
    }

    /*
     * Push lazy tag down to children.
     */
    void pushdown(int u) {
        if (tr[u]->lazy != 0) {
            apply(u << 1, tr[u]->lazy);
            apply(u << 1 | 1, tr[u]->lazy);
            tr[u]->lazy = 0;
        }
    }
};

class Solution {
public:
    int longestBalanced(vector<int>& nums) {
        int n = nums.size();
        SegmentTree st(n);

        /*
         * last[x] = the most recent position where value x appeared
         */
        unordered_map<int, int> last;

        int now = 0; // current prefix sum
        int ans = 0; // answer

        /*
         * Enumerate the right endpoint of the subarray
         */
        for (int i = 1; i <= n; ++i) {
            int x = nums[i - 1];

            /*
             * Contribution of x:
             *  +1 if x is odd
             *  -1 if x is even
             */
            int det = (x & 1) ? 1 : -1;

            /*
             * If x appeared before, remove its previous contribution
             */
            if (last.count(x)) {
                st.modify(1, last[x], n, -det);
                now -= det;
            }

            /*
             * Add current contribution of x
             */
            last[x] = i;
            st.modify(1, i, n, det);
            now += det;

            /*
             * Find the smallest position pos such that
             * prefix_sum[pos] == now
             */
            int pos = st.query(1, now);

            /*
             * Update the maximum balanced subarray length
             */
            // ans 是滚动维护的历史最大值。新候选 i - pos 不能改进时保留原值。
            ans = max(ans, i - pos);
        }

        return ans;
    }
};
}

// 解法 2 · 线段树, 二分查找, 前缀和
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-balanced-subarray-ii.cpp
namespace method2 {
// Time:  O(nlogn)
// Space: O(n)

// segment tree, binary search, prefix sum
class Solution {
public:
    int longestBalanced(vector<int>& nums) {
        const int n = size(nums) + 1;
        SegmentTree st(n);
        int result = 0;
        unordered_map<int, int> lookup;
        for (int i = 1, curr = 0; i <= size(nums); ++i) {
            const auto& d = nums[i - 1] & 1 ? +1 : -1;
            if (lookup.count(nums[i - 1])) {
                st.update(lookup[nums[i - 1]], n - 1, -d);
                curr -= d;
            }
            curr += d;
            lookup[nums[i - 1]] = i;
            st.update(lookup[nums[i - 1]], n - 1, +d);
            const auto& l = i - st.binary_search(curr);
            // 边界自测  令 l 恰好等于 result，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (l > result) {
                result = l;
            }
        }
        return result;
    }

private:
    class SegmentTree {
    public:
        explicit SegmentTree(int N)
         :  base_(N > 1 ? 1 << (__lg(N - 1) + 1) : 1),
            lazy_(base_),
            min(N > 1 ? 1 << (__lg(N - 1) + 2) : 2),
            max(N > 1 ? 1 << (__lg(N - 1) + 2) : 2) {

        }

        void update(int L, int R, const int val) {
            L += base_;
            R += base_;
            int L0 = L, R0 = R;
            for (; L <= R; L >>= 1, R >>= 1) {
                if ((L & 1) == 1) {
                    apply(L++, val);
                }
                if ((R & 1) == 0) {
                    apply(R--, val);
                }
            }
            pull(L0);
            pull(R0);
        }

        int binary_search(int x) {
            int i = 1;
            while (!(i >= base_)) {
                if (lazy_[i]) {
                    apply(i << 1, lazy_[i]);
                    apply((i << 1) | 1, lazy_[i]);
                    lazy_[i] = 0;
                }
                i <<= 1;
                if (!(min[i] <= x && x <= max[i])) {
                    i |= 1;
                }
            }
            return i - base_;
        }

        vector<int> min, max;

    private:
        void apply(int x, const int val) {
            min[x] += val;
            max[x] += val;
            if (x < base_) {
                lazy_[x] += val;
            }
        }

        void pull(int x) {
            while (x > 1) {
                x >>= 1;
                min[x] = min[x << 1] < min[(x << 1) | 1] ? min[x << 1] : min[(x << 1) | 1];
                max[x] = max[x << 1] > max[(x << 1) | 1] ? max[x << 1] : max[(x << 1) | 1];
                if (lazy_[x]) {
                    min[x] += lazy_[x];
                    max[x] += lazy_[x];
                }
            }
        }

        void push(int x) {
            for (int h = __lg(x) - 1; h > 0; --h) {
                int y = x >> h;
                if (lazy_[y]) {
                    apply(y << 1, lazy_[y]);
                    apply((y << 1) | 1, lazy_[y]);
                    lazy_[y] = 0;
                }
            }
        }

        int base_;
        vector<int> lazy_;
    };
};
}

using Solution = method1::Solution;
