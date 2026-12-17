// LeetCode 3510 · 移除最小数对使数组有序 II / Minimum Pair Removal to Sort Array II · Hard
// 配套笔记  ../LT_3510_链表_移除最小数对使数组有序_II.md
// 手算样例 1（参数列表 → 参考结果）  [[5,2,3,1]] → 2
// 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
// 08_链表 / 03_删除复制与其他重连 · 全局 #1537
// https://leetcode.cn/problems/minimum-pair-removal-to-sort-array-ii/
// 有序集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3510.Minimum%20Pair%20Removal%20to%20Sort%20Array%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 有序集合
// 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
// 上一题 $O(n^2)$ 模拟在 $n ≤ 10^5$ 下不可行。仍须反复合并相邻和最小的一对，但每次扫描全数组过慢。 用有序集合按 $(sum, i)$ 取最小对，另一有序集合维护存活下标以便 $O(log n)$ 定位左右邻居；再用 $inv$ 统计当前逆序相邻对数，只在受影响的两三处更新。当 $inv=0$ 时停止。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3510.Minimum%20Pair%20Removal%20to%20Sort%20Array%20II/README.md
namespace method1 {
class Solution {
public:
    int minimumPairRemoval(vector<int>& nums) {
        int n = nums.size();
        int inv = 0;

        set<pair<long long, int>> sl;
        set<int> idx;
        vector<long long> arr(nums.begin(), nums.end());

        for (int i = 0; i < n; ++i) idx.insert(i);

        for (int i = 0; i < n - 1; ++i) {
            if (nums[i] > nums[i + 1]) {
                ++inv;
            }
            sl.insert({(long long) nums[i] + nums[i + 1], i});
        }

        int ans = 0;
        while (inv > 0) {
            ++ans;

            auto it = sl.begin();
            long long s = it->first;
            int i = it->second;
            sl.erase(it);

            // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            auto j_it = idx.upper_bound(i);
            int j = *j_it;

            if (arr[i] > arr[j]) {
                --inv;
            }

            auto i_it = idx.find(i);
            if (i_it != idx.begin()) {
                auto h_it = prev(i_it);
                int h = *h_it;

                if (arr[h] > arr[i]) {
                    --inv;
                }
                sl.erase({arr[h] + arr[i], h});

                if (arr[h] > s) {
                    ++inv;
                }
                sl.insert({arr[h] + s, h});
            }

            auto k_it = next(j_it);
            if (k_it != idx.end()) {
                int k = *k_it;

                if (arr[j] > arr[k]) {
                    --inv;
                }
                sl.erase({arr[j] + arr[k], j});

                if (s > arr[k]) {
                    ++inv;
                }
                sl.insert({s + arr[k], i});
            }

            arr[i] = s;
            idx.erase(j);
        }

        return ans;
    }
};
}

// 解法 2 · 模拟, doubly 链表, bst
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-pair-removal-to-sort-array-ii.cpp
namespace method2 {
// Time:  O(nlogn)
// Space: O(n)

// simulation, doubly linked list, bst
class Solution {
public:
    int minimumPairRemoval(vector<int>& nums) {
        vector<int64_t> arr(cbegin(nums), cend(nums));
        vector<int> left(size(arr) + 1);
        iota(begin(left), end(left), -1);
        vector<int> right(size(arr));
        iota(begin(right), end(right), 1);
        int cnt = 0;
        set<pair<int64_t, int>> bst;
        const auto& add = [&](int i) {
            if (0 <= i && i < right[i] && right[i] < size(arr)) {
                bst.emplace(arr[i] + arr[right[i]], i);
                if (arr[i] > arr[right[i]]) {
                    ++cnt;
                }
            }
        };

        const auto& remove = [&](int i) {
            if (0 <= i && i < right[i] && right[i] < size(arr)) {
                bst.erase({arr[i] + arr[right[i]], i});
                if (arr[i] > arr[right[i]]) {
                    --cnt;
                }
            }
        };

        for (int i = 0; i + 1 < size(arr); ++i) {
            bst.emplace(arr[i] + arr[i + 1], i);
            if (arr[i] > arr[i + 1]) {
                ++cnt;
            }
        }
        int result = 0;
        for (; cnt; ++result) {
            const auto [_, i] = *cbegin(bst);
            remove(left[i]);
            remove(i);
            remove(right[i]);
            arr[i] += arr[right[i]];
            left[right[right[i]]] = i;
            right[i] = right[right[i]];
            add(left[i]);
            add(i);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
