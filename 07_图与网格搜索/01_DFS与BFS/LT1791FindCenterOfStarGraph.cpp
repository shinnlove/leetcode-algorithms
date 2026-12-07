// LeetCode 1791 · 找出星型图的中心节点 / Find Center of Star Graph · Easy
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #824
// https://leetcode.cn/problems/find-center-of-star-graph/
// 直接比较前两条边的点
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1791.Find%20Center%20of%20Star%20Graph/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 直接比较前两条边的点
// 星图中心与其余所有点相连，因此任意两条边都经过中心。不必建图。 看第一条边的两个端点，哪个出现在第二条边里，那个就是中心。 中心点的特点是，它与其他所有点都相连，因此只要比较前两条边的点，如果有相同的点，那么这个点就是中心点。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1791.Find%20Center%20of%20Star%20Graph/README.md
namespace method1 {
class Solution {
public:
    int findCenter(vector<vector<int>>& edges) {
        int a = edges[0][0], b = edges[0][1];
        int c = edges[1][0], d = edges[1][1];
        return a == c || a == d ? a : b;
    }
};
}

using Solution = method1::Solution;
