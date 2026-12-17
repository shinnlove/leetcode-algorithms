// LeetCode 1101 · 彼此熟识的最早时间 / The Earliest Moment When Everyone Become Friends · Medium
// 配套笔记  ../LT_1101_图与网格搜索_彼此熟识的最早时间.md
// 手算样例 2（参数列表 → 参考结果）  [[[0,2,0],[1,0,1],[3,0,3],[4,1,2],[7,3,1]],4] → 3
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1555
// https://leetcode.cn/problems/the-earliest-moment-when-everyone-become-friends/
// 排序 + 并查集、题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1101.The%20Earliest%20Moment%20When%20Everyone%20Become%20Friends/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 并查集
// 问题等价于求最早时刻使 $n$ 人落在同一连通块。日志按时间乱序给出，因此须先按时间戳排序再依次处理。 每次结交若两人尚属不同集合，则用并查集合并并把连通块计数减一；查找与合并均可摊到近常数。计数减至 $1$ 时全体已互通，返回该条日志的时间；若扫完仍多于一块则返回 $-1$。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为日志的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1101.The%20Earliest%20Moment%20When%20Everyone%20Become%20Friends/README.md
namespace method1 {
class Solution {
public:
    int earliestAcq(vector<vector<int>>& logs, int n) {
        // 1. 直接重排 logs 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(logs.begin(), logs.end());
        vector<int> p(n);
        iota(p.begin(), p.end(), 0);
        function<int(int)> find = [&](int x) {
            // 2. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
            return p[x] == x ? x : p[x] = find(p[x]);
        };
        for (auto& log : logs) {
            int x = find(log[1]);
            int y = find(log[2]);
            if (x != y) {
                p[x] = y;
                --n;
            }
            if (n == 1) {
                return log[0];
            }
        }
        return -1;
    }
};
}

// 解法 2 · 并查集与排序
// 方法一将路径压缩写在主循环里，未按集合大小合并。方法二抽出带路径压缩与按大小合并的 `UnionFind`，`union` 仅在真正合并时返回真，主过程只维护连通块个数。判定「全体成为朋友」的时机与方法一相同，树高更受控。
// n 个顶点、m 条边，先排序后并查集合并。O(m log(m+1)+mα(n)) 时间，O(m+n) 辅助上界。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1101.The%20Earliest%20Moment%20When%20Everyone%20Become%20Friends/README.md
namespace method2 {
class UnionFind {
public:
    UnionFind(int n) {
        p = vector<int>(n);
        size = vector<int>(n, 1);
        iota(p.begin(), p.end(), 0);
    }

    bool unite(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return false;
        }
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }

    int find(int x) {
        if (p[x] != x) {
            // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
            p[x] = find(p[x]);
        }
        return p[x];
    }

private:
    vector<int> p, size;
};

class Solution {
public:
    int earliestAcq(vector<vector<int>>& logs, int n) {
        // 2. 直接重排 logs 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(logs.begin(), logs.end());
        UnionFind uf(n);
        for (auto& log : logs) {
            int t = log[0], x = log[1], y = log[2];
            if (uf.unite(x, y) && --n == 1) {
                return t;
            }
        }
        return -1;
    }
};
}

// 解法 3 · 并查集
// 提示的不能更明显了，标准的并查集。 1. 对logs按照时间排序。 2. 遍历logs，合并两个人所属的环，如果环减少到1那就是最短的时间。 C++代码如下：
// 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/1100-1199/1101.%20The%20Earliest%20Moment%20When%20Everyone%20Become%20Friends%20%E5%BD%BC%E6%AD%A4%E7%86%9F%E8%AF%86%E7%9A%84%E6%9C%80%E6%97%A9%E6%97%B6%E9%97%B4.md
namespace method3 {
class Solution {
public:
    int earliestAcq(vector<vector<int>>& logs, int N) {
        map_ = vector<int>(N);
        circle = N;
        for (int i = 0; i < N; ++i)
            map_[i] = i;
        sort(logs.begin(), logs.end(), [](vector<int>& a, vector<int>& b) {return a[0] < b[0];});
        for (auto& log : logs) {
            uni(log[1], log[2]);
            if (circle == 1)
                return log[0];
        }
        return -1;
    }
    int find(int a) {
        if (map_[a] == a)
            return a;
        return find(map_[a]);
    }
    void uni(int a, int b) {
        int pa = find(a);
        int pb = find(b);
        if (pa == pb)
            return;
        map_[pa] = pb;
        circle --;
    }
private:
    vector<int> map_;
    int circle = 0;
};
}

using Solution = method1::Solution;
