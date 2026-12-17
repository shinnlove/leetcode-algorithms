// LeetCode 1197 · 进击的骑士 / Minimum Knight Moves · Medium
// 配套笔记  ../LT_1197_图与网格搜索_进击的骑士.md
// 无穷棋盘最短路，利用对称性限制搜索。
// 手算样例 1（参数列表 → 参考结果）  [2,1] → 1
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #497
// https://leetcode.cn/problems/minimum-knight-moves/
// BFS、双向 BFS、DFS (深度优先搜索) with 记忆化
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1197.Minimum%20Knight%20Moves/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-knight-moves.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 骑士每步八向跳跃，最少步数即网格最短路。从 $(0,0)$ 做 BFS，首次到达 $(x,y)$ 的层数即答案。坐标范围有限，哈希记录访问避免重复入队。对称性虽可缩小象限，朴素 BFS 已能通过。 BFS 最短路模型。本题搜索空间不大，可以直接使用朴素 BFS，以下题解中还提供了双向 BFS 的题解代码，仅供参考。 双向 BFS 是 BFS 常见的一个优化方法，主要实现思路如下： 1. 创建两个队列 q1, q2 分别用于“起点 -> 终点”、“终点 -> 起点”两个方向的搜索； 2. 创建两个哈希表 m1, m2 分别记录访问过的节点以及对应的扩展次数（步数）； 3. 每次搜索时，优先选择元素数量较少的队列进行搜索扩展，如果在扩展过程中，搜索到另一个方向已经访问过的节点，说明找到了最短路径； 4. 只要其中一个队列为空，说明当前方向的搜索已经进行不下去了，说明起点到终点不连通，无需继续搜索。
// 按搜索区域内状态数 V 计，时间 O(V)，空间 O(V)，每格最多八条边。朴素版另分配 700×700 visited；固定坐标偏移只适用于本题给定范围。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1197.Minimum%20Knight%20Moves/README.md
namespace method1 {
class Solution {
public:
    int minKnightMoves(int x, int y) {
        x += 310;
        y += 310;
        int ans = 0;
        queue<pair<int, int>> q;
        q.push({310, 310});
        vector<vector<bool>> vis(700, vector<bool>(700));
        // 1. 记录已访问的位置 310, 310。若其他路径也能到达这里，需要判断标记的有效期。
        vis[310][310] = true;
        vector<vector<int>> dirs = {{-2, 1}, {-1, 2}, {1, 2}, {2, 1}, {2, -1}, {1, -2}, {-1, -2}, {-2, -1}};
        while (!q.empty()) {
            // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for (int k = q.size(); k > 0; --k) {
                auto p = q.front();
                q.pop();
                if (p.first == x && p.second == y) return ans;
                for (auto& dir : dirs) {
                    int c = p.first + dir[0], d = p.second + dir[1];
                    if (!vis[c][d]) {
                        // 3. 记录已访问的位置 c, d。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[c][d] = true;
                        q.push({c, d});
                    }
                }
            }
            ++ans;
        }
        return -1;
    }
};
}

// 解法 2 · 双向 BFS
// 方法一从单侧扩展，距原点较远时队列更宽。双向 BFS 从起点与终点同时扩展，优先推进更短的一侧，两侧访问集合相交即为最短路，扩展结点数通常更少。 从起点和终点同时广搜骑士跳，两侧相遇即最少步数。
// 按搜索区域内状态数 V 计，时间 O(V)，空间 O(V)，每格最多八条边。朴素版另分配 700×700 visited；固定坐标偏移只适用于本题给定范围。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1197.Minimum%20Knight%20Moves/README.md
namespace method2 {
typedef pair<int, int> PII;

class Solution {
public:
    int n = 700;

    int minKnightMoves(int x, int y) {
        if (x == 0 && y == 0) return 0;
        x += 310;
        y += 310;
        unordered_map<int, int> m1;
        unordered_map<int, int> m2;
        m1[310 * n + 310] = 0;
        m2[x * n + y] = 0;
        queue<PII> q1;
        queue<PII> q2;
        q1.push({310, 310});
        q2.push({x, y});
        while (!q1.empty() && !q2.empty()) {
            int t = q1.size() <= q2.size() ? extend(m1, m2, q1) : extend(m2, m1, q2);
            if (t != -1) return t;
        }
        return -1;
    }

    int extend(unordered_map<int, int>& m1, unordered_map<int, int>& m2, queue<PII>& q) {
        vector<vector<int>> dirs = {{-2, 1}, {-1, 2}, {1, 2}, {2, 1}, {2, -1}, {1, -2}, {-1, -2}, {-2, -1}};
        // 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
        for (int k = q.size(); k > 0; --k) {
            auto p = q.front();
            q.pop();
            int i = p.first, j = p.second;
            int step = m1[i * n + j];
            for (auto& dir : dirs) {
                int x = i + dir[0], y = j + dir[1];
                if (m1.count(x * n + y)) continue;
                if (m2.count(x * n + y)) return step + 1 + m2[x * n + y];
                m1[x * n + y] = step + 1;
                q.push({x, y});
            }
        }
        return -1;
    }
};
}

// 解法 3 · DFS (深度优先搜索) with 记忆化
// Due to the knight's movement symmetry, we only need to consider the first quadrant (positive `x` and `y`). The minimum moves to reach `(-x, y)`, `(x, -y)`, or `(-x, -y)` are the same as reaching `(x, y)`. We can define a recursive relation: the minimum moves to reach `(x, y)` equals `1` plus the minimum of reaching `(|x-1|, |y-2|)` or `(|x-2|, |y-1|)`. The absolute values keep us in the first quadrant, and memoization preve…
// 时间: O(／x · y／) 空间: O(／x · y／)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-knight-moves.md
namespace method3 {
class Solution {
private:
    unordered_map<string, int> memo;

    int dfs(int x, int y) {
        string key = to_string(x) + "," + to_string(y);
        if (memo.find(key) != memo.end()) {
            return memo[key];
        }

        if (x + y == 0) {
            return 0;
        } else if (x + y == 2) {
            return 2;
        } else {
            int ret = min(dfs(abs(x - 1), abs(y - 2)),
                         dfs(abs(x - 2), abs(y - 1))) + 1;
            memo[key] = ret;
            return ret;
        }
    }

public:
    int minKnightMoves(int x, int y) {
        return dfs(abs(x), abs(y));
    }
};
}

using Solution = method1::Solution;
