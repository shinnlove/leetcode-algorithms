// LeetCode 3174 · 清除数字 / Clear Digits · Easy
// 配套笔记  ../LT_3174_栈与队列_清除数字.md
// 手算样例 1（参数列表 → 参考结果）  ["abc"] → "abc"
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #793
// https://leetcode.cn/problems/clear-digits/
// 栈 + 模拟、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3174.Clear%20Digits/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3174.%20Clear%20Digits
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈 + 模拟
// 每遇到数字就删掉它和左侧最近的非数字。反复在字符串上 `remove` 是平方的。 从左扫描时，栈顶恰是「当前左侧最近仍保留的字符」，遇数字弹栈即模拟一次删除。 字母入栈、数字弹栈，最后把栈拼回字符串。每个字符进出一次。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3174.Clear%20Digits/README.md
namespace method1 {
class Solution {
public:
    string clearDigits(string s) {
        string stk;
        for (char c : s) {
            if (isdigit(c)) {
                stk.pop_back();
            } else {
                stk.push_back(c);
            }
        }
        return stk;
    }
};
}

// 解法 2 · 逐项维护状态
// 期望 O(n) 时间，索引、频数或栈上最多保留 O(n) 项；按余数开数组时空间为 O(k)。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3174.%20Clear%20Digits
namespace method2 {
class Solution {
 public:
  string clearDigits(string s) {
    string ans;

    for (const char c : s)
      if (isdigit(c))
        // Since `ans` only contains non-digit characters, popping the last
        // character is equivalent to deleting the closest non-digit character.
        ans.pop_back();
      else
        ans += c;

    return ans;
  }
};
}

using Solution = method1::Solution;
