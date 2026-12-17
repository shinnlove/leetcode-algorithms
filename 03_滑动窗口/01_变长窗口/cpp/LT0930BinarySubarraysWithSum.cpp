// LeetCode 930 · 和相同的二元子数组 / Binary Subarrays With Sum · Medium
// 配套笔记  ../LT_0930_滑动窗口_和相同的二元子数组.md
// 二元数组可用窗口计数，也可前缀频次。
// 手算样例 1（参数列表 → 参考结果）  [[1,0,1,0,1],2] → 4
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #394
// https://leetcode.cn/problems/binary-subarrays-with-sum/
// 数组或哈希表 + 前缀和、双指针、前缀和 + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0930.Binary%20Subarrays%20With%20Sum/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-subarrays-with-sum.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数组或哈希表 + 前缀和
// 求元素为 $0/1$ 的数组中和为 $goal$ 的子数组个数。 $n$ 较大，不能枚举区间。前缀和 $s$ 出现时，左端满足 $s-goal$ 的前缀个数即为以当前为右端的答案。用计数表维护前缀出现次数，初始 $cnt[0]=1$。 我们可以用数组或哈希表 $cnt$ 记录每个前缀和出现的次数，其中 $cnt[i]$ 表示前缀和为 $i$ 的子数组个数。初始时 $cnt[0] = 1$。 接下来我们遍历数组 `nums`，用变量 $s$ 维护当前的前缀和，对于每个 $s$，我们可以计算出 $s - goal$ 出现的次数，即为以当前位置结尾的满足条件的子数组个数，累加到答案中。然后我们将 $s$ 的计数值加 $1$。 最终的答案即为满足条件的子数组个数。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0930.Binary%20Subarrays%20With%20Sum/README.md
namespace method1 {
class Solution {
public:
    int numSubarraysWithSum(vector<int>& nums, int goal) {
        int cnt[nums.size() + 1];
        memset(cnt, 0, sizeof cnt);
        cnt[0] = 1;
        int ans = 0, s = 0;
        for (int& v : nums) {
            // 1. 本轮对 s 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
            s += v;
            if (s - goal >= 0) {
                // 2. 本轮对 ans 的贡献是 cnt[s - goal]。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += cnt[s - goal];
            }
            // 3. cnt 以 s 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[s];
        }
        return ans;
    }
};
}

// 解法 2 · 双指针
// 方法一需要线性额外空间。数组非负，窗口和随右端单调，可用两条左指针分别维护和大于 $goal$ 与和至少为 $goal$ 的边界，两者之差即和恰为 $goal$ 的子数组个数，额外空间为常数。 同步维护和不超过 goal 与和严格小于 goal 的两个窗口。对每个右端点，两条左边界之差就是和恰好等于 goal 的子数组数。
// 时间 O(n)，辅助空间 O(1)。数组只有零和一，窗口和具有单调性。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0930.Binary%20Subarrays%20With%20Sum/README.md
namespace method2 {
class Solution {
public:
    int numSubarraysWithSum(vector<int>& nums, int goal) {
        int i1 = 0, i2 = 0, s1 = 0, s2 = 0, j = 0, ans = 0;
        int n = nums.size();
        while (j < n) {
            s1 += nums[j];
            s2 += nums[j];
            while (i1 <= j && s1 > goal) s1 -= nums[i1++];
            while (i2 <= j && s2 >= goal) s2 -= nums[i2++];
            // 本轮对 ans 的贡献是 i2 - i1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += i2 - i1;
            ++j;
        }
        return ans;
    }
};
}

// 解法 3 · 前缀和 + 哈希表
// For a subarray from index `i+1` to `j` to have sum equal to `goal`, we need `prefixSum[j] - prefixSum[i] = goal`, which means `prefixSum[i] = prefixSum[j] - goal`. As we iterate through the array computing prefix sums, we can use a hash map to count how many times each prefix sum has occurred. For each position, we check how many previous positions had a prefix sum that would give us our target subarray sum.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-subarrays-with-sum.md
namespace method3 {
class Solution {
public:
    int numSubarraysWithSum(vector<int>& nums, int goal) {
        int prefixSum = 0, res = 0;
        unordered_map<int, int> count;
        count[0] = 1;

        for (int& num : nums) {
            prefixSum += num;
            // 本轮对 res 的贡献是 count[prefixSum - goal]。手推时保留累加前后的两个值，检查是否多算了一次。
            res += count[prefixSum - goal];
            count[prefixSum]++;
        }

        return res;
    }
};
}

using Solution = method1::Solution;
