// LeetCode 1996 · 游戏中弱角色的数量 / The Number of Weak Characters in the Game · Medium
// 配套笔记  ../LT_1996_贪心_游戏中弱角色的数量.md
// 手算样例 1（参数列表 → 参考结果）  [[[5,5],[6,3],[3,6]]] → 0
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1644
// https://leetcode.cn/problems/the-number-of-weak-characters-in-the-game/
// 排序 + 遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1996.The%20Number%20of%20Weak%20Characters%20in%20the%20Game/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 遍历
// 弱角色存在另一人攻防都严格更大。二维偏序若对每人对扫描为平方。按攻击降序、同攻击按防御升序排序后，扫描时左侧攻击已更大（或相同但防御更小，无法构成严格双优）。 维护已见最大防御，当前防御更小则为弱角色。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为角色数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1996.The%20Number%20of%20Weak%20Characters%20in%20the%20Game/README.md
namespace method1 {
class Solution {
public:
    int numberOfWeakCharacters(vector<vector<int>>& properties) {
        sort(properties.begin(), properties.end(), [&](auto& a, auto& b) { return a[0] == b[0] ? a[1] < b[1] : a[0] > b[0]; });
        int ans = 0, mx = 0;
        for (auto& x : properties) {
            ans += x[1] < mx;
            // mx 是滚动维护的历史最大值。新候选 x[1] 不能改进时保留原值。
            mx = max(mx, x[1]);
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 时间 O(sort)，空间 O(sort)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1996.%20The%20Number%20of%20Weak%20Characters%20in%20the%20Game
namespace method2 {
class Solution {
 public:
  int numberOfWeakCharacters(vector<vector<int>>& properties) {
    int ans = 0;
    const int maxAttack = (*ranges::max_element(
        properties, ranges::less{},
        [](const vector<int>& property) { return property[0]; }))[0];
    // maxDefenses[i] := the maximum defense for the i-th attack
    vector<int> maxDefenses(maxAttack + 2);

    for (const vector<int>& property : properties) {
      const int attack = property[0];
      const int defense = property[1];
      maxDefenses[attack] = max(maxDefenses[attack], defense);
    }

    for (int i = maxAttack; i >= 1; --i)
      maxDefenses[i] = max(maxDefenses[i], maxDefenses[i + 1]);

    for (const vector<int>& property : properties) {
      const int attack = property[0];
      const int defense = property[1];
      if (maxDefenses[attack + 1] > defense)
        ++ans;
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
