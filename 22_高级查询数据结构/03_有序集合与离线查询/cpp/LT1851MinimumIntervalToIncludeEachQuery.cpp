// LeetCode 1851 · 包含每个查询的最小区间 / Minimum Interval to Include Each Query · Hard
// 配套笔记  ../LT_1851_高级查询数据结构_包含每个查询的最小区间.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,4],[2,4],[3,6],[4,4]],[2,3,4,5]] → [3,3,1,4]
// 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
// 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1238
// https://leetcode.cn/problems/minimum-interval-to-include-each-query/
// 排序 + 离线查询 + 优先队列（小根堆）、Min 线段树 (Lazy Propagation)、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1851.Minimum%20Interval%20to%20Include%20Each%20Query/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-interval-including-query.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 离线查询 + 优先队列（小根堆）
// 每个询问求覆盖该点的最短区间长度。区间与询问均达 $10^5$，对每个点扫描全部区间不可行。 询问离线按坐标排序，区间按左端排序。用小根堆保存「已加入且可能覆盖当前询问」的 $(\text{长度},\text{右端})$：左端已越过询问的区间入堆，右端已不够的弹出。堆顶即为当前点的最短覆盖。
// 时间复杂度 O(n log n + m log m)，空间复杂度 O(n + m)。其中 n 和 m 分别是数组 intervals 和 queries 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1851.Minimum%20Interval%20to%20Include%20Each%20Query/README.md
namespace method1 {
class Solution {
public:
    vector<int> minInterval(vector<vector<int>>& intervals, vector<int>& queries) {
        int n = intervals.size(), m = queries.size();
        // 1. 直接重排 intervals 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(intervals.begin(), intervals.end());
        using pii = pair<int, int>;
        vector<pii> qs;
        for (int i = 0; i < m; ++i) {
            qs.emplace_back(queries[i], i);
        }
        // 2. 直接重排 qs 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(qs.begin(), qs.end());
        vector<int> ans(m, -1);
        // 3. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pii, vector<pii>, greater<pii>> pq;
        int i = 0;
        for (auto& [x, j] : qs) {
            while (i < n && intervals[i][0] <= x) {
                int a = intervals[i][0], b = intervals[i][1];
                pq.emplace(b - a + 1, b);
                ++i;
            }
            while (!pq.empty() && pq.top().second < x) {
                pq.pop();
            }
            if (!pq.empty()) {
                ans[j] = pq.top().first;
            }
        }
        return ans;
    }
};
}

// 解法 2 · Min 线段树 (Lazy Propagation)
// For each query `q`, we need the length of the smallest interval `[l, r]` such that `l <= q <= r`. If no interval covers `q`, the answer is `-1`. This solution treats the number line as a set of discrete important points (all interval endpoints and all queries). Then it uses a segment tree that supports: - Range update: “For every point covered by this interval, the best (minimum) interval length might become smaller.” - Poi…
// 时间: O((n + m)log k) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-interval-including-query.md
namespace method2 {
class SegmentTree {
public:
    int n;
    vector<int> tree;
    vector<int> lazy;

    SegmentTree(int N) {
        this->n = N;
        tree.assign(4 * N, INT_MAX);
        lazy.assign(4 * N, INT_MAX);
    }

    void propagate(int treeidx, int lo, int hi) {
        if (lazy[treeidx] != INT_MAX) {
            tree[treeidx] = min(tree[treeidx], lazy[treeidx]);
            if (lo != hi) {
                lazy[2 * treeidx + 1] = min(lazy[2 * treeidx + 1], lazy[treeidx]);
                lazy[2 * treeidx + 2] = min(lazy[2 * treeidx + 2], lazy[treeidx]);
            }
            lazy[treeidx] = INT_MAX;
        }
    }

    void update(int treeidx, int lo, int hi, int left, int right, int val) {
        propagate(treeidx, lo, hi);

        if (lo > right || hi < left) return;

        if (lo >= left && hi <= right) {
            lazy[treeidx] = min(lazy[treeidx], val);
            propagate(treeidx, lo, hi);
            return;
        }

        int mid = (lo + hi) / 2;
        update(2 * treeidx + 1, lo, mid, left, right, val);
        update(2 * treeidx + 2, mid + 1, hi, left, right, val);

        tree[treeidx] = min(tree[2 * treeidx + 1], tree[2 * treeidx + 2]);
    }

    int query(int treeidx, int lo, int hi, int idx) {
        propagate(treeidx, lo, hi);
        if (lo == hi) return tree[treeidx];

        int mid = (lo + hi) / 2;
        if (idx <= mid) return query(2 * treeidx + 1, lo, mid, idx);
        else return query(2 * treeidx + 2, mid + 1, hi, idx);
    }

    void update(int left, int right, int val) {
        update(0, 0, n - 1, left, right, val);
    }

    int query(int idx) {
        return query(0, 0, n - 1, idx);
    }
};

class Solution {
public:
    vector<int> minInterval(vector<vector<int>>& intervals, vector<int>& queries) {
        vector<int> points;

        for (const auto& interval : intervals) {
            points.push_back(interval[0]);
            points.push_back(interval[1]);
        }
        for (int q : queries) {
            points.push_back(q);
        }

        // 直接重排 points 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(points.begin(), points.end());
        points.erase(unique(points.begin(), points.end()), points.end());

        // compress the coordinates
        unordered_map<int, int> compress;
        for (int i = 0; i < points.size(); ++i) {
            compress[points[i]] = i;
        }

        SegmentTree segTree(points.size());

        for (const auto& interval : intervals) {
            int start = compress[interval[0]];
            int end = compress[interval[1]];
            int len = interval[1] - interval[0] + 1;
            segTree.update(start, end, len);
        }

        vector<int> ans;
        for (int q : queries) {
            int idx = compress[q];
            int res = segTree.query(idx);
            ans.push_back(res == INT_MAX ? -1 : res);
        }

        return ans;
    }
};
}

// 解法 3 · 枚举所有候选
// For each query value `q`, we want to find the smallest interval length among all intervals `[l, r]` that contain `q` (meaning `l <= q <= r`). If no interval contains `q`, we return `-1`. The brute force idea is very direct: - handle queries one by one - for a query, scan through every interval - whenever an interval covers the query, compute its length `r - l + 1` - keep the minimum length seen
// 时间: O(m * n) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-interval-including-query.md
namespace method3 {
class Solution {
public:
    vector<int> minInterval(vector<vector<int>>& intervals, vector<int>& queries) {
        vector<int> res;
        for (int q : queries) {
            int cur = -1;
            for (auto& interval : intervals) {
                int l = interval[0], r = interval[1];
                if (l <= q && q <= r) {
                    if (cur == -1 || (r - l + 1) < cur) {
                        cur = r - l + 1;
                    }
                }
            }
            res.push_back(cur);
        }
        return res;
    }
};
}

using Solution = method1::Solution;
