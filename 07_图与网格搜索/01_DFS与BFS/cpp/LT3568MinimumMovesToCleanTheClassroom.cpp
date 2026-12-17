// LeetCode 3568 · 清理教室的最少移动 / Minimum Moves to Clean the Classroom · Medium
// 配套笔记  ../LT_3568_图与网格搜索_清理教室的最少移动.md
// 手算样例 1（参数列表 → 参考结果）  [["S.","XL"],2] → 2
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #1152
// https://leetcode.cn/problems/minimum-moves-to-clean-the-classroom/
// BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3568.Minimum%20Moves%20to%20Clean%20the%20Classroom/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 格子少、垃圾个数更少，状态可取「位置 × 剩余能量 × 未收垃圾掩码」。能量耗尽不能走，踩到 $R$ 恢复满能量。 分层 BFS 按步数扩展；垃圾掩码为 $0$ 时返回步数。同一状态只入队一次，避免重复。
// 时间复杂度 O(mn energy 2^{count})，空间复杂度 O(mn energy 2^{count})。其中 m 和 n 分别是网格的行数和列数，而 count 是垃圾单元格的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3568.Minimum%20Moves%20to%20Clean%20the%20Classroom/README.md
namespace method1 {
class Solution {
public:
    int minMoves(vector<string>& classroom, int energy) {
        int m = classroom.size(), n = classroom[0].size();
        vector<vector<int>> d(m, vector<int>(n, 0));
        int x = 0, y = 0, cnt = 0;
        for (int i = 0; i < m; ++i) {
            string& row = classroom[i];
            for (int j = 0; j < n; ++j) {
                char c = row[j];
                if (c == 'S') {
                    x = i;
                    y = j;
                } else if (c == 'L') {
                    d[i][j] = cnt;
                    cnt++;
                }
            }
        }
        if (cnt == 0) {
            return 0;
        }
        vector<vector<vector<vector<bool>>>> vis(m, vector<vector<vector<bool>>>(n, vector<vector<bool>>(energy + 1, vector<bool>(1 << cnt, false))));
        queue<tuple<int, int, int, int>> q;
        q.emplace(x, y, energy, (1 << cnt) - 1);
        vis[x][y][energy][(1 << cnt) - 1] = true;
        // 1. 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        vector<int> dirs = {-1, 0, 1, 0, -1};
        int ans = 0;
        while (!q.empty()) {
            // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            int sz = q.size();
            while (sz--) {
                auto [i, j, cur_energy, mask] = q.front();
                q.pop();
                if (mask == 0) {
                    return ans;
                }
                if (cur_energy <= 0) {
                    continue;
                }
                for (int k = 0; k < 4; ++k) {
                    int nx = i + dirs[k], ny = j + dirs[k + 1];
                    if (nx >= 0 && nx < m && ny >= 0 && ny < n && classroom[nx][ny] != 'X') {
                        int nxt_energy = classroom[nx][ny] == 'R' ? energy : cur_energy - 1;
                        int nxt_mask = mask;
                        if (classroom[nx][ny] == 'L') {
                            nxt_mask &= ~(1 << d[nx][ny]);
                        }
                        if (!vis[nx][ny][nxt_energy][nxt_mask]) {
                            vis[nx][ny][nxt_energy][nxt_mask] = true;
                            q.emplace(nx, ny, nxt_energy, nxt_mask);
                        }
                    }
                }
            }
            ans++;
        }
        return -1;
    }
};
}

// 解法 2 · 广度优先搜索, 状态压缩
// 时间 O(m * n * 2^l)，空间 O(m * n * 2^l)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-moves-to-clean-the-classroom.cpp
namespace method2 {
// Time:  O(m * n * 2^l)
// Space: O(m * n * 2^l)

// bfs, bitmasks
class Solution {
public:
    int minMoves(vector<string>& classroom, int energy) {
        static const vector<pair<int, int>> DIRECTIONS = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

        const int m = size(classroom), n = size(classroom[0]);
        unordered_map<int, int> lookup;
        int r = -1, c = -1;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (classroom[i][j] == 'S') {
                    r = i;
                    c = j;
                } else if (classroom[i][j] == 'L') {
                    lookup[i * n + j] = size(lookup);
                }
            }
        }
        
        vector<vector<vector<int>>> lookup2(m, vector<vector<int>>(n, vector<int>(1 << size(lookup), -1)));
        lookup2[r][c][0] = energy;
        vector<tuple<int, int, int, int>> q = {{r, c, 0, energy}};
        for (int result = 0; !empty(q); ++result) {
            vector<tuple<int, int, int, int>> new_q;
            for (const auto& [i, j, mask, e] : q) {
                if (lookup2[i][j][mask] != e) {
                    continue;
                }
                if (mask == (1 << size(lookup)) - 1) {
                    return result;
                }
                for (const auto& [di, dj] : DIRECTIONS) {
                    const int ni = i + di, nj = j + dj;
                    int ne = e - 1;
                    if (!(0 <= ni && ni < m && 0 <= nj && nj < n && classroom[ni][nj] != 'X' && ne >= 0)) {
                        continue;
                    }
                    int new_mask = mask;
                    if (classroom[ni][nj] == 'R') {
                        ne = energy;
                    } else if (classroom[ni][nj] == 'L') {
                        new_mask |= 1 << lookup[ni * n + nj];
                    }
                    if (ne <= lookup2[ni][nj][new_mask]) {
                        continue;
                    }
                    lookup2[ni][nj][new_mask] = ne;
                    new_q.emplace_back(ni, nj, new_mask, ne);
                }
            }
            q = move(new_q);
        }
        return -1;
    }
};
}

using Solution = method1::Solution;
