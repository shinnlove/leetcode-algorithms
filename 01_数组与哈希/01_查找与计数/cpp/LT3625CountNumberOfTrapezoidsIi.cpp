// LeetCode 3625 · 统计梯形的数目 II / Count Number of Trapezoids II · Hard
// 配套笔记  ../LT_3625_数组与哈希_统计梯形的数目_II.md
// 手算样例 1（参数列表 → 参考结果）  [[[-3,2],[3,0],[2,3],[3,2],[2,-3]]] → 2
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1243
// https://leetcode.cn/problems/count-number-of-trapezoids-ii/
// 哈希表 + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3625.Count%20Number%20of%20Trapezoids%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 枚举
// 一般梯形由两对平行但长度不同的边确定， $n≤ 500$，枚举四点为 $O(n^4)$，而枚举点对为 $O(n^2)$ 可接受。 同一直线由斜率 $k$ 与截距 $b$ 标识。斜率相同、截距不同的线段两两可组成梯形；平行四边形的两组对边会被各计一次，须再减去。 平行四边形的对角线中点重合。用 $cnt1[k][b]$ 统计点对所在直线，用 $cnt2[p][k]$ 统计中点与斜率。对同一 $k$ 下不同 $b$ 的计数两两相乘累加，再对同一中点下不同斜率的计数两两相乘从答案中扣除。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是点的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3625.Count%20Number%20of%20Trapezoids%20II/README.md
namespace method1 {
class Solution {
public:
    int countTrapezoids(vector<vector<int>>& points) {
        int n = points.size();
        unordered_map<double, unordered_map<double, int>> cnt1;
        unordered_map<int, unordered_map<double, int>> cnt2;

        cnt1.reserve(n * n);
        cnt2.reserve(n * n);

        for (int i = 0; i < n; ++i) {
            int x1 = points[i][0], y1 = points[i][1];
            for (int j = 0; j < i; ++j) {
                int x2 = points[j][0], y2 = points[j][1];
                int dx = x2 - x1, dy = y2 - y1;
                double k = (dx == 0 ? 1e9 : 1.0 * dy / dx);
                double b = (dx == 0 ? x1 : 1.0 * (1LL * y1 * dx - 1LL * x1 * dy) / dx);

                // 1. cnt1 以 k][b 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt1[k][b] += 1;
                int p = (x1 + x2 + 2000) * 4001 + (y1 + y2 + 2000);
                // 2. cnt2 以 p][k 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt2[p][k] += 1;
            }
        }

        int ans = 0;
        for (auto& [_, e] : cnt1) {
            int s = 0;
            for (auto& [_, t] : e) {
                ans += s * t;
                // 3. 本轮对 s 的贡献是 t。手推时保留累加前后的两个值，检查是否多算了一次。
                s += t;
            }
        }
        for (auto& [_, e] : cnt2) {
            int s = 0;
            for (auto& [_, t] : e) {
                ans -= s * t;
                s += t;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
