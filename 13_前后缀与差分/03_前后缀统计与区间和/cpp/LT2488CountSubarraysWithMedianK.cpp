// LeetCode 2488 · 统计中位数为 K 的子数组 / Count Subarrays With Median K · Hard
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1147
// https://leetcode.cn/problems/count-subarrays-with-median-k/
// 遍历 + 计数、写法一：哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2488.Count%20Subarrays%20With%20Median%20K/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/321/d/2488.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历 + 计数
// 数组是 $1..n$ 的排列，中位数为 $k$ 的子数组必须包含 $k$，且其中大于 $k$ 与小于 $k$ 的个数之差为 $0$（奇数长）或 $1$（偶数长）。 $n ≤ 10^5$，从 $k$ 的位置向右统计差 $x$ 的出现次数，再向左用 $-x$ 与 $-x+1$ 配对。 单独一侧差在 $\{0,1\}$ 的段也计入。哈希表存右侧差的频次。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2488.Count%20Subarrays%20With%20Median%20K/README.md
namespace method1 {
class Solution {
public:
    int countSubarrays(vector<int>& nums, int k) {
        int n = nums.size();
        int i = find(nums.begin(), nums.end(), k) - nums.begin();
        int cnt[n << 1 | 1];
        memset(cnt, 0, sizeof(cnt));
        int ans = 1;
        int x = 0;
        for (int j = i + 1; j < n; ++j) {
            x += nums[j] > k ? 1 : -1;
            if (x >= 0 && x <= 1) {
                ++ans;
            }
            ++cnt[x + n];
        }
        x = 0;
        for (int j = i - 1; ~j; --j) {
            x += nums[j] > k ? 1 : -1;
            if (x >= 0 && x <= 1) {
                ++ans;
            }
            ans += cnt[-x + n] + cnt[-x + 1 + n];
        }
        return ans;
    }
};
}

// 解法 2 · 写法一：哈希表
// 为避免出现负数下标，$sum$ 初始化为 $n$。
// 时间复杂度：O(n)，其中 n 为 nums 的长度。 空间复杂度：O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/321/d/2488.md
namespace method2 {
class Solution {
public:
    int countSubarrays(vector<int>& nums, int k) {
        int n = nums.size();
        vector<int> cnt(n * 2);
        cnt[n] = 1;
        int ans = 0, sum = n;
        bool found_k = false;
        for (int x : nums) {
            if (x == k) {
                found_k = true;
            } else if (x < k) {
                sum--;
            } else {
                sum++;
            }
            if (!found_k) {
                cnt[sum]++; // 统计 k 左边的前缀和的出现次数
            } else {
                ans += cnt[sum] + cnt[sum - 1];
            }
        }
        return ans;
    }
};
}

// 解法 3 · 频数表, 前缀和
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-subarrays-with-median-k.cpp
namespace method3 {
// Time:  O(n)
// Space: O(n)

// freq table, prefix sum
class Solution {
public:
    int countSubarrays(vector<int>& nums, int k) {
        const int idx = distance(cbegin(nums), find(cbegin(nums), cend(nums), k));
        unordered_map<int, int> lookup;
        for (int i = idx, curr = 0; i >= 0; --i) {
            curr += nums[i] == k ? 0 : (nums[i] < k ? -1 : +1);
            ++lookup[curr];
        }
        int result = 0;
        for (int i = idx, curr = 0; i < size(nums); ++i) {
            curr += nums[i] == k ? 0 : (nums[i] < k ? -1 : +1);
            result += lookup[-curr] + lookup[-(curr - 1)];
        }
        return result;
    }
};
}

using Solution = method1::Solution;
