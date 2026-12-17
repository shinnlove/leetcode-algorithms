// LeetCode 3024 · 三角形类型 / Type of Triangle · Easy
// 配套笔记  ../LT_3024_排序与分治_三角形类型.md
// 手算样例 1（参数列表 → 参考结果）  [[3,3,3]] → "equilateral"
// 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
// 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1308
// https://leetcode.cn/problems/type-of-triangle/
// 排序 + 分类讨论
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3024.Type%20of%20Triangle/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 分类讨论
// 三边已给出且范围很小。先判定能否构成三角形，再区分等边、等腰与不等边。 排序后三角形不等式化为 $a+b>c$；等边即最小等于最大；等腰即相邻两边相等。 为此先排序再按上述顺序分支。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3024.Type%20of%20Triangle/README.md
namespace method1 {
class Solution {
public:
    string triangleType(vector<int>& nums) {
        // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        if (nums[0] + nums[1] <= nums[2]) {
            return "none";
        }
        if (nums[0] == nums[2]) {
            return "equilateral";
        }
        if (nums[0] == nums[1] || nums[1] == nums[2]) {
            return "isosceles";
        }
        return "scalene";
    }
};
}

using Solution = method1::Solution;
