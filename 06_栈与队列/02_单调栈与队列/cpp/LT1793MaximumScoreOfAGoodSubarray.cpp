// LeetCode 1793 · 好子数组的最大分数 / Maximum Score of a Good Subarray · Hard
// 配套笔记  ../LT_1793_栈与队列_好子数组的最大分数.md
// 手算样例 1（参数列表 → 参考结果）  [[1,4,3,7,4,5],3] → 15
// 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
// 06_栈与队列 / 02_单调栈与队列 · 全局 #1890
// https://leetcode.cn/problems/maximum-score-of-a-good-subarray/
// 单调栈、二分查找、二分查找 (Overwriting the Input)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1793.Maximum%20Score%20of%20a%20Good%20Subarray/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-score-of-a-good-subarray.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 单调栈
// 好子数组必须覆盖下标 $k$，分数为长度乘区间最小值。 $n≤ 10^5$，不能枚举所有覆盖 $k$ 的区间。 改以每个位置作为最小值：单调栈求出左右第一个更小元，得到它能控制的最大区间；若该区间仍覆盖 $k$，则用 $v×width$ 更新答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1793.Maximum%20Score%20of%20a%20Good%20Subarray/README.md
namespace method1 {
class Solution {
public:
    int maximumScore(vector<int>& nums, int k) {
        int n = nums.size();
        vector<int> left(n, -1);
        vector<int> right(n, n);
        // 1. 栈内保留尚有可能参与后续比较的项。观察压入的是下标还是数值，二者能恢复的信息不同。
        stack<int> stk;
        for (int i = 0; i < n; ++i) {
            int v = nums[i];
            // 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while (!stk.empty() && nums[stk.top()] >= v) {
                stk.pop();
            }
            if (!stk.empty()) {
                left[i] = stk.top();
            }
            stk.push(i);
        }
        stk = stack<int>();
        for (int i = n - 1; i >= 0; --i) {
            int v = nums[i];
            while (!stk.empty() && nums[stk.top()] > v) {
                stk.pop();
            }
            if (!stk.empty()) {
                right[i] = stk.top();
            }
            stk.push(i);
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (left[i] + 1 <= k && k <= right[i] - 1) {
                // 3. ans 是滚动维护的历史最大值。新候选 nums[i] * (right[i] - left[i] - 1) 不能改进时保留原值。
                ans = max(ans, nums[i] * (right[i] - left[i] - 1));
            }
        }
        return ans;
    }
};
}

// 解法 2 · 二分查找
// For any subarray containing `k`, the minimum value decreases (or stays the same) as we expand outward from `k`. We can preprocess the array so that `arr[i]` represents the minimum value in the subarray from `i` to `k` (for left side) or from `k` to `i` (for right side). This creates sorted arrays on each side, allowing binary search to quickly find how far we can extend while maintaining at least a given minimum value.
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-score-of-a-good-subarray.md
namespace method2 {
class Solution {
public:
    int maximumScore(vector<int>& nums, int k) {
        int n = nums.size(), res = 0;
        vector<int> arr = nums;

        for (int i = k - 1; i >= 0; i--) {
            arr[i] = min(arr[i], arr[i + 1]);
        }
        for (int i = k + 1; i < n; i++) {
            arr[i] = min(arr[i], arr[i - 1]);
        }

        vector<int> leftArr(arr.begin(), arr.begin() + k + 1);
        vector<int> rightArr(arr.begin() + k, arr.end());

        set<int> candidates(arr.begin(), arr.end());
        for (int minVal : candidates) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int l = lower_bound(leftArr.begin(), leftArr.end(), minVal) - leftArr.begin();
            int r = findRight(rightArr, minVal);
            // res 是滚动维护的历史最大值。新候选 minVal * (k - l + 1 + r) 不能改进时保留原值。
            res = max(res, minVal * (k - l + 1 + r));
        }
        return res;
    }

private:
    int findRight(vector<int>& arr, int target) {
        int lo = 0, hi = arr.size() - 1, pos = 0;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (arr[mid] >= target) {
                pos = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return pos;
    }
};
}

// 解法 3 · 二分查找 (Overwriting the Input)
// This is a space-optimized version of the previous approach. Instead of creating a separate array, we modify the input array directly. The left portion becomes non-decreasing toward `k`, and the right portion becomes non-increasing from `k`. We can then binary search directly on the modified input array.
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-score-of-a-good-subarray.md
namespace method3 {
class Solution {
public:
    int maximumScore(vector<int>& nums, int k) {
        int n = nums.size(), res = 0;

        for (int i = k - 1; i >= 0; i--) {
            nums[i] = min(nums[i], nums[i + 1]);
        }
        for (int i = k + 1; i < n; i++) {
            nums[i] = min(nums[i], nums[i - 1]);
        }

        auto findLeft = [&](int target) {
            int lo = 0, hi = k;
            while (lo <= hi) {
                int mid = (lo + hi) / 2;
                if (nums[mid] < target) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
            return lo;
        };

        auto findRight = [&](int target) {
            int lo = k, hi = n - 1;
            while (lo <= hi) {
                int mid = (lo + hi) / 2;
                if (nums[mid] >= target) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
            return hi;
        };

        set<int> candidates(nums.begin(), nums.end());
        for (int minVal : candidates) {
            int i = findLeft(minVal);
            int j = findRight(minVal);
            // res 是滚动维护的历史最大值。新候选 minVal * (j - i + 1) 不能改进时保留原值。
            res = max(res, minVal * (j - i + 1));
        }
        return res;
    }
};
}

using Solution = method1::Solution;
