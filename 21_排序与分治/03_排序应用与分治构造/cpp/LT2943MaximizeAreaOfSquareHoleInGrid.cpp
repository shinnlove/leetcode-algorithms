// LeetCode 2943 · 最大化网格图中正方形空洞的面积 / Maximize Area of Square Hole in Grid · Medium
// 配套笔记  ../LT_2943_排序与分治_最大化网格图中正方形空洞的面积.md
// 手算样例 1（参数列表 → 参考结果）  [2,1,[2,3],[2]] → 4
// 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
// 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1058
// https://leetcode.cn/problems/maximize-area-of-square-hole-in-grid/
// 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2943.Maximize%20Area%20of%20Square%20Hole%20in%20Grid/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 正方形空洞的边长受「连续可拆横栏」与「连续可拆纵栏」共同限制，边长为两者最长连续段长度加一后的较小值。 $n,m$ 本身可达 $10^9$，不能按网格模拟；可拆栏数 $≤ 100$。 对 $hBars$、 $vBars$ 分别排序，扫描相邻差为 $1$ 的最长段，再加 $1$ 得到可形成的空隙格数。取二者最小后平方。 题目实际上要我们找出数组中最长的连续递增子序列的长度，然后再加上 $1$。 我们定义一个函数 $f(nums)$，表示数组 $nums$ 中最长的连续递增子序列的长度。 对于数组 $nums$，我们先对其进行排序，然后遍历数组，如果当前元素 $nums[i]$ 等于前一个元素 $nums[i - 1]$ 加 $1$，则说明当前元素可以加入到连续递增子序列中，否则，说明当前元素不能加入到连续递增子序列中，我们需要重新开始计算连续递增子序列的长度。最后，我们返回连续递增子序列的长度加 $1$。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 hBars 或 vBars 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2943.Maximize%20Area%20of%20Square%20Hole%20in%20Grid/README.md
namespace method1 {
class Solution {
public:
    int maximizeSquareHoleArea(int n, int m, vector<int>& hBars, vector<int>& vBars) {
        auto f = [](vector<int>& nums) {
            int ans = 1, cnt = 1;
            // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            sort(nums.begin(), nums.end());
            for (int i = 1; i < nums.size(); ++i) {
                if (nums[i] == nums[i - 1] + 1) {
                    // 2. ans 是滚动维护的历史最大值。新候选 ++cnt 不能改进时保留原值。
                    ans = max(ans, ++cnt);
                } else {
                    cnt = 1;
                }
            }
            return ans + 1;
        };
        int x = min(f(hBars), f(vBars));
        return x * x;
    }
};
}

// 解法 2 · array, 哈希表
// 时间 O(h + v), h = len(hBars), v = len(vBars)，空间 O(h + v)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximize-area-of-square-hole-in-grid.cpp
namespace method2 {
// Time:  O(h + v), h = len(hBars), v = len(vBars)
// Space: O(h + v)

// array, hash table
class Solution {
public:
    int maximizeSquareHoleArea(int n, int m, vector<int>& hBars, vector<int>& vBars) {
        const auto& max_gap = [&](const auto& arr) {
            int result = 1;
            unordered_set<int> lookup(cbegin(arr), cend(arr));
            while (!empty(lookup)) {
                const int x = *begin(lookup);
                int left = x;
                for (; lookup.count(left - 1); --left);
                int right = x;
                for (; lookup.count(right + 1); ++right);
                for (int i = left; i <= right; ++i) {
                    lookup.erase(i);
                }
                // result 是滚动维护的历史最大值。新候选 (right - left + 1) + 1 不能改进时保留原值。
                result = max(result, (right - left + 1) + 1);
            }
            return result;
        };

        const int l = min(max_gap(hBars), max_gap(vBars));
        return l * l;
    }
};
}

// 解法 3 · 优化前
// 阅读理解题，难度在读题上。 贪心地，删的线段越多，面积越大，那就先把所有能删的线段都删掉，计算最大的矩形，长宽分别是多少。 取长宽的最小值，即为正方形的边长（多删的线段撤销删除）。 以 $hBars$ 为例： - 不删，最长长度是 $1$。 - 删除一条线段，最长长度是 $2$。 - 删除两条编号相邻的线段，最长长度是 $3$。 - 删除三条编号连续的线段（例如 $2,3,4$），最长长度是 $4$。 - 依此类推。 所以本题要做的是，把数组排序后，求最长连续递增子数组的长度加一。 正方形的边长是长宽的最小值，其平方即为正方形的面积。
// 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/118/b/README.md
namespace method3 {
class Solution {
    // 返回 a 排序后的最长连续递增子数组的长度
    int f(vector<int>& a) {
        // 1. 直接重排 a 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        ranges::sort(a);
        int mx = 1, cnt = 1;
        for (int i = 1; i < a.size(); i++) {
            if (a[i] == a[i - 1] + 1) {
                cnt++;
                // 2. mx 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
                mx = max(mx, cnt);
            } else {
                cnt = 1; // 重新计数
            }
        }
        return mx;
    }

public:
    int maximizeSquareHoleArea(int, int, vector<int>& hBars, vector<int>& vBars) {
        int side = min(f(hBars), f(vBars)) + 1;
        return side * side;
    }
};
}

using Solution = method1::Solution;
