// LeetCode 3691 · 最大子数组总值 II / Maximum Total Subarray Value II · Hard
// 配套笔记  ../LT_3691_堆与TopK_最大子数组总值_II.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,2],2] → 4
// 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
// 09_堆与TopK / 01_TopK与选择 · 全局 #1745
// https://leetcode.cn/problems/maximum-total-subarray-value-ii/
// ST 表 + 优先队列
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3691.Maximum%20Total%20Subarray%20Value%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · ST 表 + 优先队列
// 与 I 不同，这里选出的 $k$ 个子数组必须互不相同，不能反复取同一段。固定左端 $l$ 后，值随右端增大而单调不减。 于是有 $n$ 条单调序列，要求它们之中前 $k$ 大之和。每条序列的最大项是 $[l,n-1]$，放入最大堆；弹出后若还能缩短右端，则把次大项入堆。 任意区间最值用 ST 表 $O(1)$ 查询。一共弹出 $k$ 次，每次 $O(log n)$。
// 时间复杂度 O(n log n + k log n)，空间复杂度 O(n log n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3691.Maximum%20Total%20Subarray%20Value%20II/README.md
namespace method1 {
class SparseTableRMQ {
public:
    int n;
    int maxLog;
    vector<vector<int>> fMax;
    vector<vector<int>> fMin;
    vector<int> lg;

    SparseTableRMQ(const vector<int>& data) {
        n = data.size();
        maxLog = 32 - __builtin_clz(n) + 1;
        fMax.assign(n, vector<int>(maxLog, 0));
        fMin.assign(n, vector<int>(maxLog, 0));
        lg.assign(n + 1, 0);

        for (int i = 2; i <= n; i++) {
            lg[i] = lg[i >> 1] + 1;
        }

        for (int i = 0; i < n; i++) {
            fMax[i][0] = data[i];
            fMin[i][0] = data[i];
        }

        for (int j = 1; j < maxLog; j++) {
            for (int i = 0; i <= n - (1 << j); i++) {
                fMax[i][j] = max(fMax[i][j - 1], fMax[i + (1 << (j - 1))][j - 1]);
                fMin[i][j] = min(fMin[i][j - 1], fMin[i + (1 << (j - 1))][j - 1]);
            }
        }
    }

    int queryMax(int l, int r) {
        int k = lg[r - l + 1];
        return max(fMax[l][k], fMax[r - (1 << k) + 1][k]);
    }

    int queryMin(int l, int r) {
        int k = lg[r - l + 1];
        return min(fMin[l][k], fMin[r - (1 << k) + 1][k]);
    }
};

class Solution {
public:
    long long maxTotalValue(vector<int>& nums, int k) {
        int n = nums.size();
        SparseTableRMQ st(nums);
        auto cmp = [](const tuple<long long, int, int>& a, const tuple<long long, int, int>& b) {
            return get<0>(a) < get<0>(b);
        };
        priority_queue<tuple<long long, int, int>, vector<tuple<long long, int, int>>, decltype(cmp)> pq(cmp);

        for (int l = 0; l < n; l++) {
            long long val = st.queryMax(l, n - 1) - st.queryMin(l, n - 1);
            pq.push({val, l, n - 1});
        }

        long long ans = 0;
        for (int i = 0; i < k; i++) {
            auto curr = pq.top();
            pq.pop();
            long long val = get<0>(curr);
            int l = get<1>(curr);
            int r = get<2>(curr);
            // 本轮对 ans 的贡献是 val。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += val;
            if (r > l) {
                long long nextVal = st.queryMax(l, r - 1) - st.queryMin(l, r - 1);
                pq.push({nextVal, l, r - 1});
            }
        }
        return ans;
    }
};
}

// 解法 2 · 堆, 排序, 双指针
// 时间 O((n + k) * logn)，空间 O(n + k)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-total-subarray-value-ii.cpp
namespace method2 {
// Time:  O((n + k) * logn)
// Space: O(n + k)

// heap, sort, two pointers
class Solution {
private:
    struct TupleHash {
        template <typename... T>
        std::size_t operator()(const std::tuple<T...>& t) const {
            return apply([](const auto&... args) {
                std::size_t seed = 0;
                ((seed ^= std::hash<std::decay_t<decltype(args)>>{}(args) + 
                        0x9e3779b9 + (seed << 6) + (seed >> 2)), ...);
                return seed;
            }, t);
        }
    };

public:
    long long maxTotalValue(vector<int>& nums, int k) {
        vector<int> idxs(size(nums));
        iota(begin(idxs), end(idxs), 0);
        sort(begin(idxs), end(idxs), [&](const auto& a, const auto& b) {
            return nums[a] != nums[b] ? nums[a] < nums[b] : a < b;
        });
        const auto& nxt = [&](int left, int right, int i, int j) {
            for (; !(left <= idxs[i] && idxs[i] <= right); ++i);
            for (; !(left <= idxs[j] && idxs[j] <= right); --j);
            return tuple(i, j);
        };

        unordered_map<tuple<int, int>, tuple<int, int>, TupleHash> lookup;
        lookup[{0, size(idxs) - 1}] = {0, size(idxs) - 1};
        using P = pair<int, pair<int, int>>;
        // 默认优先队列先取最大值。若存放的是相反数，比较时要把符号换回。
        priority_queue<P> max_heap;
        max_heap.push({nums[idxs[size(idxs) - 1]] - nums[idxs[0]], {0, size(idxs) - 1}});
        int64_t result = 0;
        while (k) {
            const auto [v, l_r] = max_heap.top();  max_heap.pop();
            const auto& [l, r] = l_r;
            const auto& [i, j] = lookup[{l, r}];
            const auto& nl = min(idxs[i], idxs[j]);
            const auto& nr = max(idxs[i], idxs[j]);
            const int64_t c = min((nl - l + 1) * (r - nr + 1), k);
            k -= c;
            result += c * v;
            if (nl + 1 <= r && !lookup.count({nl + 1, r})) {
                const auto& [ni, nj] = nxt(nl + 1, r, i, j);
                lookup[{nl + 1, r}] = {ni, nj};
                max_heap.push({nums[idxs[nj]] - nums[idxs[ni]], {nl + 1, r}});
            }
            if (l <= nr - 1 && !lookup.count({l, nr - 1})) {
                const auto& [ni, nj] = nxt(l, nr - 1, i, j);
                lookup[{l, nr - 1}] = {ni, nj};
                max_heap.push({nums[idxs[nj]] - nums[idxs[ni]], {l, nr - 1}});
            }
        }
        return result;
    }
};
}

// 解法 3 · 堆, rmq, sparse table
// 与首解相比，省去递归调用。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
// 时间 O((n + k) * logn)，空间 O(nlogn)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-total-subarray-value-ii.cpp
namespace method3 {
class Solution {
public:
    long long maxTotalValue(vector<int>& nums, int k) {
        SparseTable rmq_min(nums, [](const auto& a, const auto& b) {
            return a < b ? a : b;
        });
        SparseTable rmq_max(nums, [](const auto& a, const auto& b) {
            return a > b ? a : b;
        });
        using P = pair<int, pair<int, int>>;
        vector<P> arr(size(nums));
        for (int i = 0; i < size(nums); ++i) {
            arr[i] = {rmq_max.query(i, size(nums) - 1) - rmq_min.query(i, size(nums) - 1), {i, size(nums) - 1}};
        }
        priority_queue<P> max_heap(cbegin(arr), cend(arr));
        int64_t result = 0;
        for (int _ = 0; _ < k; ++_) {
            const auto [v, i_j] = max_heap.top(); max_heap.pop();
            const auto& [i, j] = i_j;
            result += v;
            if (i <= j - 1) {
                max_heap.push({rmq_max.query(i, j - 1) - rmq_min.query(i, j - 1), {i, j - 1}});
            }
        }
        return result;
    }

private:
    // Reference: https://cp-algorithms.com/data_structures/sparse-table.html
    class SparseTable {
    public:
        SparseTable(const vector<int>& arr, function<int (int, int)> fn)
         :  fn(fn) {  // Time: O(nlogn) * O(fn) = O(nlogn), Space: O(nlogn)
            const int n = size(arr);
            const int k = __lg(n);
            st.assign(k + 1, vector<int64_t>(n));
            st[0].assign(cbegin(arr), cend(arr));
            for (int i = 1; i <= k; ++i) {
                for (int j = 0; j + (1 << i) <= n; ++j) {
                    st[i][j] = fn(st[i - 1][j], st[i - 1][j + (1 << (i - 1))]);
                }
            }
         }

        int64_t query(int L, int R) const {
            const int i = __lg(R - L + 1);
            return fn(st[i][L], st[i][R - (1 << i) + 1]);  // Time: O(fn) = O(1)
        }
    
    private:
        vector<vector<int64_t>> st;
        const function<int (int, int)>& fn;
    };
};
}

using Solution = method1::Solution;
