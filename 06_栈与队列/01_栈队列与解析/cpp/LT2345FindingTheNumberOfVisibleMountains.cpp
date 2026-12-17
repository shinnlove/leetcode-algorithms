// LeetCode 2345 · 寻找可见山的数量 / Finding the Number of Visible Mountains · Medium
// 配套笔记  ../LT_2345_栈与队列_寻找可见山的数量.md
// 手算样例 1（参数列表 → 参考结果）  [[[2,2],[6,3],[5,4]]] → 2
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #1742
// https://leetcode.cn/problems/finding-the-number-of-visible-mountains/
// 区间排序 + 遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2345.Finding%20the%20Number%20of%20Visible%20Mountains/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 区间排序 + 遍历
// 一座山可见当且仅当它不被另一座完全包含。峰 $(x,y)$ 覆盖区间 $(x-y,x+y)$。完全重合的峰互相遮挡，均不可见。 按左端升序、右端降序排列后扫一遍：右端无法超过当前最右则被包含。仅当该区间出现一次且扩张了最右边界时计入。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为山的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2345.Finding%20the%20Number%20of%20Visible%20Mountains/README.md
namespace method1 {
class Solution {
public:
    int visibleMountains(vector<vector<int>>& peaks) {
        vector<pair<int, int>> arr;
        for (auto& e : peaks) {
            int x = e[0], y = e[1];
            arr.emplace_back(x - y, -(x + y));
        }
        // 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(arr.begin(), arr.end());
        int n = arr.size();
        int ans = 0, cur = INT_MIN;
        for (int i = 0; i < n; ++i) {
            int l = arr[i].first, r = -arr[i].second;
            if (r <= cur) {
                continue;
            }
            cur = r;
            ans += i == n - 1 || (i < n - 1 && arr[i] != arr[i + 1]);
        }
        return ans;
    }
};
}

// 解法 2 · 排序, 单调栈
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/finding-the-number-of-visible-mountains.cpp
namespace method2 {
class Solution {
public:
    int visibleMountains(vector<vector<int>>& peaks) {
        const auto& is_covered = [](const auto& a, const auto& b) {
             const int x1 = a[0], y1 = a[1];
             const int x2 = b[0], y2 = b[1];
             return x2 - y2 <= x1 - y1  && x1 + y1 <= x2 + y2; 
        };

        sort(begin(peaks), end(peaks));
        vector<int> stk;
        for (int i = 0; i < size(peaks); ++i) {
            // 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while (!empty(stk) && is_covered(peaks[stk.back()], peaks[i])) {
                stk.pop_back();
            }
            if ((i - 1 == -1 || peaks[i - 1] != peaks[i]) && 
                (empty(stk) || !is_covered(peaks[i], peaks[stk.back()]))) {  // not duplicted and not covered
                stk.emplace_back(i);
            }
        }
        return size(stk);
    }
};
}

using Solution = method1::Solution;
