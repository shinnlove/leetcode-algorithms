// LeetCode 1343 · 大小为 K 且平均值大于等于阈值的子数组数目 / Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold · Medium
// 配套笔记  ../LT_1343_滑动窗口_大小为_K_且平均值大于等于阈值的子数组数目.md
// 手算样例 1（参数列表 → 参考结果）  [[2,2,2,2,5,5,5,8],3,4] → 3
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #817
// https://leetcode.cn/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/
// 滑动窗口、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1343.Number%20of%20Sub-arrays%20of%20Size%20K%20and%20Average%20Greater%20than%20or%20Equal%20to%20Threshold/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 滑动窗口
// 定长 $k$ 的子数组平均数 $≥ threshold$。 $n ≤ 10^5$，不可每次重算窗口。平均数比较等价于窗口和与 $k × threshold$ 比较。维护长为 $k$ 的滑动和，右进左出，线性统计达标窗口。 不妨将 $threshold$ 乘以 $k$，这样我们就可以直接比较窗口内的和与 $threshold$ 的大小关系。 我们维护一个长度为 $k$ 的滑动窗口，每次计算窗口内的和 $s$，如果 $s$ 大于等于 $threshold$，则答案加一。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1343.Number%20of%20Sub-arrays%20of%20Size%20K%20and%20Average%20Greater%20than%20or%20Equal%20to%20Threshold/README.md
namespace method1 {
class Solution {
public:
    int numOfSubarrays(vector<int>& arr, int k, int threshold) {
        threshold *= k;
        int s = accumulate(arr.begin(), arr.begin() + k, 0);
        int ans = s >= threshold;
        for (int i = k; i < arr.size(); ++i) {
            // 本轮对 s 的贡献是 arr[i] - arr[i - k]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += arr[i] - arr[i - k];
            ans += s >= threshold;
        }
        return ans;
    }
};
}

// 解法 2 · 枚举所有候选
// For each valid starting position of a subarray of size `k`, we compute the sum of all elements in that window and check if the average meets the threshold. This approach recalculates the sum from scratch for every window.
// 时间: O(n * k) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold.md
namespace method2 {
class Solution {
public:
    int numOfSubarrays(vector<int>& arr, int k, int threshold) {
        int res = 0, l = 0;

        for (int r = k - 1; r < arr.size(); r++) {
            int sum = 0;
            for (int i = l; i <= r; i++) {
                // 本轮对 sum 的贡献是 arr[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                sum += arr[i];
            }
            if (sum / k >= threshold) {
                res++;
            }
            l++;
        }
        return res;
    }
};
}

// 解法 3 · 滑动窗口 - I
// We maintain a running sum of the current window. When the window slides, we add the new element entering from the right and remove the element leaving from the left. This gives constant-time updates per window instead of recalculating from scratch.
// 时间: O(n) 空间: O(1) extra space.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold.md
namespace method3 {
class Solution {
public:
    int numOfSubarrays(vector<int>& arr, int k, int threshold) {
        int res = 0, curSum = 0;

        for (int i = 0; i < k - 1; i++) {
            curSum += arr[i];
        }

        for (int L = 0; L <= arr.size() - k; L++) {
            curSum += arr[L + k - 1];
            if ((curSum / k) >= threshold) {
                res++;
            }
            curSum -= arr[L];
        }

        return res;
    }
};
}

using Solution = method1::Solution;
