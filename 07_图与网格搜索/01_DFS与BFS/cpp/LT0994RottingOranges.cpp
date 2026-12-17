// LeetCode 994 · 腐烂的橘子 / Rotting Oranges · Medium
// 配套笔记  ../LT_0994_图与网格搜索_腐烂的橘子.md
// 手算样例 1（参数列表 → 参考结果）  [[[2,1,1],[1,1,0],[0,1,1]]] → 4
// 自测  所有初始烂橘子在第 0 分钟同时传播。隔着空格无法感染的鲜橘子会令答案为 −1。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #20
// https://leetcode.cn/problems/rotting-oranges/
// 多源 BFS 按层传播、按分钟重新扫描网格、从每个新鲜橘子反向寻找最近腐烂源
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0994.Rotting%20Oranges/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotting-fruit.md
// 本版依据题面条件独立编写
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 多源 BFS 按层传播
// 腐烂每分钟向四邻扩散，求全部变烂的最短时间。多源同时扩散，属于无权最短路。先把所有烂橘入队并统计鲜橘，按层 BFS；鲜橘计数归零时的层数即为答案，队列空仍有鲜橘则返回 $-1$。
// 时间复杂度 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是网格的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0994.Rotting%20Oranges/README.md
namespace method1 {
class Solution {
public:
    int orangesRotting(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        queue<pair<int, int>> q;
        int cnt = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    ++cnt;
                } else if (grid[i][j] == 2) {
                    q.emplace(i, j);
                }
            }
        }
        const int dirs[5] = {-1, 0, 1, 0, -1};
        // 1. 锁定本分钟可传播的橘子数量，新感染的要到下一分钟才能向外传播。
        for (int ans = 1; q.size() && cnt; ++ans) {
            for (int k = q.size(); k; --k) {
                auto [i, j] = q.front();
                q.pop();
                for (int d = 0; d < 4; ++d) {
                    int x = i + dirs[d], y = j + dirs[d + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1) {
                        // 2. 入队时立即染色，避免两个邻居同时发现它而重复减少鲜橘子数。
                        grid[x][y] = 2;
                        q.emplace(x, y);
                        if (--cnt == 0) {
                            return ans;
                        }
                    }
                }
            }
        }
        return cnt > 0 ? -1 : 0;
    }
};
}

// 解法 2 · 按分钟重新扫描网格
// This is still BFS by levels, but instead of using a queue, we simulate "minutes" with grid marking. Think of each loop iteration as 1 minute: - Cells with value 2 are the oranges that are rotten _at the start of this minute_. - Any fresh neighbor they rot during this minute is temporarily marked as 3 (meaning "will become rotten next minute"). - After scanning the whole grid, we convert all 3 → 2 to prepare for the next min…
// 时间: O((m * n) ^ 2) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotting-fruit.md
namespace method2 {
class Solution {
public:
    int orangesRotting(vector<vector<int>>& grid) {
        int ROWS = grid.size(), COLS = grid[0].size();
        int fresh = 0, time = 0;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (grid[r][c] == 1) fresh++;
            }
        }

        // 从当前坐标加上方向偏移得到邻居。先检查边界，再读取对应格子。
        vector<vector<int>> directions = {{0, 1}, {0, -1},
                                          {1, 0}, {-1, 0}};

        while (fresh > 0) {
            bool flag = false;
            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLS; c++) {
                    if (grid[r][c] == 2) {
                        for (auto& d : directions) {
                            int row = r + d[0], col = c + d[1];
                            if (row >= 0 && col >= 0 &&
                                row < ROWS && col < COLS &&
                                grid[row][col] == 1) {
                                grid[row][col] = 3;
                                fresh--;
                                flag = true;
                            }
                        }
                    }
                }
            }

            if (!flag) return -1;

            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLS; c++) {
                    if (grid[r][c] == 3) grid[r][c] = 2;
                }
            }

            time++;
        }

        return time;
    }
};
}

// 解法 3 · 从每个新鲜橘子反向寻找最近腐烂源
// 原图中每个新鲜格子的变坏时刻等于它到任意初始腐烂格子的最短距离。分别做 BFS，取这些最近距离的最大值。有格子找不到源就返回 −1。
// 设 V 为格子数，F 为新鲜橘子数。时间 O(FV)，辅助 O(V)。
// 本版依据题面条件独立编写
namespace method3 {
class Solution {
public:
    int orangesRotting(vector<vector<int>>& g){
        int m=g.size(),n=g[0].size(),best=0;int d[]={0,1,0,-1,0};
        for(int y=0;y<m;y++)for(int x=0;x<n;x++)if(g[y][x]==1){
            queue<array<int,3>> q;q.push({y,x,0});vector<vector<bool>> seen(m,vector<bool>(n));seen[y][x]=true;int found=-1;
            while(!q.empty()){auto [r,c,t]=q.front();q.pop();if(g[r][c]==2){found=t;break;}
                for(int k=0;k<4;k++){int a=r+d[k],b=c+d[k+1];if(a>=0&&a<m&&b>=0&&b<n&&g[a][b]&&!seen[a][b]){seen[a][b]=true;q.push({a,b,t+1});}}
            }
            // best 是滚动维护的历史最大值。新候选 found 不能改进时保留原值。
            if(found<0)return -1;best=max(best,found);
        }
        return best;
    }
};
}

using Solution = method1::Solution;
