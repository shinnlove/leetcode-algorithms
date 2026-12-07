// LeetCode 2360 · 图中的最长环 / Longest Cycle in a Graph · Hard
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
                vis[j] = true;
                cycle.push_back(j);
            }
            if (j == -1) {
                continue;
            }
            for (int k = 0; k < cycle.size(); ++k) {
                if (cycle[k] == j) {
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
