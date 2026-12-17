// LeetCode 1637 · 两点之间不包含任何点的最宽垂直区域 / Widest Vertical Area Between Two Points Containing No Points · Easy
// 配套笔记  ../LT_1637_排序与分治_两点之间不包含任何点的最宽垂直区域.md
// 手算样例 1（参数列表 → 参考结果）  [[[8,7],[9,9],[7,4],[9,7]]] → 1
// 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
// 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1575
// https://leetcode.cn/problems/widest-vertical-area-between-two-points-containing-no-points/
// 排序、桶排序、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1637.Widest%20Vertical%20Area%20Between%20Two%20Points%20Containing%20No%20Points/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/widest-vertical-area-between-two-points-containing-no-points.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 竖直区域的宽度只取决于相邻点的横坐标之差， $n$ 达 $10^5$，按 $x$ 排序后扫一遍相邻差即可。 纵坐标不影响宽度，排序后取 $max(x_{i+1}-x_i)$。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 points 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1637.Widest%20Vertical%20Area%20Between%20Two%20Points%20Containing%20No%20Points/README.md
namespace method1 {
class Solution {
public:
    int maxWidthOfVerticalArea(vector<vector<int>>& points) {
        // 1. 直接重排 points 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(points.begin(), points.end());
        int ans = 0;
        for (int i = 0; i < points.size() - 1; ++i) {
            // 2. ans 是滚动维护的历史最大值。新候选 points[i + 1][0] - points[i][0] 不能改进时保留原值。
            ans = max(ans, points[i + 1][0] - points[i][0]);
        }
        return ans;
    }
};
}

// 解法 2 · 桶排序
// 方法一排序是 $O(n log n)$。最大间隙至少为 $(max-min)/(n-1)$，用该值作桶宽时，答案只可能出现在相邻非空桶的「后桶最小减前桶最大」。 桶内维护最小、最大横坐标，线性扫桶即可，期望 $O(n)$。
// 方法一中排序的时间复杂度为 O(n log n)，其实我们可以利用桶排序的思想，将时间复杂度降低到 O(n)。 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 points 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1637.Widest%20Vertical%20Area%20Between%20Two%20Points%20Containing%20No%20Points/README.md
namespace method2 {
class Solution {
public:
    int maxWidthOfVerticalArea(vector<vector<int>>& points) {
        int n = points.size();
        vector<int> nums;
        for (auto& p : points) {
            nums.push_back(p[0]);
        }
        const int inf = 1 << 30;
        int mi = inf, mx = -inf;
        for (int v : nums) {
            // 1. mi 是滚动维护的历史最小值。新候选 v 不能改进时保留原值。
            mi = min(mi, v);
            mx = max(mx, v);
        }
        int bucketSize = max(1, (mx - mi) / (n - 1));
        int bucketCount = (mx - mi) / bucketSize + 1;
        vector<pair<int, int>> buckets(bucketCount, {inf, -inf});
        for (int v : nums) {
            int i = (v - mi) / bucketSize;
            buckets[i].first = min(buckets[i].first, v);
            buckets[i].second = max(buckets[i].second, v);
        }
        int ans = 0;
        // 2. 给 prev 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int prev = inf;
        for (auto [curmin, curmax] : buckets) {
            if (curmin > curmax) continue;
            // 3. ans 是滚动维护的历史最大值。新候选 curmin - prev 不能改进时保留原值。
            ans = max(ans, curmin - prev);
            prev = curmax;
        }
        return ans;
    }
};
}

// 解法 3 · 枚举所有候选
// The most straightforward approach is to check every pair of points and determine if the vertical area between them contains any other points. For each pair, we compute the horizontal distance and verify that no other point lies strictly between them in the x-coordinate. This gives us the correct answer but is inefficient for large inputs.
// 时间: O(n ^ 3) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/widest-vertical-area-between-two-points-containing-no-points.md
namespace method3 {
class Solution {
public:
    int maxWidthOfVerticalArea(vector<vector<int>>& points) {
        int n = points.size(), res = 0;

        for (int i = 1; i < n; i++) {
            int x1 = points[i][0];
            for (int j = 0; j < i; j++) {
                int x2 = points[j][0];
                bool hasPoints = false;

                for (int k = 0; k < n; k++) {
                    if (k == i || k == j) continue;

                    int x3 = points[k][0];
                    if (x3 > min(x1, x2) && x3 < max(x1, x2)) {
                        hasPoints = true;
                        break;
                    }
                }

                if (!hasPoints) {
                    // res 是滚动维护的历史最大值。新候选 abs(x1 - x2) 不能改进时保留原值。
                    res = max(res, abs(x1 - x2));
                }
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;
