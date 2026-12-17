// LeetCode 3636 · 查询超过阈值频率最高元素 / Threshold Majority Queries · Hard
// 配套笔记  ../LT_3636_高级查询数据结构_查询超过阈值频率最高元素.md
// 手算样例 1（参数列表 → 参考结果）  [[1,1,2,2,1,1],[[0,5,4],[0,3,3],[2,3,2]]] → [1,-1,2]
// 自测  分开处理完整块和两端的零散部分。若端点恰好落在同一个块里，避免重复累计。
// 22_高级查询数据结构 / 02_分块与区间众数 · 全局 #775
// https://leetcode.cn/problems/threshold-majority-queries/
// 静态区间众数：Java分块，Python/C++离线莫队、优化前
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/threshold-majority-queries.cpp
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/162/d/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 静态区间众数：Java分块，Python/C++离线莫队
// 查询的是频率最高、同频时数值最小的元素。阈值仅在求出区间众数后决定是否返回-1，不能把它误解为超过一半，也不能把同频规则写成取较大值。 把区间拆成中间完整块与两端碎片。预处理任意连续完整块的最小众数；查询候选只需检查该众数及两端出现的值。某值若完全不在碎片中，其全区间频率等于中间频率，不可能击败中间众数。每个值的出现位置排序保存，用两次二分取得它在整个查询区间的频率。 实现说明：独立Java实现；算法参考TsReaper公开题解的分块与二分方案，未复制其C++代码。 Python/C++ 将查询按块交错排序，移动左右端点更新频数，相同频数选最小数值。
// 时间 O(nlogn + qlogq + (n + q) * sqrt(n) + q * n)，空间 O(n + q)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/threshold-majority-queries.cpp
namespace method1 {
// Time:  O(nlogn + qlogq + (n + q) * sqrt(n) + q * n)
// Space: O(n + q)

// sort, coordinate compression, mo's algorithm
class Solution {
public:
    vector<int> subarrayMajority(vector<int>& nums, vector<vector<int>>& queries) {
        vector<int> sorted_nums(nums);
        sort(begin(sorted_nums), end(sorted_nums));
        sorted_nums.erase(unique(begin(sorted_nums), end(sorted_nums)), end(sorted_nums));
        unordered_map<int, int> num_to_idx;
        for (int i = 0; i < size(sorted_nums); ++i) {
            num_to_idx[sorted_nums[i]] = i;
        } 
        
        // reference: https://cp-algorithms.com/data_structures/sqrt_decomposition.html
        const auto& mo_s_algorithm = [&]() {
            vector<int> cnt(size(num_to_idx));
            vector<int> cnt2(size(nums) + 1);
            int max_freq = 0;
            const auto& add = [&](int i) {
                const auto& idx = num_to_idx[nums[i]];
                if (cnt[idx]) {
                    --cnt2[cnt[idx]];
                }
                ++cnt[idx];
                ++cnt2[cnt[idx]];
                // max_freq 是滚动维护的历史最大值。新候选 cnt[idx] 不能改进时保留原值。
                max_freq = max(max_freq, cnt[idx]);
            };

            const auto& remove = [&](int i) {
                const auto& idx = num_to_idx[nums[i]];
                --cnt2[cnt[idx]];
                if (!cnt2[max_freq]) {
                    --max_freq;
                }
                --cnt[idx];
                if (cnt[idx]) {
                    ++cnt2[cnt[idx]];
                }
            };

            const auto& get_ans = [&](int t) {
                if (max_freq < t) {
                    return -1;
                }
                int i = 0;
                for (; i < size(cnt); ++i) {
                    if (cnt[i] == max_freq) {
                        break;
                    }
                }
                return sorted_nums[i];
            };

            vector<int> result(size(queries), -1);
            const int block_size = sqrt(size(nums)) + 1;
            vector<int> idxs(size(queries));
            iota(begin(idxs), end(idxs), 0);
            sort(begin(idxs), end(idxs), [&](const auto& a, const auto& b) {
                const auto& i = queries[a][0] / block_size;
                const auto& j = queries[b][0] / block_size;
                return i != j ? i < j : (i & 1 ? queries[a][1] < queries[b][1] : queries[a][1] > queries[b][1]);
            });
            int left = 0, right = -1;
            for (const auto& i : idxs) {
                const auto& l = queries[i][0];
                const auto& r = queries[i][1];
                const auto& t = queries[i][2];
                while (left > l) {
                    left -= 1;
                    add(left);
                }
                while (right < r) {
                    ++right;
                    add(right);
                }
                while (left < l) {
                    remove(left);
                    ++left;
                }
                while (right > r) {
                    remove(right);
                    --right;
                }
                result[i] = get_ans(t);
            }
            return result;
        };

        return mo_s_algorithm();
    }
};
}

// 解法 2 · 优化前
// 暴力的想法是，对于每个询问，遍历下标在 $[l,r]$ 中的元素，统计元素的出现次数，维护元素出现次数的最大值，及其对应元素的最小值。 考虑这样两个下标区间：$[1,999]$ 和 $[2,1000]$。这两个区间有大量公共元素，难道都要完整地遍历一遍吗？ 借鉴 定长滑动窗口 或者 不定长滑动窗口 的思想，我们只需额外增删不在交集中的元素。 莫队算法，本质是通过巧妙地改变回答询问的顺序，让相邻询问的重叠部分尽量大，从而使访问的元素个数（区间左右端点的总移动次数）由 $O(nq)$ 降至 $O(n\sqrt q)$，其中 $q$ 是 $queries$ 的长度。 把数组分成若干块，每块大小为 $B$，分成 $k=\dfrac{n}{B}$ 块。最后一块的大小 $≤ B$。 莫队算法的核心思想是：把询问按照左端点所在块分组，左端点在同一个块的询问分到同一组。
// 时间复杂度：O(qlog q + n√ q)，其中 n 是 nums 的长度，q 是 queries 的长度。 空间复杂度：O(n+q)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/162/d/README.md
namespace method2 {
class Solution {
public:
    vector<int> subarrayMajority(vector<int>& nums, vector<vector<int>>& queries) {
        int n = nums.size(), m = queries.size();

        unordered_map<int, int> cnt;
        int max_cnt = 0, min_val = 0;

        // 添加元素 x
        auto add = [&](int x) {
            int c = ++cnt[x];
            if (c > max_cnt) {
                max_cnt = c;
                min_val = x;
            } else if (c == max_cnt) {
                // 1. min_val 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
                min_val = min(min_val, x);
            }
        };

        vector<int> ans(m, -1);
        int block_size = ceil(n / sqrt(m * 2));

        struct Query {
            int bid, l, r, threshold, qid; // [l,r) 左闭右开
        };

        vector<Query> qs;
        for (int i = 0; i < m; i++) {
            auto& q = queries[i];
            int l = q[0], r = q[1] + 1, threshold = q[2]; // 左闭右开

            // 大区间离线（保证 l 和 r 不在同一个块中）
            if (r - l > block_size) {
                qs.emplace_back(l / block_size, l, r, threshold, i);
                continue;
            }

            // 小区间暴力
            for (int j = l; j < r; j++) {
                add(nums[j]);
            }
            if (max_cnt >= threshold) {
                ans[i] = min_val;
            }

            // 重置数据
            cnt.clear();
            max_cnt = 0;
        }

        // 2. 直接重排 qs 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        ranges::sort(qs, {}, [](auto& q) { return pair(q.bid, q.r); });

        int r;
        for (int i = 0; i < qs.size(); i++) {
            auto& q = qs[i];
            int l0 = (q.bid + 1) * block_size;
            if (i == 0 || q.bid > qs[i - 1].bid) { // 遍历到一个新的块
                r = l0; // 右端点移动的起点
                // 重置数据
                cnt.clear();
                max_cnt = 0;
            }

            // 右端点从 r 移动到 q.r（q.r 不计入）
            for (; r < q.r; r++) {
                add(nums[r]);
            }

            int tmp_max_cnt = max_cnt, tmp_min_val = min_val;

            // 左端点从 l0 移动到 q.l（l0 不计入）
            for (int j = q.l; j < l0; j++) {
                add(nums[j]);
            }
            if (max_cnt >= q.threshold) {
                ans[q.qid] = min_val;
            }

            // 回滚
            max_cnt = tmp_max_cnt;
            min_val = tmp_min_val;
            for (int j = q.l; j < l0; j++) {
                cnt[nums[j]]--;
            }
        }
        return ans;
    }
};
}

// 解法 3 · 二分定位实现
// - 时间复杂度：$O(qlog q + n\sqrt q)$，其中 $n$ 是 $nums$ 的长度，$q$ 是 $queries$ 的长度。 - 空间复杂度：$O(n+q)$。 把 $nums$ 离散化，这样可以用数组代替哈希表，效率更高。
// 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/162/d/README.md
namespace method3 {
class Solution {
public:
    vector<int> subarrayMajority(vector<int>& nums, vector<vector<int>>& queries) {
        int n = nums.size(), m = queries.size();

        // 离散化
        auto a = nums;
        // 1. 先使 a 有序，后面的二分才能根据中点判断整侧元素。
        ranges::sort(a);
        a.erase(ranges::unique(a).begin(), a.end());
        vector<int> index_to_value(n);
        for (int i = 0; i < n; i++) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            index_to_value[i] = ranges::lower_bound(a, nums[i]) - a.begin();
        }

        vector<int> cnt(a.size() + 1);
        int max_cnt = 0, min_val = 0;

        auto add = [&](int i) {
            int v = index_to_value[i];
            int c = ++cnt[v];
            int x = nums[i];
            if (c > max_cnt) {
                max_cnt = c;
                min_val = x;
            } else if (c == max_cnt) {
                // 2. min_val 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
                min_val = min(min_val, x);
            }
        };

        vector<int> ans(m, -1);
        int block_size = ceil(n / sqrt(m * 2));

        struct Query {
            int bid, l, r, threshold, qid; // [l,r) 左闭右开
        };

        vector<Query> qs;
        for (int i = 0; i < m; i++) {
            auto& q = queries[i];
            int l = q[0], r = q[1] + 1, threshold = q[2]; // 左闭右开

            // 大区间离线（保证 l 和 r 不在同一个块中）
            if (r - l > block_size) {
                qs.emplace_back(l / block_size, l, r, threshold, i);
                continue;
            }

            // 小区间暴力
            for (int j = l; j < r; j++) {
                add(j);
            }
            if (max_cnt >= threshold) {
                ans[i] = min_val;
            }

            // 重置数据
            for (int j = l; j < r; j++) {
                cnt[index_to_value[j]]--;
            }
            max_cnt = 0;
        }

        // 3. 先使 qs 有序，后面的二分才能根据中点判断整侧元素。
        ranges::sort(qs, {}, [](auto& q) { return pair(q.bid, q.r); });

        int r;
        for (int i = 0; i < qs.size(); i++) {
            auto& q = qs[i];
            int l0 = (q.bid + 1) * block_size;
            if (i == 0 || q.bid > qs[i - 1].bid) { // 遍历到一个新的块
                r = l0; // 右端点移动的起点
                // 重置数据
                ranges::fill(cnt, 0);
                max_cnt = 0;
            }

            // 右端点从 r 移动到 q.r（q.r 不计入）
            for (; r < q.r; r++) {
                add(r);
            }

            int tmp_max_cnt = max_cnt, tmp_min_val = min_val;

            // 左端点从 l0 移动到 q.l（l0 不计入）
            for (int j = q.l; j < l0; j++) {
                add(j);
            }
            if (max_cnt >= q.threshold) {
                ans[q.qid] = min_val;
            }

            // 回滚
            max_cnt = tmp_max_cnt;
            min_val = tmp_min_val;
            for (int j = q.l; j < l0; j++) {
                cnt[index_to_value[j]]--;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
