// LeetCode 1282 · 用户分组 / Group the People Given the Group Size They Belong To · Medium
// 配套笔记  ../LT_1282_数组与哈希_用户分组.md
// 手算样例 1（参数列表 → 参考结果）  [[3,3,3,3,3,1,3]] → [[5],[0,1,2],[3,4,6]]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1561
// https://leetcode.cn/problems/group-the-people-given-the-group-size-they-belong-to/
// 哈希表或数组
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1282.Group%20the%20People%20Given%20the%20Group%20Size%20They%20Belong%20To/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表或数组
// 同一组大小的人必须恰好填满若干组。 $n ≤ 500$，按 $groupSize$ 把人收集到哈希表，再把每张名单切成该大小的连续片段。题目保证有解，切分即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 groupSizes 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1282.Group%20the%20People%20Given%20the%20Group%20Size%20They%20Belong%20To/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> groupThePeople(vector<int>& groupSizes) {
        int n = groupSizes.size();
        vector<vector<int>> g(n + 1);
        for (int i = 0; i < n; ++i) {
            g[groupSizes[i]].push_back(i);
        }
        vector<vector<int>> ans;
        for (int i = 0; i < g.size(); ++i) {
            for (int j = 0; j < g[i].size(); j += i) {
                vector<int> t(g[i].begin() + j, g[i].begin() + j + i);
                ans.push_back(t);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1282.%20Group%20the%20People%20Given%20the%20Group%20Size%20They%20Belong%20To
namespace method2 {
class Solution {
 public:
  vector<vector<int>> groupThePeople(vector<int>& groupSizes) {
    vector<vector<int>> ans;
    unordered_map<int, vector<int>> groupSizeToIndices;

    for (int i = 0; i < groupSizes.size(); ++i)
      groupSizeToIndices[groupSizes[i]].push_back(i);

    for (const auto& [groupSize, indices] : groupSizeToIndices) {
      vector<int> groupIndices;
      for (const int index : indices) {
        groupIndices.push_back(index);
        if (groupIndices.size() == groupSize) {
          ans.push_back(groupIndices);
          groupIndices.clear();
        }
      }
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
