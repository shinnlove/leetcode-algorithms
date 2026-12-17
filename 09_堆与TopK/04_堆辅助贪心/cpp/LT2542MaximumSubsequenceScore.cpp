// LeetCode 2542 · 最大子序列的分数 / Maximum Subsequence Score · Medium
// 配套笔记  ../LT_2542_堆与TopK_最大子序列的分数.md
// 固定当前最小第二分量，再维护第一分量的最大 K 个和。
// 手算样例 1（参数列表 → 参考结果）  [[1,3,3,2],[2,1,3,4],3] → 12
// 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
// 09_堆与TopK / 04_堆辅助贪心 · 全局 #479
// https://leetcode.cn/problems/maximum-subsequence-score/
// 排序 + 优先队列（小根堆）、枚举所有候选 (递归)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2542.Maximum%20Subsequence%20Score/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subsequence-score.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 优先队列（小根堆）
// 从下标中选 $k$ 个，得分是 $nums1$ 所选之和乘以 $nums2$ 所选的最小值。枚举全部 $k$ 元子集不可行。 若最小值被定为某个 $a$，则只能在 $nums2≥ a$ 的位置中选 $k$ 个 $nums1$。按 $nums2$ 降序扫描时，最小值恰好是当前的 $a$，前面的候选都合法。小根堆保留最大的 $k$ 个 $nums1$，堆满时用和乘 $a$ 更新答案并弹出最小者，为后续腾出位置。 将 $nums2$ 与 $nums1$ 按照 $nums2$ 降序排序，然后从前往后遍历，维护一个小根堆，堆中存储 $nums1$ 中的元素，堆中元素个数不超过 $k$ 个，同时维护一个变量 $s$，表示堆中元素的和，遍历过程中不断更新答案。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums1 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2542.Maximum%20Subsequence%20Score/README.md
namespace method1 {
class Solution {
public:
    long long maxScore(vector<int>& nums1, vector<int>& nums2, int k) {
        int n = nums1.size();
        vector<pair<int, int>> nums(n);
        for (int i = 0; i < n; ++i) {
            nums[i] = {-nums2[i], nums1[i]};
        }
        // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        priority_queue<int, vector<int>, greater<int>> q;
        long long ans = 0, s = 0;
        for (auto& [a, b] : nums) {
            // 2. 本轮对 s 的贡献是 b。手推时保留累加前后的两个值，检查是否多算了一次。
            s += b;
            q.push(b);
            if (q.size() == k) {
                // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, s * -a);
                s -= q.top();
                q.pop();
            }
        }
        return ans;
    }
};
}

// 解法 2 · 枚举所有候选 (递归)
// 以 dfs(0, k, INT_MAX, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// We need to select exactly `k` indices. The score is the sum of selected elements from `nums1` multiplied by the minimum of selected elements from `nums2`. Since we must choose exactly `k` elements, we can use recursion to try all combinations: for each index, either include it or skip it. When we include an element, we update the running sum and track the minimum from `nums2`.
// 时间: O(2 ^ n) 空间: O(n) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subsequence-score.md
namespace method2 {
class Solution {
private:
    vector<int> nums1, nums2;
    int n;

public:
    long long maxScore(vector<int>& nums1, vector<int>& nums2, int k) {
        this->nums1 = nums1;
        this->nums2 = nums2;
        this->n = nums1.size();
        return dfs(0, k, INT_MAX, 0);
    }

private:
    long long dfs(int i, int k, int minVal, long long curSum) {
        if (k == 0) {
            return curSum * minVal;
        }
        if (i == n || (n - i) < k) {
            return INT_MIN;
        }
        if (minVal == 0) {
            return 0;
        }

        long long res = dfs(i + 1, k, minVal, curSum);
        // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
        res = max(res, dfs(i + 1, k - 1, min(minVal, nums2[i]), curSum + nums1[i]));
        return res;
    }
};
}

// 解法 3 · Min-堆 - II
// This is a space-optimized version that packs both values into a single 64-bit integer. Since the problem constraints allow values up to `10^5`, we can use bit shifting to combine `nums2` (upper bits) and `nums1` (lower bits). Sorting these combined values gives us the same ordering as sorting by `nums2`, and we can extract both values using bitwise operations.
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subsequence-score.md
namespace method3 {
class Solution {
public:
    long long maxScore(vector<int>& nums1, vector<int>& nums2, int k) {
        int n = nums1.size();
        vector<long long> arr(n);
        for (int i = 0; i < n; i++) {
            arr[i] = ((long long) nums2[i] << 30) | nums1[i];
        }

        sort(arr.rbegin(), arr.rend());
        // 1. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<int, vector<int>, greater<int>> minHeap;
        long long n1Sum = 0, res = 0;

        for (long long& num : arr) {
            int n1 = num & ((1LL << 30) - 1);
            int n2 = num >> 30;
            n1Sum += n1;
            minHeap.push(n1);

            if (minHeap.size() > k) {
                n1Sum -= minHeap.top();
                minHeap.pop();
            }
            if (minHeap.size() == k) {
                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                res = max(res, n1Sum * (long long)n2);
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;
