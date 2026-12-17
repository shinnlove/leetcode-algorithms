// LeetCode 989 · 数组形式的整数加法 / Add to Array-Form of Integer · Easy
// 配套笔记  ../LT_0989_数学与数论_数组形式的整数加法.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,0,0],34] → [1,2,3,4]
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #829
// https://leetcode.cn/problems/add-to-array-form-of-integer/
// 模拟、Without Reverse()
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0989.Add%20to%20Array-Form%20of%20Integer/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-to-array-form-of-integer.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 数组表示的整数加上 $k$，需处理进位。从最低位起把 $k$ 加到当前位，用除法留下进位继续，直到数组与 $k$ 都耗尽。结果先低后高，最后反转。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 表示 num 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0989.Add%20to%20Array-Form%20of%20Integer/README.md
namespace method1 {
class Solution {
public:
    vector<int> addToArrayForm(vector<int>& num, int k) {
        vector<int> ans;
        for (int i = num.size() - 1; i >= 0 || k > 0; --i) {
            k += (i >= 0 ? num[i] : 0);
            ans.push_back(k % 10);
            k /= 10;
        }
        ranges::reverse(ans);
        return ans;
    }
};
}

// 解法 2 · Without Reverse()
// We can avoid the explicit reverse operation by inserting digits at the front of our result as we compute them. Using a deque (double-ended queue) or linked list allows O(1) insertion at the front. The logic remains the same: process from right to left, compute each digit with the carry, and build the result. The difference is just in how we construct the output to avoid a final reversal step.
// 时间: O(max(n, m)) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/add-to-array-form-of-integer.md
namespace method2 {
class Solution {
public:
    vector<int> addToArrayForm(vector<int>& num, int k) {
        list<int> result;
        int carry = 0, i = num.size() - 1;

        while (i >= 0 || k > 0 || carry > 0) {
            int digit = k % 10;
            int sum = carry + (i >= 0 ? num[i] : 0) + digit;

            result.push_front(sum % 10);
            carry = sum / 10;

            k /= 10;
            i--;
        }

        return vector<int>(result.begin(), result.end());
    }
};
}

using Solution = method1::Solution;
