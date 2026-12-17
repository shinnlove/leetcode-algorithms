// LeetCode 1291 · 顺次数 / Sequential Digits · Medium
// 配套笔记  ../LT_1291_数学与数论_顺次数.md
// 从起始数字逐位递增构造，范围内筛选。
// 手算样例 1（参数列表 → 参考结果）  [100,300] → [123,234]
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #470
// https://leetcode.cn/problems/sequential-digits/
// 枚举、模拟、广度优先搜索
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1291.Sequential%20Digits/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sequential-digits.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 顺序数字由连续递增数位组成，全体不超过 $1+2+…+9$ 的子串，数量很少。 $low,high$ 达 $10^9$，不宜按值扫描。枚举起点 $i$ 与终点 $j$，拼接 $i\ldots j$，落在区间内则收集，最后排序。 我们可以枚举数字的第一位 $i$，然后枚举数字的最后一位 $j$，那么这个数字就是 $i,i+1,…,j$ 这 $j-i+1$ 个数字组成的。我们可以通过不断地将数字乘以 $10$ 并加上下一个数字 $j+1$ 来得到下一个数字，如果数字在 $[low, high]$ 的范围内，我们就将它加入答案中。 枚举结束后，我们将答案数组排序并返回即可。
// 时间复杂度近似 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1291.Sequential%20Digits/README.md
namespace method1 {
class Solution {
public:
    vector<int> sequentialDigits(int low, int high) {
        vector<int> ans;
        for (int i = 1; i < 9; ++i) {
            int x = i;
            // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < 10; ++j) {
                x = x * 10 + j;
                if (x >= low && x <= high) {
                    ans.push_back(x);
                }
            }
        }
        // 2. 直接重排 ans 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(ans.begin(), ans.end());
        return ans;
    }
};
}

// 解法 2 · 模拟
// Instead of checking every number, we can generate only the valid sequential digit numbers directly. For a number with `d` digits starting with digit `s`, we can build it by appending consecutive digits. For example, starting with 3 and building a 4-digit number gives us 3456. We iterate over all valid digit lengths and starting digits, constructing each candidate and checking if it falls within `[low, high]`.
// 时间: O(1) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sequential-digits.md
namespace method2 {
class Solution {
public:
    vector<int> sequentialDigits(int low, int high) {
        vector<int> res;
        int lowDigit = to_string(low).length();
        int highDigit = to_string(high).length();

        for (int digits = lowDigit; digits <= highDigit; digits++) {
            for (int start = 1; start < 10; start++) {
                if (start + digits > 10) {
                    break;
                }
                int num = start;
                int prev = start;
                for (int i = 1; i < digits; i++) {
                    // num 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                    num = num * 10 + (++prev);
                }
                if (num >= low && num <= high) {
                    res.push_back(num);
                }
            }
        }
        return res;
    }
};
}

// 解法 3 · 广度优先搜索
// We can think of generating sequential digit numbers as a BFS traversal. Start with single digits 1 through 9 in a queue. For each number, we can extend it by appending the next consecutive digit (if the last digit is less than 9). Processing the queue level by level naturally generates numbers in increasing order of length, and within each length, in increasing order of value.
// 时间: O(1) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sequential-digits.md
namespace method3 {
class Solution {
public:
    vector<int> sequentialDigits(int low, int high) {
        vector<int> res;
        queue<int> queue;

        for (int i = 1; i < 10; i++) {
            queue.push(i);
        }

        while (!queue.empty()) {
            int n = queue.front();
            queue.pop();

            // 边界自测  令 n 恰好等于 high，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (n > high) {
                continue;
            }
            if (n >= low && n <= high) {
                res.push_back(n);
            }
            int ones = n % 10;
            if (ones < 9) {
                queue.push(n * 10 + (ones + 1));
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;
