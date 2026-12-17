// LeetCode 2570 · 合并两个二维数组 - 求和法 / Merge Two 2D Arrays by Summing Values · Easy
// 配套笔记  ../LT_2570_双指针_合并两个二维数组_-_求和法.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,3],[4,5]],[[1,4],[3,2],[4,1]]] → [[1,6],[2,3],[3,2],[4,6]]
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1069
// https://leetcode.cn/problems/merge-two-2d-arrays-by-summing-values/
// 计数 + 枚举、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2570.Merge%20Two%202D%20Arrays%20by%20Summing%20Values/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2570.%20Merge%20Two%202D%20Arrays%20by%20Summing%20Values
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数 + 枚举
// 两个已按 $id$ 升序的二元组数组合并，相同 $id$ 的值相加。双指针归并可行，但 $id≤ 1000$，用计数器累加后再按键排序更直接。
// 时间复杂度 O(n + m)，空间复杂度 O(M)。其中 n 和 m 分别是两个数组的长度；而 M 是两个数组中数字的最大值，本题中 M = 1000。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2570.Merge%20Two%202D%20Arrays%20by%20Summing%20Values/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> mergeArrays(vector<vector<int>>& nums1, vector<vector<int>>& nums2) {
        int cnt[1001]{};
        for (auto& x : nums1) {
            cnt[x[0]] += x[1];
        }
        for (auto& x : nums2) {
            cnt[x[0]] += x[1];
        }
        vector<vector<int>> ans;
        for (int i = 0; i < 1001; ++i) {
            if (cnt[i]) {
                ans.push_back({i, cnt[i]});
            }
        }
        return ans;
    }
};
}

// 解法 2 · 位运算
// 时间 O(／nums1／ + ／nums2／)，空间 O(1000) = O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2570.%20Merge%20Two%202D%20Arrays%20by%20Summing%20Values
namespace method2 {
class Solution {
 public:
  vector<vector<int>> mergeArrays(vector<vector<int>>& nums1,
                                  vector<vector<int>>& nums2) {
    constexpr int kMax = 1000;
    vector<vector<int>> ans;
    vector<int> count(kMax + 1);

    addCount(nums1, count);
    addCount(nums2, count);

    for (int i = 1; i <= kMax; ++i)
      if (count[i] > 0)
        ans.push_back({i, count[i]});

    return ans;
  }

 private:
  void addCount(const vector<vector<int>>& nums, vector<int>& count) {
    for (const vector<int>& idAndVal : nums) {
      const int id = idAndVal[0];
      const int val = idAndVal[1];
      count[id] += val;
    }
  }
};
}

using Solution = method1::Solution;
