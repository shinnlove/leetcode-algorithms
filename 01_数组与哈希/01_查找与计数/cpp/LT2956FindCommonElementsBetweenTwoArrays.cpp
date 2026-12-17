// LeetCode 2956 · 找到两个数组中的公共元素 / Find Common Elements Between Two Arrays · Easy
// 配套笔记  ../LT_2956_数组与哈希_找到两个数组中的公共元素.md
// 手算样例 1（参数列表 → 参考结果）  [[2,3,2],[1,2]] → [2,1]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1122
// https://leetcode.cn/problems/find-common-elements-between-two-arrays/
// 哈希表或数组
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2956.Find%20Common%20Elements%20Between%20Two%20Arrays/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表或数组
// 先从 s1[x] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
// 分别统计「 $nums1$ 中值也出现在 $nums2$」与反向的个数，是成员查询而非下标对应。 $n,m ≤ 100$，先把两侧建成集合，再各扫一遍计数。 值域 $≤ 100$，数组标记与哈希集合等价。返回二元组即可。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是数组 nums1 和 nums2 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2956.Find%20Common%20Elements%20Between%20Two%20Arrays/README.md
namespace method1 {
class Solution {
public:
    vector<int> findIntersectionValues(vector<int>& nums1, vector<int>& nums2) {
        int s1[101]{};
        int s2[101]{};
        for (int& x : nums1) {
            s1[x] = 1;
        }
        for (int& x : nums2) {
            s2[x] = 1;
        }
        vector<int> ans(2);
        for (int& x : nums1) {
            ans[0] += s2[x];
        }
        for (int& x : nums2) {
            ans[1] += s1[x];
        }
        return ans;
    }
};
}

// 解法 2 · 哈希集合
// 时间 O(n + m)，空间 O(n + m)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2956.%20Find%20Common%20Elements%20Between%20Two%20Arrays
namespace method2 {
class Solution {
 public:
  vector<int> findIntersectionValues(vector<int>& nums1, vector<int>& nums2) {
    const unordered_set<int> set1{nums1.begin(), nums1.end()};
    const unordered_set<int> set2{nums2.begin(), nums2.end()};
    const int ans1 = ranges::count_if(
        nums1, [&set2](int num) { return set2.contains(num); });
    const int ans2 = ranges::count_if(
        nums2, [&set1](int num) { return set1.contains(num); });
    return {ans1, ans2};
  }
};
}

using Solution = method1::Solution;
