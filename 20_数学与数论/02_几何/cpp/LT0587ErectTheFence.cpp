// LeetCode 587 · 安装栅栏 / Erect the Fence · Hard
// 配套笔记  ../LT_0587_数学与数论_安装栅栏.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,1],[2,2],[2,0],[2,4],[3,3],[4,2]]] → [[1,1],[2,0],[3,3],[2,4],[4,2]]
// 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
// 20_数学与数论 / 02_几何 · 全局 #1635
// https://leetcode.cn/problems/erect-the-fence/
// Andrew 算法、排序、哈希集合、栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0587.Erect%20the%20Fence/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/587.%20Erect%20the%20Fence
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · Andrew 算法
// 围栏是点集的凸包。 $n$ 不大时 Jarvis 可以，Andrew 扫描在排序后线性围一圈，更稳。边上的点也要留下，因此叉积用严格 $<0$ 才弹出，共线点保留。 按坐标排序后先走下凸壳，再用访问标记走上凸壳，避免重复。最后弹出起点。点数少于 $4$ 时全部返回。
// 时间复杂度 O(n log n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0587.Erect%20the%20Fence/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> outerTrees(vector<vector<int>>& trees) {
        int n = trees.size();
        if (n < 4) return trees;
        // 直接重排 trees 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(trees.begin(), trees.end());
        vector<int> vis(n);
        vector<int> stk(n + 10);
        int cnt = 1;
        for (int i = 1; i < n; ++i) {
            while (cnt > 1 && cross(trees[stk[cnt - 1]], trees[stk[cnt - 2]], trees[i]) < 0) vis[stk[--cnt]] = false;
            vis[i] = true;
            stk[cnt++] = i;
        }
        int m = cnt;
        for (int i = n - 1; i >= 0; --i) {
            if (vis[i]) continue;
            while (cnt > m && cross(trees[stk[cnt - 1]], trees[stk[cnt - 2]], trees[i]) < 0) --cnt;
            stk[cnt++] = i;
        }
        vector<vector<int>> ans;
        for (int i = 0; i < cnt - 1; ++i) ans.push_back(trees[stk[i]]);
        return ans;
    }

    int cross(vector<int>& a, vector<int>& b, vector<int>& c) {
        return (b[0] - a[0]) * (c[1] - b[1]) - (b[1] - a[1]) * (c[0] - b[0]);
    }
};
}

// 解法 2 · 排序、哈希集合、栈
// 时间 O(sort)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/587.%20Erect%20the%20Fence
namespace method2 {
// Monotone Chain
class Solution {
 public:
  vector<vector<int>> outerTrees(vector<vector<int>>& trees) {
    vector<vector<int>> hull;

    // 直接重排 trees 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    ranges::sort(trees, ranges::less{}, [](const vector<int>& tree) {
      const int x = tree[0];
      const int y = tree[1];
      return pair<int, int>{x, y};
    });

    // Build the lower hull: left-to-right scan.
    for (const vector<int>& tree : trees) {
      while (hull.size() > 1 &&
             cross(hull.back(), hull[hull.size() - 2], tree) > 0)
        hull.pop_back();
      hull.push_back(tree);
    }
    hull.pop_back();

    // Build the upper hull: right-to-left scan.
    for (int i = trees.size() - 1; i >= 0; --i) {
      while (hull.size() > 1 &&
             cross(hull.back(), hull[hull.size() - 2], trees[i]) > 0)
        hull.pop_back();
      hull.push_back(trees[i]);
    }

    // Remove the redundant elements from the stack.
    ranges::sort(hull, ranges::less{}, [](const vector<int>& tree) {
      const int x = tree[0];
      const int y = tree[1];
      return pair<int, int>{y, x};
    });
    hull.erase(unique(hull.begin(), hull.end(),
                      [](const vector<int>& a, const vector<int>& b) {
      return a[0] == b[0] && a[1] == b[1];
    }),
               hull.end());
    return hull;
  }

 private:
  int cross(const vector<int>& p, const vector<int>& q, const vector<int>& r) {
    return (q[1] - p[1]) * (r[0] - q[0]) - (q[0] - p[0]) * (r[1] - q[1]);
  }
};
}

// 解法 3 · Monotone Chain Algorithm
// 与首解相比，省去显式栈、递归调用。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/erect-the-fence.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

// Monotone Chain Algorithm
// Template: https://en.wikibooks.org/wiki/Algorithm_Implementation/Geometry/Convex_hull/Monotone_chain#C++
class Solution {
public:
    vector<vector<int>> outerTrees(vector<vector<int>>& P) {
        // 3D cross product of OA and OB vectors, (i.e z-component of their "2D" cross product, but remember that it is not defined in "2D").
        // Returns a positive value, if OAB makes a counter-clockwise turn,
        // negative for clockwise turn, and zero if the points are collinear.
        const auto& cross = [](const vector<int>& O, const vector<int>& A, const vector<int>& B) {
            return (A[0] - O[0]) * (B[1] - O[1]) - (A[1] - O[1]) * (B[0] - O[0]);
        };

        // Returns a list of points on the convex hull in counter-clockwise order.
        // Note: the last point in the returned list is the same as the first one.
        size_t n = P.size(), k = 0;
        if (n <= 3) {
            return P;
        }
        vector<vector<int>> H(2*n);

        // Sort points lexicographically
        // 直接重排 P 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(P.begin(), P.end());

        // Build lower hull
        for (size_t i = 0; i < n; ++i) {
            while (k >= 2 && cross(H[k-2], H[k-1], P[i]) < 0) k--; // modified
            H[k++] = P[i];
        }

        // Build upper hull
        for (size_t i = n-1, t = k+1; i > 0; --i) {
            while (k >= t && cross(H[k-2], H[k-1], P[i-1]) < 0) k--; // modified
            H[k++] = P[i-1];
        }

        H.resize(--k);        
        if (H[1] == H[k - 1]) {  // modified
            H.resize(k / 2 + 1);
        }
        return H;
    }
};
}

using Solution = method1::Solution;
