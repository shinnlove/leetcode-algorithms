// LeetCode 189 · 轮转数组 / Rotate Array · Medium
// 配套笔记  ../LT_0189_双指针_轮转数组.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7],3] → [5,6,7,1,2,3,4]
// 自测  向右移动 k 步等价于移动 k 对 n 取余后的步数。先用 k=n 验证原序列不变。
// 02_双指针 / 01_相向与同向指针 · 全局 #34
// https://leetcode.cn/problems/rotate-array/
// 三次翻转、按置换环搬移、辅助数组按目标下标放置
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0189.Rotate%20Array/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotate-array.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 三次翻转
// 右旋 $k$ 步。开新数组再拷回是 $O(n)$ 空间； $n≤ 10^5$，进阶要原地。右旋 $k$ 位等于「后 $k$ 个移到前面」。整体反转后，前 $k$ 与后 $n-k$ 再各自反转，三段翻转完成轮换，只交换元素。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0189.Rotate%20Array/README.md
namespace method1 {
class Solution {
public:
    void rotate(vector<int>& nums, int k) {
        int n = nums.size();
        k %= n;
        reverse(nums.begin(), nums.end());
        reverse(nums.begin(), nums.begin() + k);
        reverse(nums.begin() + k, nums.end());
    }
};
}

// 解法 2 · 按置换环搬移
// We can rotate in-place by following cycles. Starting from any position, we move the element to its destination, then move the displaced element to its destination, and so on until we return to the starting position. If the cycle doesn't cover all elements (which happens when `n` and `k` share a common divisor), we start a new cycle from the next position. This ensures every element is moved exactly once.
// 时间: O(n) 空间: O(1) extra space.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotate-array.md
namespace method2 {
class Solution {
public:
    void rotate(vector<int>& nums, int k) {
        int n = nums.size();
        k %= n;
        int count = 0;

        for (int start = 0; count < n; start++) {
            int current = start;
            int prev = nums[start];
            do {
                int nextIdx = (current + k) % n;
                int temp = nums[nextIdx];
                nums[nextIdx] = prev;
                prev = temp;
                current = nextIdx;
                count++;
            } while (start != current);
        }
    }
};
}

// 解法 3 · 辅助数组按目标下标放置
// Instead of repeatedly shifting elements, we can directly compute the final position of each element. If an element is at index `i`, after rotation it will be at index `(i + k) % n`. By using a temporary array to store the rotated result, we can place each element in its correct position in a single pass, then copy everything back.
// 时间: O(n) 空间: O(n) extra space.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotate-array.md
namespace method3 {
class Solution {
public:
    void rotate(vector<int>& nums, int k) {
        int n = nums.size();
        vector<int> tmp(n);
        for (int i = 0; i < n; i++) {
            tmp[(i + k) % n] = nums[i];
        }
        for (int i = 0; i < n; i++) {
            nums[i] = tmp[i];
        }
    }
};
}

using Solution = method1::Solution;
