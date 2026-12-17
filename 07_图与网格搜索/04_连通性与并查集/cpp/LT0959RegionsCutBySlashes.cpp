// LeetCode 959 · 由斜杠划分区域 / Regions Cut By Slashes · Medium
// 配套笔记  ../LT_0959_图与网格搜索_由斜杠划分区域.md
// 手算样例 1（参数列表 → 参考结果）  [[" /","/ "]] → 2
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1071
// https://leetcode.cn/problems/regions-cut-by-slashes/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0959.Regions%20Cut%20By%20Slashes/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 拆分格子内部区域并合并边界
// 斜线把格子切成若干区域， $n≤ 30$。把每个格子分成上下左右四块三角形，相邻块在无墙处合并：格子内部按 `'/'`、`'\\'` 或空格连边，格子之间沿共享边相连。并查集维护块数，初始 $4n^2$，每次成功合并减一。
// n×n 方格拆成常数个部件。并查集合并时间 O(n²α(n²))，辅助 O(n²)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0959.Regions%20Cut%20By%20Slashes/README.md
namespace method1 {
class Solution {
public:
    vector<int> p;
    int size;

    int regionsBySlashes(vector<string>& grid) {
        int n = grid.size();
        size = n * n * 4;
        p.resize(size);
        for (int i = 0; i < size; ++i) p[i] = i;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                int k = i * n + j;
                if (i < n - 1) merge(4 * k + 2, (k + n) * 4);
                if (j < n - 1) merge(4 * k + 1, (k + 1) * 4 + 3);
                char v = grid[i][j];
                if (v == '/') {
                    merge(4 * k, 4 * k + 3);
                    merge(4 * k + 1, 4 * k + 2);
                } else if (v == '\\') {
                    merge(4 * k, 4 * k + 1);
                    merge(4 * k + 2, 4 * k + 3);
                } else {
                    merge(4 * k, 4 * k + 1);
                    merge(4 * k + 1, 4 * k + 2);
                    merge(4 * k + 2, 4 * k + 3);
                }
            }
        }
        return size;
    }

    void merge(int a, int b) {
        int pa = find(a);
        int pb = find(b);
        if (pa == pb) return;
        p[pa] = pb;
        --size;
    }

    int find(int x) {
        // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
        if (p[x] != x) p[x] = find(p[x]);
        return p[x];
    }
};
}

// 解法 2 · 并查集
// 时间 O(n^2)，空间 O(n^2)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/regions-cut-by-slashes.cpp
namespace method2 {
// Time:  O(n^2)
// Space: O(n^2)

class Solution {
public:
    int regionsBySlashes(vector<string>& grid) {
        UnionFind union_find(grid.size() * grid.size() * 4);
        for (int i = 0; i < grid.size(); ++i) {
            for (int j = 0; j < grid[0].size(); ++j) {
                if (i) {
                    union_find.union_set(index(grid.size(), i - 1, j, S),
                                         index(grid.size(), i, j, N));
                }
                if (j) {
                    union_find.union_set(index(grid.size(), i, j - 1, E),
                                         index(grid.size(), i, j, W));
                }
                if (grid[i][j] != '/') {
                    union_find.union_set(index(grid.size(), i, j, N),
                                         index(grid.size(), i, j, E));
                    union_find.union_set(index(grid.size(), i, j, S),
                                         index(grid.size(), i, j, W));
                }
                if (grid[i][j] != '\\') {
                    union_find.union_set(index(grid.size(), i, j, W),
                                         index(grid.size(), i, j, N));
                    union_find.union_set(index(grid.size(), i, j, E),
                                         index(grid.size(), i, j, S));
                }
            }
        }
        return union_find.size();
    }
    
private:
    enum NODES {N, E, S, W};
    
    class UnionFind {
        public:
            UnionFind(const int n) : set_(n), count_(n) {
                iota(set_.begin(), set_.end(), 0);
            }

            int find_set(const int x) {
               if (set_[x] != x) {
                   set_[x] = find_set(set_[x]);  // Path compression.
               }
               return set_[x];
            }

            void union_set(const int x, const int y) {
                int x_root = find_set(x), y_root = find_set(y);
                if (x_root != y_root) {
                    set_[min(x_root, y_root)] = max(x_root, y_root);
                    --count_;
                }
            }

            int size() const {
                return count_;
            }

        private:
            vector<int> set_;
            int count_;
    };
    
    int index(int n, int i, int j, int k) {
        return (i * n + j) * 4 + k;
    }
};
}

using Solution = method1::Solution;
