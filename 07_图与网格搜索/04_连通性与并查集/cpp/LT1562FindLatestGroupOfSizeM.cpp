// LeetCode 1562 · 查找大小为 M 的最新分组 / Find Latest Group of Size M · Medium
// 配套笔记  ../LT_1562_图与网格搜索_查找大小为_M_的最新分组.md
// 手算样例 1（参数列表 → 参考结果）  [[3,5,1,2,4],1] → 4
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1792
// https://leetcode.cn/problems/find-latest-group-of-size-m/
// 并查集、动态维护区间端点的长度
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1562.Find%20Latest%20Group%20of%20Size%20M/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 并查集
// 按 $arr$ 的顺序把 $0$ 变成 $1$，求最后一次出现长度为 $m$ 的连续 $1$ 段的时刻。 $n≤ 10^5$，每步重建全串不可行。 $m=n$ 时整段一次填满，答案为 $n$。 并查集维护当前 $1$ 连通块的大小。新点与左或右已填邻居合并前，若邻居块长度恰为 $m$，则该时刻仍有一段长度为 $m$（即将被合并破坏），记下步骤。合并后更新块大小。
// 时间复杂度 O(n log n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1562.Find%20Latest%20Group%20of%20Size%20M/README.md
namespace method1 {
class Solution {
public:
    vector<int> p;
    vector<int> size;

    int findLatestStep(vector<int>& arr, int m) {
        int n = arr.size();
        if (m == n) return n;
        p.resize(n);
        size.assign(n, 1);
        for (int i = 0; i < n; ++i) p[i] = i;
        int ans = -1;
        vector<int> vis(n);
        for (int i = 0; i < n; ++i) {
            int v = arr[i] - 1;
            if (v && vis[v - 1]) {
                if (size[find(v - 1)] == m) ans = i;
                unite(v, v - 1);
            }
            if (v < n - 1 && vis[v + 1]) {
                if (size[find(v + 1)] == m) ans = i;
                unite(v, v + 1);
            }
            // 1. 记录已访问的位置 v。若其他路径也能到达这里，需要判断标记的有效期。
            vis[v] = true;
        }
        return ans;
    }

    int find(int x) {
        // 2. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
        if (p[x] != x) p[x] = find(p[x]);
        return p[x];
    }

    void unite(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) return;
        p[pa] = pb;
        size[pb] += size[pa];
    }
};
}

// 解法 2 · 动态维护区间端点的长度
// 并查集查找带来额外对数因子，而合并只发生在区间端点。在每个 $1$ 段的左右端记下长度，新点根据左右邻居的端点长度拼出新段，并写回新端点。判断与更新都是 $O(1)$，总时间线性。
// 时间复杂度 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1562.Find%20Latest%20Group%20of%20Size%20M/README.md
namespace method2 {
class Solution {
public:
    int findLatestStep(vector<int>& arr, int m) {
        int n = arr.size();
        if (m == n) return n;
        vector<int> cnt(n + 2);
        int ans = -1;
        for (int i = 0; i < n; ++i) {
            int v = arr[i];
            int l = cnt[v - 1], r = cnt[v + 1];
            if (l == m || r == m) ans = i;
            cnt[v - l] = cnt[v + r] = l + r + 1;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
