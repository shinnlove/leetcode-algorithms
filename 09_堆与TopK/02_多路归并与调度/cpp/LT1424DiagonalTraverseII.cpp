// LeetCode 1424 · 对角线遍历 II / Diagonal Traverse II · Medium
// 配套笔记  ../LT_1424_堆与TopK_对角线遍历_II.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]]] → [1,4,2,7,5,3,8,6,9]
// 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
// 09_堆与TopK / 02_多路归并与调度 · 全局 #764
// https://leetcode.cn/problems/diagonal-traverse-ii/
// 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1424.Diagonal%20Traverse%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 矩阵行长度不一，总元素达 $10^5$，按对角线模拟指针容易越界。同一对角线上 $i+j$ 相同，对角线按 $i+j$ 递增，同一条内按 $j$ 递增（即从上到下、从右到左的遍历顺序）。 把每个值做成三元组 $(i+j,j,v)$ 排序后取出第三维，即可得到题目要求的顺序。 我们观察到： - 每一条对角线上的 $i + j$ 的值都是相同的； - 下一条对角线的 $i + j$ 的值比前一条对角线的大； - 在同一条对角线中的 $i + j$ 是相同的，而 $j$ 值是从小到大递增。 因此，我们将所有数字以 $(i, j, nums[i][j])$ 的形式存进 $arr$，然后按照前两项排序。最后返回 $arr$ 所有元素下标为 $2$ 的值组成的数组即可。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 中元素的个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1424.Diagonal%20Traverse%20II/README.md
namespace method1 {
class Solution {
public:
    vector<int> findDiagonalOrder(vector<vector<int>>& nums) {
        vector<tuple<int, int, int>> arr;
        for (int i = 0; i < nums.size(); ++i) {
            for (int j = 0; j < nums[i].size(); ++j) {
                arr.push_back({i + j, j, nums[i][j]});
            }
        }
        // 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(arr.begin(), arr.end());
        vector<int> ans;
        for (auto& e : arr) {
            ans.push_back(get<2>(e));
        }
        return ans;
    }
};
}

// 解法 2 · 广度优先搜索
// 时间 O(m * n)，空间 O(m)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/diagonal-traverse-ii.cpp
namespace method2 {
// Time:  O(m * n)
// Space: O(m)

class Solution {
public:
    vector<int> findDiagonalOrder(vector<vector<int>>& nums) {
        const auto& n = accumulate(nums.cbegin(), nums.cend(), uint64_t(0ull),
                                   [](const auto& x, const auto& y) {
                                       return max(x, y.size());
                                   });
        vector<int> result;
        deque<pair<int, int>> dq;
        for (int r = 0; r < nums.size() + n - 1; ++r) {
            deque<pair<int, int>> new_dq;
            // 边界自测  令 r 恰好等于 nums.size()，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (r < nums.size()) {
                dq.emplace_front(r, 0);
            }
            for (const auto& [r, c] : dq) {
                result.emplace_back(nums[r][c]);
                if (c + 1 < nums[r].size()) {
                    new_dq.emplace_back(r, c + 1);
                }
            }
            dq = move(new_dq);
        }
        return result;
    }
};
}

// 解法 3 · 位运算
// 时间 O(m * n)，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/diagonal-traverse-ii.cpp
namespace method3 {
class Solution {
public:
    vector<int> findDiagonalOrder(vector<vector<int>>& nums) {
        vector<vector<int>> ans;
        for (int r = 0; r < nums.size(); ++r) {
            for (int c = 0; c < nums[r].size(); ++c) {
                if (ans.size() <= r + c) {
                    ans.emplace_back();
                }
                ans[r + c].emplace_back(nums[r][c]);
            }
        }
        vector<int> result;
        for (const auto& row: ans) {
            for (int i = row.size() - 1; i >= 0; --i) {
                result.emplace_back(row[i]);
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
