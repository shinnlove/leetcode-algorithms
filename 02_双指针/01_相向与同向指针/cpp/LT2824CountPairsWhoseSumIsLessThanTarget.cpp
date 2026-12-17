// LeetCode 2824 · 统计和小于目标的下标对数目 / Count Pairs Whose Sum is Less than Target · Easy
// 02_双指针 / 01_相向与同向指针 · 全局 #588
// https://leetcode.cn/problems/count-pairs-whose-sum-is-less-than-target/
// 排序 + 二分查找、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2824.Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2824.%20Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 二分查找
// $n$ 不大时两重循环亦可，但排序后对每个右端点 $j$ 二分查找满足 $nums[i]+nums[j]<target$ 的 $i$ 的个数，可将比较化为有序前缀上的下界查询。 我们先对数组 $nums$ 进行排序，然后枚举 $j$，在 $[0, j)$ 的范围内使用二分查找第一个大于等于 $target - nums[j]$ 的下标 $i$，那么 $[0, i)$ 的范围内的所有下标 $k$ 都满足条件，因此答案增加 $i$。 遍历结束后，我们返回答案。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2824.Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target/README.md
namespace method1 {
class Solution {
public:
    int countPairs(vector<int>& nums, int target) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(nums.begin(), nums.end());
        int ans = 0;
        for (int j = 0; j < nums.size(); ++j) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int i = lower_bound(nums.begin(), nums.begin() + j, target - nums[j]) - nums.begin();
            ans += i;
        }
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 完整实现位于本题的 C++ 文件。返回处 `return ans` 给出了这一版最终取值的位置。
// 时间 O(n^2)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2824.%20Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target
namespace method2 {
class Solution {
 public:
  int countPairs(vector<int>& nums, int target) {
    int ans = 0;

    for (int i = 0; i < nums.size(); ++i)
      for (int j = i + 1; j < nums.size(); ++j)
        if (nums[i] + nums[j] < target)
          ++ans;

    return ans;
  }
};
}

// 解法 3 · 排序, 双指针
// 更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(nlogn)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-pairs-whose-sum-is-less-than-target.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(1)

// sort, two pointers
class Solution {
public:
    int countPairs(vector<int>& nums, int target) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(begin(nums), end(nums));
        int result = 0;
        int left = 0, right = size(nums) - 1;
        while (left < right) {
            if (nums[left] + nums[right] < target) {
                result += right - left;
                ++left;
            } else {
                --right;
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
