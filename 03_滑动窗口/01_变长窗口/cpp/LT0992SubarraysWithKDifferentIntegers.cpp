// LeetCode 992 · K 个不同整数的子数组 / Subarrays with K Different Integers · Hard
// 配套笔记  ../LT_0992_滑动窗口_K_个不同整数的子数组.md
// 恰好 K 种元素转为 atMost(K)-atMost(K-1)。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,1,2,3],2] → 7
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #391
// https://leetcode.cn/problems/subarrays-with-k-different-integers/
// 双指针、滑动窗口、滑动窗口 (单次扫描) - I
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0992.Subarrays%20with%20K%20Different%20Integers/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarrays-with-k-different-integers.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 恰含 $k$ 种整数的子数组个数。 $n≤ 2× 10^4$，不能枚举。种类数随窗口单调，于是“至多 $k$ 种”可用滑动窗口。恰为 $k$ 种等于“至多 $k$ 种的最左端”减去“至多 $k-1$ 种的最左端”，对每个右端点求和。 我们遍历数组 $nums$，对于每个 $i$，我们需要找到最小的 $j_1$，使得 $nums[j_1], nums[j_1 + 1], \dots, nums[i]$ 中不同的整数个数小于等于 $k$，以及最小的 $j_2$，使得 $nums[j_2], nums[j_2 + 1], \dots, nums[i]$ 中不同的整数个数小于等于 $k-1$。那么 $j_2 - j_1$ 就是以 $i$ 结尾的满足条件的子数组的个数。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0992.Subarrays%20with%20K%20Different%20Integers/README.md
namespace method1 {
class Solution {
public:
    int subarraysWithKDistinct(vector<int>& nums, int k) {
        vector<int> left = f(nums, k);
        vector<int> right = f(nums, k - 1);
        int ans = 0;
        for (int i = 0; i < nums.size(); ++i) {
            // 本轮对 ans 的贡献是 right[i] - left[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += right[i] - left[i];
        }
        return ans;
    }

    vector<int> f(vector<int>& nums, int k) {
        int n = nums.size();
        vector<int> pos(n);
        int cnt[n + 1];
        memset(cnt, 0, sizeof(cnt));
        int s = 0;
        for (int i = 0, j = 0; i < n; ++i) {
            if (++cnt[nums[i]] == 1) {
                ++s;
            }
            for (; s > k; ++j) {
                if (--cnt[nums[j]] == 0) {
                    --s;
                }
            }
            pos[i] = j;
        }
        return pos;
    }
};
}

// 解法 2 · 滑动窗口
// Counting subarrays with exactly `k` distinct values is tricky because adding an element can either increase or maintain the count of distinct values. A clever observation is that we can reframe the problem: subarrays with exactly `k` distinct = subarrays with at most `k` distinct minus subarrays with at most `k-1` distinct. Counting "at most k" is easier using a sliding window that shrinks whenever we exceed `k` distinct va…
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarrays-with-k-different-integers.md
namespace method2 {
class Solution {
public:
    int subarraysWithKDistinct(vector<int>& nums, int k) {
        return atMostK(nums, k) - atMostK(nums, k - 1);
    }

private:
    int atMostK(vector<int>& nums, int k) {
        unordered_map<int, int> count;
        int res = 0, l = 0;

        for (int r = 0; r < nums.size(); r++) {
            // 1. count 以 nums[r] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[nums[r]]++;
            if (count[nums[r]] == 1) {
                k--;
            }

            // 2. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
            while (k < 0) {
                count[nums[l]]--;
                if (count[nums[l]] == 0) {
                    k++;
                }
                l++;
            }

            // 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
            res += (r - l + 1);
        }

        return res;
    }
};
}

// 解法 3 · 滑动窗口 (单次扫描) - I
// Instead of computing "at most k" twice, we can count exactly `k` in a single pass by tracking a range of valid left boundaries. For any right pointer position with exactly `k` distinct values, there may be multiple valid starting positions. We maintain two left pointers: `l_far` marks the leftmost valid start, and `l_near` marks the rightmost valid start (where the leftmost element appears exactly once). The count of valid …
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarrays-with-k-different-integers.md
namespace method3 {
class Solution {
public:
    int subarraysWithKDistinct(vector<int>& nums, int k) {
        unordered_map<int, int> count;
        int res = 0, l_far = 0, l_near = 0;

        for (int r = 0; r < nums.size(); r++) {
            // 1. count 以 nums[r] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[nums[r]]++;

            // 2. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
            while (count.size() > k) {
                count[nums[l_near]]--;
                if (count[nums[l_near]] == 0) {
                    count.erase(nums[l_near]);
                }
                l_near++;
                l_far = l_near;
            }

            while (count[nums[l_near]] > 1) {
                // 3. count 以 nums[l_near] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                count[nums[l_near]]--;
                l_near++;
            }

            if (count.size() == k) {
                res += l_near - l_far + 1;
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;
