// LeetCode 2460 · 对数组执行操作 / Apply Operations to an Array · Easy
// 02_双指针 / 01_相向与同向指针 · 全局 #985
// https://leetcode.cn/problems/apply-operations-to-an-array/
// 模拟、模拟 (空间压缩)、双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2460.Apply%20Operations%20to%20an%20Array/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/apply-operations-to-an-array.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// $n ≤ 2000$，按题意从左到右合并相等相邻项（左倍增、右置零），再把非零稳定排序到左侧。两遍线性扫描即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2460.Apply%20Operations%20to%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    vector<int> applyOperations(vector<int>& nums) {
        int n = nums.size();
        for (int i = 0; i < n - 1; ++i) {
            if (nums[i] == nums[i + 1]) {
                nums[i] <<= 1;
                nums[i + 1] = 0;
            }
        }
        vector<int> ans(n);
        int i = 0;
        for (int& x : nums) {
            if (x) {
                ans[i++] = x;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 模拟 (空间压缩)
// 完整实现位于本题的 C++ 文件。返回处 `return nums` 给出了这一版最终取值的位置。
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/apply-operations-to-an-array.md
namespace method2 {
class Solution {
public:
    vector<int> applyOperations(vector<int>& nums) {
        int n = nums.size();
        for (int i = 0; i < n - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                nums[i] *= 2;
                nums[i + 1] = 0;
            }
        }

        int l = 0;
        for (int r = 0; r < n; r++) {
            if (nums[r] != 0) {
                nums[l++] = nums[r];
            }
        }

        while (l < n) {
            nums[l++] = 0;
        }

        return nums;
    }
};
}

// 解法 3 · 双指针
// 完整实现位于本题的 C++ 文件。返回处 `return nums` 给出了这一版最终取值的位置。
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/apply-operations-to-an-array.md
namespace method3 {
class Solution {
public:
    vector<int> applyOperations(vector<int>& nums) {
        int n = nums.size();
        for (int i = 0; i < n - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                nums[i] *= 2;
                nums[i + 1] = 0;
            }
        }

        for (int l = 0, r = 0; r < n; r++) {
            if (nums[r] != 0) {
                swap(nums[l++], nums[r]);
            }
        }

        return nums;
    }
};
}

using Solution = method1::Solution;
