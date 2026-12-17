// LeetCode 497 · 非重叠矩形中的随机点 / Random Point in Non-overlapping Rectangles · Medium
// 配套笔记  ../LT_0497_二分查找_非重叠矩形中的随机点.md
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1642
// https://leetcode.cn/problems/random-point-in-non-overlapping-rectangles/
// 前缀和 + 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0497.Random%20Point%20in%20Non-overlapping%20Rectangles/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和 + 二分查找
// 在若干不重叠矩形的整数点上均匀采样。若先等概率选矩形再选点，小矩形被抽中的机会过大。 按格子数做前缀和，在 $[1,total]$ 上均匀取 $v$，二分定位矩形，再在该矩形内均匀取整点。 前缀和把「按面积加权」变成一次二分。矩形不重叠保证每个整点只属于一个矩形。
// R 个互不重叠矩形。面积前缀和建表 O(R)，每次在累计面积中二分 O(log(R+1))，表占 O(R)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0497.Random%20Point%20in%20Non-overlapping%20Rectangles/README.md
namespace method1 {
class Solution {
public:
    vector<int> s;
    vector<vector<int>> rects;

    Solution(vector<vector<int>>& rects) {
        int n = rects.size();
        s.resize(n + 1);
        for (int i = 0; i < n; ++i) s[i + 1] = s[i] + (rects[i][2] - rects[i][0] + 1) * (rects[i][3] - rects[i][1] + 1);
        this->rects = rects;
        srand(time(nullptr));
    }

    vector<int> pick() {
        int n = rects.size();
        int v = 1 + rand() % s[n];
        // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        int idx = lower_bound(s.begin(), s.end(), v) - s.begin();
        auto& rect = rects[idx - 1];
        int x = rect[0] + rand() % (rect[2] - rect[0] + 1);
        int y = rect[1] + rand() % (rect[3] - rect[1] + 1);
        return {x, y};
    }
};

/**
 * Your Solution object will be instantiated and called as such:
 * Solution* obj = new Solution(rects);
 * vector<int> param_1 = obj->pick();
 */
}

// 解法 2 · 二分查找
// 时间 ctor: O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/random-point-in-non-overlapping-rectangles.cpp
namespace method2 {
// Time:  ctor: O(n)
//        pick: O(logn)
// Space: O(n)

class Solution {
public:
    Solution(vector<vector<int>> rects) :
        rects_(move(rects)),
        gen_{(random_device())()} {

        for (const auto& rect : rects_) {
            const auto width = rect[2] - rect[0] + 1;
            const auto height = rect[3] - rect[1] + 1;
            if (prefix_sum_.empty()) {
                prefix_sum_.emplace_back(width * height);
            } else {
                prefix_sum_.emplace_back(prefix_sum_.back() + width * height);
            }
        }
        uni_ = uniform_int_distribution<int>{0, prefix_sum_.back() - 1};
    }

    vector<int> pick() {
        const auto target = uni_(gen_);
        const auto left = distance(prefix_sum_.cbegin(),
                                   // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
                                   upper_bound(prefix_sum_.cbegin(),
                                               prefix_sum_.cend(),
                                               target));
        const auto& rect = rects_[left];
        const auto width = rect[2] - rect[0] + 1;
        const auto height = rect[3] - rect[1] + 1;
        const auto base = prefix_sum_[left] - width * height;
        return {rect[0] + (target - base) % width, rect[1] + (target - base) / width};
    }

private:
    const vector<vector<int>> rects_;
    vector<int> prefix_sum_;
    default_random_engine gen_;
    uniform_int_distribution<int> uni_;
};
}

using Solution = method1::Solution;
