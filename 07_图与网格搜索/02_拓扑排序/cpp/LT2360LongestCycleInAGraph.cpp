// LeetCode 2360 · 图中的最长环 / Longest Cycle in a Graph · Hard
// 配套笔记  ../LT_2360_图与网格搜索_图中的最长环.md
// 手算样例 1（参数列表 → 参考结果）  [[2,-1,3,1]] → -1
// 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
// 07_图与网格搜索 / 02_拓扑排序 · 全局 #1576
// https://leetcode.cn/problems/longest-cycle-in-a-graph/
// 遍历出发点
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2360.Longest%20Cycle%20in%20a%20Graph/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历出发点
// 每个点至多一条出边，图由链指向环组成。 $n ≤ 10^5$，从每个未访点沿唯一后继走即可。 沿途标记访问并记下路径。若停在未定义后继则无环；若停在本路径中的点，则从该点到路径末尾即一环，用其长度更新答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2360.Longest%20Cycle%20in%20a%20Graph/README.md
namespace method1 {
class Solution {
public:
    int longestCycle(vector<int>& edges) {
        int n = edges.size();
        vector<bool> vis(n);
        int ans = -1;
        for (int i = 0; i < n; ++i) {
            if (vis[i]) {
                continue;
            }
            int j = i;
            vector<int> cycle;
            for (; j != -1 && !vis[j]; j = edges[j]) {
                // 1. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                vis[j] = true;
                cycle.push_back(j);
            }
            if (j == -1) {
                continue;
            }
            for (int k = 0; k < cycle.size(); ++k) {
                if (cycle[k] == j) {
                    // 2. ans 是滚动维护的历史最大值。新候选 (int) cycle.size() - k 不能改进时保留原值。
                    ans = max(ans, (int) cycle.size() - k);
                    break;
                }
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
