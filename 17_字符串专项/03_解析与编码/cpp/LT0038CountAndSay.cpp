// LeetCode 38 · 外观数列 / Count and Say · Medium
// 配套笔记  ../LT_0038_字符串专项_外观数列.md
// 对上一项按连续段计数后编码。
// 手算样例 1（参数列表 → 参考结果）  [4] → "1211"
// 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
// 17_字符串专项 / 03_解析与编码 · 全局 #324
// https://leetcode.cn/problems/count-and-say/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0038.Count%20and%20Say/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 游程分组生成下一项
// 第 $n$ 项由第 $n-1$ 项描述而来，没有更直接的通项公式。 $n ≤ 30$，从 `"1"` 出发迭代 $n-1$ 次即可。 每一项都是对上一项做行程长度编码：将连续相同字符写成「次数 + 字符」。我们可以用双指针扫描当前串 $s$，把每一段的长度与字符追加到新串。题目进阶要求使用迭代，可以避免递归带来的调用栈开销。
// Lⱼ 为第 j 项长度。逐项编码时间 O(Σ Lⱼ)，保存上一项和当前项 O(max Lⱼ)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0038.Count%20and%20Say/README.md
namespace method1 {
class Solution {
public:
    string countAndSay(int n) {
        string s = "1";
        while (--n) {
            string t = "";
            for (int i = 0; i < s.size();) {
                int j = i;
                while (j < s.size() && s[j] == s[i]) ++j;
                t += to_string(j - i);
                t += s[i];
                i = j;
            }
            s = t;
        }
        return s;
    }
};
}

// 解法 2 · 递归
// 其实，按照题目描述的话，我们最容易想到的应该就是递归解法。 ​ 题目描述是： - `countAndSay(1) = "1"` - `countAndSay(n)` 是对 `countAndSay(n-1)` 的描述，然后转换成另一个数字字符串。 这个意思就是想求 `countAndSay(n)` 的话，必须先求 `countAndSay(n-1)`，这就是标准的递归。 ​ 使用递归求解，一定不要用大脑去模拟递归的过程。大脑能压几个栈？ ​ 正确的做法是：记住递归函数的定义。比如本题中的递归函数 `countAndSay(int n)`含义是当取值为 $n$ 时的外观数列。 ​ 那么，必须先求出取值为 $n - 1$ 时的外观数列，怎么求？根据递归函数的定义，就是 `countAndSay(n - 1)`。至于 `countAndSay(n - 1)` 怎么算的，我们不用管。只要知道这个函数能给我们正确的结果就行。
// 时间复杂度：O(n * m)，n 是输入的数字，m 是「外观数列」的最大长度； 空间复杂度：O(m)。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/1-99/38.%20Count%20and%20Say%20%E5%A4%96%E8%A7%82%E6%95%B0%E5%88%97.md
namespace method2 {
class Solution {
public:
    string countAndSay(int n) {
        if (n == 1) {
            return "1";
        }
        string before = countAndSay(n - 1);
        string res;
        char cur = before[0];
        int count = 1;
        for (int i = 1; i < before.size(); ++i) {
            if (before[i] != cur) {
                res += to_string(count) + cur;
                cur = before[i];
                count = 0;
            }
            count ++;
        }
        res += to_string(count) + cur;
        return res;
    }
};
}

using Solution = method1::Solution;
