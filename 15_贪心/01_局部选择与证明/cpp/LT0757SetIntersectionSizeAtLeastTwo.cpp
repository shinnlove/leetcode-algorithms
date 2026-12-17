// LeetCode 757 · 设置交集大小至少为2 / Set Intersection Size At Least Two · Hard
// 配套笔记  ../LT_0757_贪心_设置交集大小至少为2.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,3],[3,7],[8,9]]] → 5
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1241
// https://leetcode.cn/problems/set-intersection-size-at-least-two/
// 排序 + 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0757.Set%20Intersection%20Size%20At%20Least%20Two/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 贪心
// 选尽量少的点，使每个区间至少盖住两个。区间 $3000$ 个，枚举子集不可行。应让点尽量靠右，以便被后续区间复用。 按右端升序、同右端按左端降序排序后，先处理更「紧」的区间。维护已放置的最后两点 $s<e$。 区间已含两点则跳过；只含 $e$ 则在右端补 $b$；两点都不含则放 $b-1$ 与 $b$。这样每步补点最少且最靠右。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为区间的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0757.Set%20Intersection%20Size%20At%20Least%20Two/README.md
namespace method1 {
class Solution {
public:
    int intersectionSizeTwo(vector<vector<int>>& intervals) {
        sort(intervals.begin(), intervals.end(), [&](vector<int>& a, vector<int>& b) {
            return a[1] == b[1] ? a[0] > b[0] : a[1] < b[1];
        });
        int ans = 0;
        int s = -1, e = -1;
        for (auto& v : intervals) {
            int a = v[0], b = v[1];
            if (a <= s) continue;
            if (a > e) {
                // 1. 本轮对 ans 的贡献是 2。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 2;
                s = b - 1;
                e = b;
            } else {
                // 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1;
                s = e;
                e = b;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
