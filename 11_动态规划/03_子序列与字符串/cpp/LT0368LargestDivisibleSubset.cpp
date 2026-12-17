// LeetCode 368 · 最大整除子集 / Largest Divisible Subset · Medium
// 配套笔记  ../LT_0368_动态规划_最大整除子集.md
// 可连接条件由小于变为整除，并记录前驱恢复集合。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → [1,2]
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #423
// https://leetcode.cn/problems/largest-divisible-subset/
// 排序 + 动态规划、动态规划 (自顶向下)、动态规划 (自顶向下) 空间压缩
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0368.Largest%20Divisible%20Subset/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-divisible-subset.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 动态规划
// 最大子集须任意两数互相整除。无序时整除关系不构成链。排序后只需看较大数是否整除较小数，转移与 LIS 相同。 $f[i]$ 为以 $nums[i]$ 为最大元的最长整除子集。 $nums[i]\% nums[j]=0$ 则可接 $f[j]+1$。记下最大 $f$ 的下标，再倒序按长度递减还原元素。 我们先对数组进行排序，这样可以保证对于任意的 $i \lt j$，如果 $nums[i]$ 可以整除 $nums[j]$，那么 $nums[i]$ 一定在 $nums[j]$ 的左边。 接下来，我们定义 $f[i]$ 表示以 $nums[i]$ 为最大元素的最大整除子集的大小，初始时 $f[i]=1$。 对于每一个 $i$，我们从左往右枚举 $j$，如果 $nums[i]$ 可以被 $nums[j]$ 整除，那么 $f[i]$ 可以从 $f[j]$ 转移而来，我们更新 $f[i]=max(f[i], f[j]+1)$。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0368.Largest%20Divisible%20Subset/README.md
namespace method1 {
class Solution {
public:
    vector<int> largestDivisibleSubset(vector<int>& nums) {
        // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        ranges::sort(nums);
        int n = nums.size();
        // 2. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[n];
        int k = 0;
        for (int i = 0; i < n; ++i) {
            f[i] = 1;
            for (int j = 0; j < i; ++j) {
                if (nums[i] % nums[j] == 0) {
                    // 3. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = max(f[i], f[j] + 1);
                }
            }
            if (f[k] < f[i]) {
                k = i;
            }
        }
        int m = f[k];
        vector<int> ans;
        for (int i = k; m > 0; --i) {
            if (nums[k] % nums[i] == 0 && f[i] == m) {
                ans.push_back(nums[i]);
                k = i;
                --m;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划 (自顶向下)
// 以 dfs(0, -1, nums) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// A divisible subset has a special property: if we sort the numbers, then for any pair in the subset, the larger number must be divisible by the smaller one. This means if we sort the array and pick elements in order, we only need to check divisibility with the most recently picked element. We can use recursion with memoization to try including or skipping each number.
// 时间: O(n ^ 2) 空间: O(n ^ 2)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-divisible-subset.md
namespace method2 {
class Solution {
private:
    vector<vector<vector<int>>> cache;

public:
    vector<int> largestDivisibleSubset(vector<int>& nums) {
        // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        int n = nums.size();
        cache = vector<vector<vector<int>>>(n, vector<vector<int>>(n + 1));
        return dfs(0, -1, nums);
    }

    vector<int> dfs(int i, int prevIndex, vector<int>& nums) {
        if (i == nums.size()) return {};
        if (!cache[i][prevIndex + 1].empty()) return cache[i][prevIndex + 1];

        vector<int> res = dfs(i + 1, prevIndex, nums);

        if (prevIndex == -1 || nums[i] % nums[prevIndex] == 0) {
            vector<int> tmp = {nums[i]};
            vector<int> next = dfs(i + 1, i, nums);
            tmp.insert(tmp.end(), next.begin(), next.end());
            if (tmp.size() > res.size()) res = tmp;
        }

        return cache[i][prevIndex + 1] = res;
    }
};
}

// 解法 3 · 动态规划 (自顶向下) 空间压缩
// We can simplify the state by observing that we only need to track the starting index, not the previous index. For each starting position, we find the longest divisible subset that begins there. When building the subset from index `i`, we look at all later indices `j` where `nums[j]` is divisible by `nums[i]` and take the best result.
// 时间: O(n ^ 2) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-divisible-subset.md
namespace method3 {
class Solution {
private:
    vector<vector<int>> cache;

public:
    vector<int> largestDivisibleSubset(vector<int>& nums) {
        // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        int n = nums.size();
        cache.resize(n, vector<int>());

        vector<int> res;
        for (int i = 0; i < n; i++) {
            vector<int> tmp = dfs(i, nums);
            if (tmp.size() > res.size()) {
                res = tmp;
            }
        }
        return res;
    }

    vector<int> dfs(int i, vector<int>& nums) {
        if (!cache[i].empty()) return cache[i];

        vector<int> res = {nums[i]};
        // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
        for (int j = i + 1; j < nums.size(); j++) {
            if (nums[j] % nums[i] == 0) {
                vector<int> tmp = {nums[i]};
                vector<int> next = dfs(j, nums);
                tmp.insert(tmp.end(), next.begin(), next.end());

                if (tmp.size() > res.size()) {
                    res = tmp;
                }
            }
        }
        return cache[i] = res;
    }
};
}

using Solution = method1::Solution;
