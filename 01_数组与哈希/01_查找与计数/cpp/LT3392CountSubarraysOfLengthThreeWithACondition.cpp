// LeetCode 3392 · 统计符合条件长度为 3 的子数组数目 / Count Subarrays of Length Three With a Condition · Easy
// 配套笔记  ../LT_3392_数组与哈希_统计符合条件长度为_3_的子数组数目.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,1,4,1]] → 1
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1100
// https://leetcode.cn/problems/count-subarrays-of-length-three-with-a-condition/
// 一次遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3392.Count%20Subarrays%20of%20Length%20Three%20With%20a%20Condition/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 长度为 $3$ 的子数组满足两翼之和的两倍等于中间。 $n ≤ 100$，枚举中间下标即可。 对每个 $i \in [1,n-2]$ 判断 $(nums[i-1]+nums[i+1])× 2 = nums[i]$，计数为真的个数。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3392.Count%20Subarrays%20of%20Length%20Three%20With%20a%20Condition/README.md
namespace method1 {
class Solution {
public:
    int countSubarrays(vector<int>& nums) {
        int ans = 0;
        for (int i = 1; i + 1 < nums.size(); ++i) {
            if ((nums[i - 1] + nums[i + 1]) * 2 == nums[i]) {
                ++ans;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
