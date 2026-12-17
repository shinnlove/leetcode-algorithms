// LeetCode 3719 · 最长平衡子数组 I / Longest Balanced Subarray I · Medium
// 配套笔记  ../LT_3719_前后缀与差分_最长平衡子数组_I.md
// 手算样例 1（参数列表 → 参考结果）  [[2,5,4,3]] → 4
// 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
// 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1393
// https://leetcode.cn/problems/longest-balanced-subarray-i/
// 哈希表 + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3719.Longest%20Balanced%20Subarray%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 枚举
// 平衡只统计不同偶数与不同奇数的个数，重复值不应重复计数。约束允许 $O(n^2)$：固定左端点向右扫描，用集合记录已出现值，仅在首次出现时更新奇偶计数。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3719.Longest%20Balanced%20Subarray%20I/README.md
namespace method1 {
class Solution {
public:
    int longestBalanced(vector<int>& nums) {
        int n = nums.size();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            unordered_set<int> vis;
            int cnt[2]{};
            for (int j = i; j < n; ++j) {
                if (!vis.contains(nums[j])) {
                    vis.insert(nums[j]);
                    // 1. cnt 以 nums[j] & 1 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[nums[j] & 1];
                }
                if (cnt[0] == cnt[1]) {
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = max(ans, j - i + 1);
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 线段树, 二分查找, 前缀和
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-balanced-subarray-i.cpp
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
