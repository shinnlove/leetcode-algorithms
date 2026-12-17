// LeetCode 683 · K 个关闭的灯泡 / K Empty Slots · Hard
// 配套笔记  ../LT_0683_高级查询数据结构_K_个关闭的灯泡.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,2],1] → 2
// 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
// 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1911
// https://leetcode.cn/problems/k-empty-slots/
// 树状数组
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0683.K%20Empty%20Slots/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 树状数组
// 按开花顺序，问哪一天首次出现两朵已开的花中间恰有 $k$ 个空位。枚举已开对是平方级。 树状数组维护已开位置的前缀个数。当天开花 $x$ 后，若 $x\pm(k+1)$ 已开且其间前缀差为 $0$，即中间全空。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是灯泡的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0683.K%20Empty%20Slots/README.md
namespace method1 {
class BinaryIndexedTree {
public:
    int n;
    vector<int> c;

    BinaryIndexedTree(int _n)
        : n(_n)
        , c(_n + 1) {}

    void update(int x, int delta) {
        // 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
        for (; x <= n; x += x & -x) {
            c[x] += delta;
        }
    }

    int query(int x) {
        int s = 0;
        for (; x; x -= x & -x) {
            // 2. 本轮对 s 的贡献是 c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += c[x];
        }
        return s;
    }
};

class Solution {
public:
    int kEmptySlots(vector<int>& bulbs, int k) {
        int n = bulbs.size();
        BinaryIndexedTree* tree = new BinaryIndexedTree(n);
        bool vis[n + 1];
        memset(vis, false, sizeof(vis));
        for (int i = 1; i <= n; ++i) {
            int x = bulbs[i - 1];
            tree->update(x, 1);
            vis[x] = true;
            int y = x - k - 1;
            if (y > 0 && vis[y] && tree->query(x - 1) - tree->query(y) == 0) {
                return i;
            }
            y = x + k + 1;
            if (y <= n && vis[y] && tree->query(y - 1) - tree->query(x) == 0) {
                return i;
            }
        }
        return -1;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/683.%20K%20Empty%20Slots
namespace method2 {
class Solution {
 public:
  int kEmptySlots(vector<int>& bulbs, int k) {
    const int n = bulbs.size();
    // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
    int ans = INT_MAX;
    // day[i] := the day when bulbs[i] is turned on
    vector<int> day(n);

    for (int i = 0; i < n; ++i)
      day[bulbs[i] - 1] = i + 1;

    // Find a subarray of day[l..r], where its length is k + 2.
    // For each l < i < r, day[i] > max(day[l], day[r]).
    int l = 0;
    int r = l + k + 1;
    for (int i = 1; r < n; ++i)
      if (i == r) {
        // 2. ans 是滚动维护的历史最小值。新候选 max(day[l], day[r]) 不能改进时保留原值。
        ans = min(ans, max(day[l], day[r]));
        l = i;
        r = i + k + 1;
      } else if (day[i] < max(day[l], day[r])) {
        l = i;
        r = i + k + 1;
      }

    return ans == INT_MAX ? -1 : ans;
  }
};
}

using Solution = method1::Solution;
