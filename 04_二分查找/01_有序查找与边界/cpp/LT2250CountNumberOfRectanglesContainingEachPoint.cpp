// LeetCode 2250 · 统计包含每个点的矩形数目 / Count Number of Rectangles Containing Each Point · Medium
// 配套笔记  ../LT_2250_二分查找_统计包含每个点的矩形数目.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,3],[2,5]],[[2,1],[1,4]]] → [2,1]
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #930
// https://leetcode.cn/problems/count-number-of-rectangles-containing-each-point/
// 排序 + 二分、按纵坐标排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2250.Count%20Number%20of%20Rectangles%20Containing%20Each%20Point/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/290/c/c.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 二分
// 矩形从原点出发，问每个点被多少矩形包含。矩形与询问均达 $5× 10^4$，高只有 $100$，宽可达 $10^9$。对每个点扫描全部矩形不可行。高度很小，可按高度分组。 把矩形宽度按高度放入列表并排序。询问点 $(x,y)$ 能被高度 $h ≥ y$ 且宽度 $≥ x$ 的矩形盖住，于是对 $h$ 从 $y$ 到 $100$ 做一次下界查找。单点 $O(H log n)$。
// R 个矩形，P 个点，高度最多 H=100。分高度排序 O(R log R)，每次查询最多 H 次二分 O(H log(R+1))，辅助 O(R+P)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2250.Count%20Number%20of%20Rectangles%20Containing%20Each%20Point/README.md
namespace method1 {
class Solution {
public:
    vector<int> countRectangles(vector<vector<int>>& rectangles, vector<vector<int>>& points) {
        int n = 101;
        vector<vector<int>> d(n);
        for (auto& r : rectangles) d[r[1]].push_back(r[0]);
        // 先使 v 有序，后面的二分才能根据中点判断整侧元素。
        for (auto& v : d) sort(v.begin(), v.end());
        vector<int> ans;
        for (auto& p : points) {
            int x = p[0], y = p[1];
            int cnt = 0;
            for (int h = y; h < n; ++h) {
                auto& xs = d[h];
                // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                cnt += xs.size() - (lower_bound(xs.begin(), xs.end(), x) - xs.begin());
            }
            ans.push_back(cnt);
        }
        return ans;
    }
};
}

// 解法 2 · 按纵坐标排序
// 注：如果这题纵坐标的范围也是 $10^9$，我们还可以用名次树来做出此题（如 Python 的 `SortedList`）。 - 时间复杂度：$O(nlog n + mlog m+mlog n)$。这种做法就与 $H$ 无关了。 - 空间复杂度：$O(n+m)$。
// 时间复杂度：O(Hm + nlog n + mlog m)。 空间复杂度：O(H+m)。 时间复杂度：O((n+Hm)log n)。 空间复杂度：O(n+H)。不计返回值的空间。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/290/c/c.md
namespace method2 {
class Solution {
public:
    vector<int> countRectangles(vector<vector<int>> &rectangles, vector<vector<int>> &points) {
        sort(rectangles.begin(), rectangles.end(), [](auto &a, auto &b) { return a[0] > b[0]; });

        int n = points.size();
        vector<int> ids(n);
        iota(ids.begin(), ids.end(), 0);
        sort(ids.begin(), ids.end(), [&](int i, int j) { return points[i][0] > points[j][0]; });

        vector<int> ans(n), cnt(101);
        int i = 0;
        for (int id : ids) {
            while (i < rectangles.size() && rectangles[i][0] >= points[id][0])
                ++cnt[rectangles[i++][1]];
            ans[id] = accumulate(cnt.begin() + points[id][1], cnt.end(), 0);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
