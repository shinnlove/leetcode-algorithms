// LeetCode 1697 · 检查边长度限制的路径是否存在 / Checking Existence of Edge Length Limited Paths · Hard
// 配套笔记  ../LT_1697_高级查询数据结构_检查边长度限制的路径是否存在.md
// 手算样例 1（参数列表 → 参考结果）  [3,[[0,1,2],[1,2,4],[2,0,8],[1,0,16]],[[0,1,2],[0,2,5]]] → [false,true]
// 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
// 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1868
// https://leetcode.cn/problems/checking-existence-of-edge-length-limited-paths/
// 离线查询 + 并查集
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1697.Checking%20Existence%20of%20Edge%20Length%20Limited%20Paths/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 离线查询 + 并查集
// 多次询问两点之间是否存在所有边权都严格小于 $limit$ 的路径。在线对每问重建图过慢，询问之间互相独立，可离线。 边与询问都按权/限制升序，双指针把权小于当前 $limit$ 的边加入并查集，再查询两点是否同根。 用下标记下原询问顺序，填回答案数组。
// 时间复杂度 O(m log m + q log q)。其中 m 和 q 分别为边数和查询数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1697.Checking%20Existence%20of%20Edge%20Length%20Limited%20Paths/README.md
namespace method1 {
class Solution {
public:
    vector<bool> distanceLimitedPathsExist(int n, vector<vector<int>>& edgeList, vector<vector<int>>& queries) {
        vector<int> p(n);
        iota(p.begin(), p.end(), 0);
        sort(edgeList.begin(), edgeList.end(), [](auto& a, auto& b) { return a[2] < b[2]; });
        function<int(int)> find = [&](int x) -> int {
            // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
            if (p[x] != x) p[x] = find(p[x]);
            return p[x];
        };
        int m = queries.size();
        vector<bool> ans(m);
        vector<int> qid(m);
        iota(qid.begin(), qid.end(), 0);
        sort(qid.begin(), qid.end(), [&](int i, int j) { return queries[i][2] < queries[j][2]; });
        int j = 0;
        for (int i : qid) {
            int a = queries[i][0], b = queries[i][1], limit = queries[i][2];
            while (j < edgeList.size() && edgeList[j][2] < limit) {
                int u = edgeList[j][0], v = edgeList[j][1];
                p[find(u)] = find(v);
                ++j;
            }
            ans[i] = find(a) == find(b);
        }
        return ans;
    }
};
}

// 解法 2 · 并查集、排序、栈
// 时间 O(nlogn + mlogm + n * α(n)) = O(nlogn + mlogm)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/checking-existence-of-edge-length-limited-paths.cpp
namespace method2 {
// Time:  O(nlogn + mlogm + n * α(n)) = O(nlogn + mlogm)
// Space: O(n)

class Solution {
public:
    vector<bool> distanceLimitedPathsExist(int n, vector<vector<int>>& edgeList, vector<vector<int>>& queries) {
        for (int i = 0; i < size(queries); ++i) {
            queries[i].emplace_back(i);
        }
        sort(begin(edgeList), end(edgeList), [&](const auto& a, const auto& b) { return a[2] < b[2]; });
        sort(begin(queries), end(queries), [&](const auto& a, const auto& b) { return a[2] < b[2]; });
        
        UnionFind union_find(n);
        vector<bool> result(size(queries));
        int curr = 0;
        for (const auto &q : queries) {
            int u = q[0], v = q[1], w = q[2], i = q[3];
            for (; curr < size(edgeList) && edgeList[curr][2] < w; ++curr) {
                union_find.union_set(edgeList[curr][0], edgeList[curr][1]);
            }
            result[i] = union_find.find_set(u) == union_find.find_set(v);
        }
        return result;
    }

private:
    class UnionFind {
    public:
        UnionFind(const int n)
         : set_(n)
         , rank_(n)
         , count_(n) {
            iota(set_.begin(), set_.end(), 0);
        }

        int find_set(const int x) {
           if (set_[x] != x) {
               set_[x] = find_set(set_[x]);  // Path compression.
           }
           return set_[x];
        }

        bool union_set(const int x, const int y) {
            int x_root = find_set(x), y_root = find_set(y);
            if (x_root == y_root) {
                return false;
            }
            if (rank_[x_root] < rank_[y_root]) {  // Union by rank.
                set_[x_root] = y_root;
            } else if (rank_[x_root] > rank_[y_root]) {
                set_[y_root] = x_root;
            } else {
                set_[y_root] = x_root;
                ++rank_[x_root];
            }
            --count_;
            return true;
        }

        int size() const {
            return count_;
        }

    private:
        vector<int> set_;
        vector<int> rank_;
        int count_;
    };
};
}

using Solution = method1::Solution;
