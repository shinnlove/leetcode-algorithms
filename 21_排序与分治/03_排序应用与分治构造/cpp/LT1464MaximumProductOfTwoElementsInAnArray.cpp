// LeetCode 1464 · 数组中两元素的最大乘积 / Maximum Product of Two Elements in an Array · Easy
// 配套笔记  ../LT_1464_排序与分治_数组中两元素的最大乘积.md
// 手算样例 1（参数列表 → 参考结果）  [[3,4,5,2]] → 12
// 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
// 21_排序与分治 / 03_排序应用与分治构造 · 全局 #642
// https://leetcode.cn/problems/maximum-product-of-two-elements-in-an-array/
// 暴力枚举、排序、一次遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1464.Maximum%20Product%20of%20Two%20Elements%20in%20an%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 暴力枚举
// $n≤ 500$，枚举所有无序对计算 $(a-1)(b-1)$ 的最大值即可。
// 时间复杂度 O(n^2)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1464.Maximum%20Product%20of%20Two%20Elements%20in%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    int maxProduct(vector<int>& nums) {
        int ans = 0;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < n; ++j) {
                ans = max(ans, (nums[i] - 1) * (nums[j] - 1));
            }
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 对 $nums$ 进行排序，取最后两个元素，计算乘积 $(nums[n-1]-1) × (nums[n-2]-1)$ 即可。
// 时间复杂度 O(n log n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1464.Maximum%20Product%20of%20Two%20Elements%20in%20an%20Array/README.md
namespace method2 {
class Solution {
public:
    int maxProduct(vector<int>& nums) {
        sort(nums.rbegin(), nums.rend());
        return (nums[0] - 1) * (nums[1] - 1);
    }
};
}

// 解法 3 · 一次遍历
// 方法二仍需排序。一遍扫描维护最大值与次大值，即可在线性时间内得到同样的两个数。
// 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1464.Maximum%20Product%20of%20Two%20Elements%20in%20an%20Array/README.md
namespace method3 {
class Solution {
public:
    int maxProduct(vector<int>& nums) {
        int a = 0, b = 0;
        for (int v : nums) {
            // 边界自测  令 v 恰好等于 a，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (v > a) {
                b = a;
                a = v;
            } else if (v > b) {
                b = v;
            }
        }
        return (a - 1) * (b - 1);
    }
};
}

using Solution = method1::Solution;
