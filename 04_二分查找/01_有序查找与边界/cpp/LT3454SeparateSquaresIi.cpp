// LeetCode 3454 · 分割正方形 II / Separate Squares II · Hard
// 配套笔记  ../LT_3454_二分查找_分割正方形_II.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,0,1],[2,2,1]]] → 1.0
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1467
// https://leetcode.cn/problems/separate-squares-ii/
// 扫描线
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3454.Separate%20Squares%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 扫描线
// 与 I 相同要平分面积，但正方形重叠，简单把每个正方形切入面积相加会重复计算。总面积上界升到 $10^{15}$。 重叠并面积要用扫描线：按 $y$ 排序水平边，用线段树维护当前被覆盖的 $x$ 轴长度。 相邻两条扫描线之间的矩形高度乘以树上的覆盖长度，得到并面积随 $y$ 的前缀。再在这些段上二分（或直接扫）找到面积过半的高度。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是正方形的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3454.Separate%20Squares%20II/README.md
namespace method1 {
struct Node {
    int l = 0, r = 0, cnt = 0;
    int length = 0;
};

class SegmentTree {
private:
    vector<Node> tr;
    vector<int> nums;

    void build(int u, int l, int r) {
        tr[u].l = l;
        tr[u].r = r;
        if (l != r) {
            // 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (l + r) >> 1;
            build(u << 1, l, mid);
            build(u << 1 | 1, mid + 1, r);
        }
    }

    void pushup(int u) {
        if (tr[u].cnt > 0) {
            tr[u].length = nums[tr[u].r + 1] - nums[tr[u].l];
        } else if (tr[u].l == tr[u].r) {
            tr[u].length = 0;
        } else {
            tr[u].length = tr[u << 1].length + tr[u << 1 | 1].length;
        }
    }

public:
    SegmentTree(const vector<int>& nums)
        : nums(nums) {
        int n = (int) nums.size() - 1;
        tr.assign(n << 2, Node());
        build(1, 0, n - 1);
    }

    void modify(int u, int l, int r, int k) {
        if (tr[u].l >= l && tr[u].r <= r) {
            tr[u].cnt += k;
        } else {
            int mid = (tr[u].l + tr[u].r) >> 1;
            if (l <= mid) modify(u << 1, l, r, k);
            if (r > mid) modify(u << 1 | 1, l, r, k);
        }
        pushup(u);
    }

    int query() const {
        return tr[1].length;
    }
};

class Solution {
public:
    double separateSquares(vector<vector<int>>& squares) {
        set<int> xs;
        vector<array<int, 4>> segs;

        for (auto& sq : squares) {
            int x1 = sq[0], y1 = sq[1], l = sq[2];
            int x2 = x1 + l, y2 = y1 + l;
            xs.insert(x1);
            xs.insert(x2);
            segs.push_back({y1, x1, x2, 1});
            segs.push_back({y2, x1, x2, -1});
        }

        sort(segs.begin(), segs.end(), [](const auto& a, const auto& b) {
            return a[0] < b[0];
        });

        vector<int> st;
        st.reserve(xs.size());
        for (int x : xs) st.push_back(x);

        SegmentTree tree(st);

        unordered_map<int, int> d;
        d.reserve(st.size() * 2);
        for (int i = 0; i < (int) st.size(); i++) d[st[i]] = i;

        double area = 0.0;
        int y0 = 0;
        for (auto& s : segs) {
            int y = s[0], x1 = s[1], x2 = s[2], k = s[3];
            area += (double) (y - y0) * tree.query();
            tree.modify(1, d[x1], d[x2] - 1, k);
            y0 = y;
        }

        double target = area / 2.0;
        area = 0.0;
        y0 = 0;
        for (auto& s : segs) {
            int y = s[0], x1 = s[1], x2 = s[2], k = s[3];
            double t = (double) (y - y0) * tree.query();
            if (area + t >= target) {
                return y0 + (target - area) / tree.query();
            }
            area += t;
            tree.modify(1, d[x1], d[x2] - 1, k);
            y0 = y;
        }

        return 0.0;
    }
};
}

// 解法 2 · 排序, line sweep, 线段树
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/separate-squares-ii.cpp
namespace method2 {
// Time:  O(nlogn)
// Space: O(n)

// sort, line sweep, segment tree
class Solution {
public:
    double separateSquares(vector<vector<int>>& squares) {
        vector<tuple<int, int, int, int>> events;
        unordered_set<int> x_set;
        for (const auto& s : squares) {
            events.emplace_back(s[1], +1, s[0], s[0] + s[2]);
            events.emplace_back(s[1] + s[2], -1, s[0], s[0] + s[2]);
            x_set.emplace(s[0]);
            x_set.emplace(s[0] + s[2]);
        }
        sort(begin(events), end(events), [](const auto& a, const auto& b) {
            return get<0>(a) < get<0>(b);
        });
        vector<int> sorted_x(cbegin(x_set), cend(x_set));
        sort(begin(sorted_x), end(sorted_x));
        unordered_map<int, int> x_to_idx;
        for (int i = 0; i < size(sorted_x); ++i) {  // coordinate compression
            x_to_idx[sorted_x[i]] = i;
        }
        auto st = SegmentTreeRecu(sorted_x);
        int prev = get<0>(events[0]);
        vector<tuple<int, int, double>> intervals;
        for (const auto& [y, v, x1, x2] : events) {
            if (y != prev) {
                intervals.emplace_back(prev, y, st.tree[1]);
                prev = y;
            }
            st.update(x_to_idx[x1], x_to_idx[x2], v, 0, size(sorted_x) - 1, 1);
        }
        double expect = 0;
        for (const auto& [y1, y2, curr] : intervals) {
            expect += (y2 - y1) * curr;
        }
        expect /= 2;
        double total = 0;
        for (const auto& [y1, y2, curr] : intervals) {
            if (total + (y2 - y1) * curr >= expect) {
                return y1 + (expect - total) / curr;
            }
            total += (y2 - y1) * curr;
        }
        return -1;
    }

private:
    class SegmentTreeRecu {
    public:
        SegmentTreeRecu(const vector<int>& sorted_x) : sorted_x(sorted_x) {
            const int n = size(sorted_x) - 1;
            const int l = n > 1 ? 1 << (__lg(n - 1) + 2) : 2;
            tree.assign(l, 0);
            cnt.assign(l, 0);
        }

        void update(int ql, int qr, int v, int l, int r, int i) {  // update [ql, qr) by v, interval [l, r) in sorted_x is covered by i
            if (ql >= r || qr <= l) {
                return;
            }
            if (ql <= l && r <= qr) {
                cnt[i] += v;
            } else {
                const auto m = l + (r - l) / 2;
                update(ql, qr, v, l, m, 2 * i);
                update(ql, qr, v, m, r, 2 * i + 1);
            }
            if (cnt[i] > 0) {
                tree[i] = sorted_x[r] - sorted_x[l];
            } else {
                if (r - l == 1) {
                    tree[i] = 0;
                } else {
                    tree[i] = tree[2 * i] + tree[2 * i + 1];
                }
            }
        }

    public:
        vector<int> sorted_x;
        vector<int> tree;
        vector<int> cnt;
    };
};
}

using Solution = method1::Solution;
