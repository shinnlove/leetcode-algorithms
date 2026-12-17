// LeetCode 2040 · 两个有序数组的第 K 小乘积 / Kth Smallest Product of Two Sorted Arrays · Hard
// 配套笔记  ../LT_2040_二分查找_两个有序数组的第_K_小乘积.md
// 手算样例 1（参数列表 → 参考结果）  [[2,5],[3,4],2] → 8
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1445
// https://leetcode.cn/problems/kth-smallest-product-of-two-sorted-arrays/
// 二分查找、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2040.Kth%20Smallest%20Product%20of%20Two%20Sorted%20Arrays/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-smallest-product-of-two-sorted-arrays.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 两数组有序，乘积共可达 $2.5 × 10^9$ 个，不能物化。第 $k$ 小对阈值单调：乘积 $≤ p$ 的个数随 $p$ 不减。 在 $[-M,M]$ 上二分 $p$，计数时对 $nums1$ 的每个 $x$ 分类：正数则 $nums2[i] ≤ p/x$，负数则不等式反向，零则视 $p$ 是否非负。有序保证可用二分完成计数。 `bisect_left` 找到最小使计数 $≥ k$ 的 $p$。
// 时间复杂度 O(m log n log M)。其中 m 和 n 分别为 nums1 和 nums2 的长度，而 M 为 nums1 和 nums2 中的最大值的绝对值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2040.Kth%20Smallest%20Product%20of%20Two%20Sorted%20Arrays/README.md
namespace method1 {
class Solution {
public:
    long long kthSmallestProduct(vector<int>& nums1, vector<int>& nums2, long long k) {
        int m = nums1.size(), n = nums2.size();
        int a = max(abs(nums1[0]), abs(nums1[m - 1]));
        int b = max(abs(nums2[0]), abs(nums2[n - 1]));
        long long r = 1LL * a * b;
        long long l = -r;
        auto count = [&](long long p) {
            long long cnt = 0;
            for (int x : nums1) {
                if (x > 0) {
                    int l = 0, r = n;
                    while (l < r) {
                        // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                        int mid = (l + r) >> 1;
                        if (1LL * x * nums2[mid] > p) {
                            // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                            r = mid;
                        } else {
                            // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                            l = mid + 1;
                        }
                    }
                    cnt += l;
                } else if (x < 0) {
                    int l = 0, r = n;
                    while (l < r) {
                        int mid = (l + r) >> 1;
                        if (1LL * x * nums2[mid] <= p) {
                            r = mid;
                        } else {
                            l = mid + 1;
                        }
                    }
                    cnt += n - l;
                } else if (p >= 0) {
                    cnt += n;
                }
            }
            return cnt;
        };
        while (l < r) {
            long long mid = (l + r) >> 1;
            if (count(mid) >= k) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
};
}

// 解法 2 · 枚举所有候选
// The most direct approach computes all possible products by multiplying each element in the first array with each element in the second. After generating all products, we sort them and return the k-th smallest. While simple, this requires `O(m * n)` space and time for generation, plus `O(m * n * log(m * n))` for sorting, making it impractical for large inputs.
// 时间: O(m * n) 空间: O(m * n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-smallest-product-of-two-sorted-arrays.md
namespace method2 {
class Solution {
public:
    long long kthSmallestProduct(vector<int>& nums1, vector<int>& nums2, long long k) {
        int n = nums1.size(), m = nums2.size();
        vector<long long> prod;
        prod.reserve((size_t)n * m);
        for (int x : nums1) {
            for (int y : nums2) {
                prod.push_back(1LL * x * y);
            }
        }
        // 先使 prod 有序，后面的二分才能根据中点判断整侧元素。
        sort(prod.begin(), prod.end());
        return prod[k - 1];
    }
};
}

// 解法 3 · 二分查找 + 双指针
// We can optimize the counting step using two pointers instead of binary search for each element. By separating negative and non-negative numbers in both arrays, we handle four cases: negative times negative (positive result), positive times positive, negative times positive, and positive times negative. For each case, two pointers can efficiently count products less than or equal to the target by exploiting monotonicity.
// 时间: O((m + n) log N) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-smallest-product-of-two-sorted-arrays.md
namespace method3 {
class Solution {
public:
    long long kthSmallestProduct(vector<int>& nums1, vector<int>& nums2, long long k) {
        int n1 = nums1.size(), n2 = nums2.size();
        int pos1 = 0; // first non-negative in nums1
        while (pos1 < n1 && nums1[pos1] < 0) {
            pos1++;
        }
        int pos2 = 0; // first non-negative in nums2
        while (pos2 < n2 && nums2[pos2] < 0) {
            pos2++;
        }

        long long left = -10000000000LL, right = 10000000000LL;
        while (left <= right) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            long long mid = left + (right - left) / 2;
            if (count(nums1, nums2, pos1, pos2, n1, n2, mid) < k) {
                // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }

private:
    long long count(const vector<int>& nums1, const vector<int>& nums2,
                    int pos1, int pos2, int n1, int n2,
                    long long prod) {
        long long cnt = 0;

        // negative * negative -> positive
        int i = 0, j = pos2 - 1;
        while (i < pos1 && j >= 0) {
            if ((long long)nums1[i] * nums2[j] > prod) {
                i++;
            } else {
                // 3. 本轮对 cnt 的贡献是 (pos1 - i)。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += (pos1 - i);
                j--;
            }
        }

        // positive * positive -> positive
        i = pos1; j = n2 - 1;
        while (i < n1 && j >= pos2) {
            if ((long long)nums1[i] * nums2[j] > prod) {
                j--;
            } else {
                cnt += (j - pos2 + 1);
                i++;
            }
        }

        // negative * positive -> negative
        i = 0; j = pos2;
        while (i < pos1 && j < n2) {
            if ((long long)nums1[i] * nums2[j] > prod) {
                j++;
            } else {
                cnt += (n2 - j);
                i++;
            }
        }

        // positive * negative -> negative
        i = pos1; j = 0;
        while (i < n1 && j < pos2) {
            if ((long long)nums1[i] * nums2[j] > prod) {
                i++;
            } else {
                cnt += (n1 - i);
                j++;
            }
        }

        return cnt;
    }
};
}

using Solution = method1::Solution;
