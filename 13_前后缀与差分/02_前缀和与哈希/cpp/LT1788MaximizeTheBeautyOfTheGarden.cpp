// LeetCode 1788 · 最大化花园的美观度 / Maximize the Beauty of the Garden · Hard
// 配套笔记  ../LT_1788_前后缀与差分_最大化花园的美观度.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1,2]] → 8
// 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
// 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1960
// https://leetcode.cn/problems/maximize-the-beauty-of-the-garden/
// 哈希表 + 前缀和、哈希计数、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1788.Maximize%20the%20Beauty%20of%20the%20Garden/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1788.%20Maximize%20the%20Beauty%20of%20the%20Garden
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 前缀和
// 有效花园两端花色相同，中间可删负值花。枚举左右同色端点，中间正数应全部保留。 哈希表记下每种美观度首次出现的位置，前缀和只累加正数。再次遇到 $v$ 时，用「两端各计一次 $v$、中间取正前缀和」更新答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为花朵的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1788.Maximize%20the%20Beauty%20of%20the%20Garden/README.md
namespace method1 {
class Solution {
public:
    int maximumBeauty(vector<int>& flowers) {
        int n = flowers.size();
        vector<int> s(n + 1);
        unordered_map<int, int> d;
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int ans = INT_MIN;
        for (int i = 0; i < n; ++i) {
            int v = flowers[i];
            if (d.count(v)) {
                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, s[i] - s[d[v] + 1] + v * 2);
            } else {
                d[v] = i;
            }
            s[i + 1] = s[i] + max(v, 0);
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数、前缀和
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1788.%20Maximize%20the%20Beauty%20of%20the%20Garden
namespace method2 {
class Solution {
 public:
  int maximumBeauty(vector<int>& flowers) {
    // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
    int ans = INT_MIN;
    int prefix = 0;
    unordered_map<int, int> flowerToPrefix;

    for (const int flower : flowers) {
      if (const auto it = flowerToPrefix.find(flower);
          it != flowerToPrefix.cend())
        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
        ans = max(ans, prefix - it->second + flower * 2);
      prefix += max(0, flower);
      if (!flowerToPrefix.contains(flower))
        flowerToPrefix[flower] = prefix;
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
