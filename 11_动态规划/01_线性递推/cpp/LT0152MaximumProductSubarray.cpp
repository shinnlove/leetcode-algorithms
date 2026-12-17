// LeetCode 152 · 乘积最大子数组 / Maximum Product Subarray · Medium
// 配套笔记  ../LT_0152_动态规划_乘积最大子数组.md
// 负数会翻转大小关系，必须同时维护最大与最小乘积。
// 手算样例 1（参数列表 → 参考结果）  [[2,3,-2,4]] → 6
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #100
// https://leetcode.cn/problems/maximum-product-subarray/
// 动态规划、Prefix & 后缀、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0152.Maximum%20Product%20Subarray/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-product-subarray.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 最大子数组和可以用 Kadane，乘积则不同：负数会让最大变最小、最小变最大，零会切断。 $n≤ 2× 10^4$。同时维护以当前位置结尾的最大与最小乘积，新数乘上两者或单独成段，三者取最大/最小。答案是扫描过程中最大乘积的最大值。 我们定义两个变量 $f$ 和 $g$，其中 $f$ 表示以 $nums[i]$ 结尾的乘积最大子数组的乘积，而 $g$ 表示以 $nums[i]$ 结尾的乘积最小子数组的乘积。初始时 $f$ 和 $g$ 都等于 $nums[0]$。答案为所有 $f$ 中的最大值。 从 $i=1$ 开始，我们可以考虑将第 $i$ 个数 $nums[i]$ 添加到前面的乘积最大或者乘积最小的子数组乘积的后面，或者单独作为一个子数组乘积（即此时子数组长度只有 $1$）。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。我们只需要遍历数组一次即可求得答案。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0152.Maximum%20Product%20Subarray/README.md
namespace method1 {
class Solution {
public:
    int maxProduct(vector<int>& nums) {
        int f = nums[0], g = nums[0], ans = nums[0];
        for (int i = 1; i < nums.size(); ++i) {
            int ff = f, gg = g;
            f = max({nums[i], ff * nums[i], gg * nums[i]});
            g = min({nums[i], ff * nums[i], gg * nums[i]});
            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, f);
        }
        return ans;
    }
};
}

// 解法 2 · Prefix & 后缀
// The key idea is that the maximum product subarray must appear as either: - a prefix product of some segment, or - a suffix product of some segment. Why this works: - Negative numbers flip signs. If a subarray has an even number of negatives, the full product is positive. - If it has an odd number of negatives, removing either: - the prefix up to the first negative, or - the suffix after the last negative will give the maxim…
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-product-subarray.md
namespace method2 {
class Solution {
public:
    int maxProduct(vector<int>& nums) {
        int n = nums.size(), res = nums[0];
        int prefix = 0, suffix = 0;

        for (int i = 0; i < n; i++) {
            prefix = nums[i] * (prefix == 0 ? 1 : prefix);
            suffix = nums[n - 1 - i] * (suffix == 0 ? 1 : suffix);
            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, max(prefix, suffix));
        }
        return res;
    }
};
}

// 解法 3 · 枚举所有候选
// A subarray product can change drastically because of: - Negative numbers → can flip max to min and vice-versa - Zero → resets the product In brute force, we: - Fix a starting index - Keep multiplying elements to the right - Track the maximum product seen This works because every possible contiguous subarray is explicitly evaluated.
// 时间: O(n ^ 2) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-product-subarray.md
namespace method3 {
class Solution {
public:
    int maxProduct(vector<int>& nums) {
        int res = nums[0];

        for (int i = 0; i < nums.size(); i++) {
            int cur = nums[i];
            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, cur);
            for (int j = i + 1; j < nums.size(); j++) {
                cur *= nums[j];
                res = max(res, cur);
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;
