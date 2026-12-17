// LeetCode 283 · 移动零 / Move Zeroes · Easy
// 配套笔记  ../LT_0283_双指针_移动零.md
// 手算样例 1（参数列表 → 参考结果）  [[0,1,0,3,12]] → [1,3,12,0,0]
// 自测  非零元素的相对顺序必须保留。测试 [0,1,0,2]，结果应为 [1,2,0,0]。
// 02_双指针 / 01_相向与同向指针 · 全局 #47
// https://leetcode.cn/problems/move-zeroes/
// 交换非零元素到写指针、压紧非零元素后统一补零、缓冲区稳定收集后回写
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0283.Move%20Zeroes/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/move-zeroes.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 交换非零元素到写指针
// 要把 $0$ 移到末尾且保持非零相对次序，可用双指针： $k$ 指向下一个非零应放的位置。 遇到非零就与 $nums[k]$ 交换并右移 $k$，则前 $k$ 位为原相对顺序的非零。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0283.Move%20Zeroes/README.md
namespace method1 {
class Solution {
public:
    void moveZeroes(vector<int>& nums) {
        int k = 0, n = nums.size();
        for (int i = 0; i < n; ++i) {
            if (nums[i]) {
                swap(nums[i], nums[k++]);
            }
        }
    }
};
}

// 解法 2 · 压紧非零元素后统一补零
// We can avoid extra space by overwriting the array in place. Use a left pointer to track where the next non-zero element should go. As we scan with a right pointer, each non-zero element gets copied to the left pointer's position. After the first pass, all non-zero elements are at the front in order. A second pass fills the remaining positions with zeros.
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/move-zeroes.md
namespace method2 {
class Solution {
public:
    void moveZeroes(vector<int>& nums) {
        int l = 0;
        for (int r = 0; r < nums.size(); r++) {
            if (nums[r] != 0) {
                nums[l++] = nums[r];
            }
        }

        // 边界自测  令 l 恰好等于 nums.size()，不会进入循环体。若改变比较符号，最小反例是什么？
        while (l < nums.size()) {
            nums[l++] = 0;
        }
    }
};
}

// 解法 3 · 缓冲区稳定收集后回写
// The simplest approach is to separate non-zero elements from zeros using extra storage. We collect all non-zero elements first, then write them back to the original array, filling the remaining positions with zeros. This guarantees the relative order of non-zero elements is preserved.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/move-zeroes.md
namespace method3 {
class Solution {
public:
    void moveZeroes(vector<int>& nums) {
        vector<int> tmp;
        for (int num : nums) {
            if (num != 0) {
                tmp.push_back(num);
            }
        }

        for (int i = 0; i < nums.size(); ++i) {
            // 边界自测  令 i 恰好等于 tmp.size()，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (i < tmp.size()) {
                nums[i] = tmp[i];
            } else {
                nums[i] = 0;
            }
        }
    }
};
}

using Solution = method1::Solution;
