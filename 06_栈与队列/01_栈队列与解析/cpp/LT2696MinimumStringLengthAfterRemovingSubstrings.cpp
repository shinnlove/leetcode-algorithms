// LeetCode 2696 · 删除子串后的字符串最小长度 / Minimum String Length After Removing Substrings · Easy
// 配套笔记  ../LT_2696_栈与队列_删除子串后的字符串最小长度.md
// 手算样例 1（参数列表 → 参考结果）  ["ABFCACDB"] → 2
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #1529
// https://leetcode.cn/problems/minimum-string-length-after-removing-substrings/
// 栈、算法一：暴力
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2696.Minimum%20String%20Length%20After%20Removing%20Substrings/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/346/a/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈
// $AB$、 $CD$ 可删除且可能连锁。反复 `replace` 最坏平方。相邻可消时与括号匹配相同，栈顶与当前字符恰好组成这两对则弹出，否则入栈。 预先压入空哨兵省去空栈判断，剩余长度减一即答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2696.Minimum%20String%20Length%20After%20Removing%20Substrings/README.md
namespace method1 {
class Solution {
public:
    int minLength(string s) {
        string stk = " ";
        for (char& c : s) {
            if ((c == 'B' && stk.back() == 'A') || (c == 'D' && stk.back() == 'C')) {
                stk.pop_back();
            } else {
                stk.push_back(c);
            }
        }
        return stk.size() - 1;
    }
};
}

// 解法 2 · 算法一：暴力
// 本题思路和 20. 有效的括号 是一样的。把 AB 看成一对括号 `()`，CD 看成另一对括号 `{}`。 暴力做法是不断把 AB 和 CD 去掉，直到 $s$ 中没有 AB 和 CD 为止。
// 时间复杂度：O(n^2)，其中 n 为 s 的长度。对于 AAA...BBB 这样的字符串，需要循环 O(n) 次，每次需要 O(n) 的时间。 空间复杂度：O(n)。替换过程中生成的字符串需要 O(n) 的空间。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/346/a/README.md
namespace method2 {
class Solution {
public:
    int minLength(string s) {
        regex ab("AB"), cd("CD");
        while (s.find("AB") != string::npos || s.find("CD") != string::npos) {
            s = regex_replace(s, ab, "");
            s = regex_replace(s, cd, "");
        }
        return s.length();
    }
};
}

using Solution = method1::Solution;
