// LeetCode 43 · 字符串相乘 / Multiply Strings · Medium
// 配套笔记  ../LT_0043_字符串专项_字符串相乘.md
// 逐位乘法把乘积累积到对应结果位。
// 手算样例 1（参数列表 → 参考结果）  ["2","3"] → "6"
// 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
// 17_字符串专项 / 03_解析与编码 · 全局 #242
// https://leetcode.cn/problems/multiply-strings/
// 数学乘法模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0043.Multiply%20Strings/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学乘法模拟
// 题目不允许将输入直接转为整数，也不允许使用内置大整数库。两串长度可达 $200$，普通整型无法容纳乘积。 竖式乘法给出位置关系： $num1$ 的第 $i$ 位与 $num2$ 的第 $j$ 位之积只贡献到固定的数位，各位的进位可以在全部累加之后再统一处理。 乘积长度至多为 $m+n$。我们可以申请长度为 $m+n$ 的数组作为草稿纸，按位累加后再从低位向高位进位，最后去掉可能的前导零。 假设 $num1$ 和 $num2$ 的长度分别为 $m$ 和 $n$，则它们的乘积的长度最多为 $m + n$。 证明如下： - 如果 $num1$ 和 $num2$ 都取最小值，那么它们的乘积为 ${10}^{m - 1} × {10}^{n - 1} = {10}^{m + n - 2}$，长度为 $m + n - 1$。
// 时间复杂度 O(mn)，空间复杂度 O(m + n)。其中 m 和 n 分别为 num1 和 num2 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0043.Multiply%20Strings/README.md
namespace method1 {
class Solution {
public:
    string multiply(string num1, string num2) {
        if (num1 == "0" || num2 == "0") {
            return "0";
        }
        int m = num1.size(), n = num2.size();
        vector<int> arr(m + n);
        for (int i = m - 1; i >= 0; --i) {
            int a = num1[i] - '0';
            for (int j = n - 1; j >= 0; --j) {
                int b = num2[j] - '0';
                arr[i + j + 1] += a * b;
            }
        }
        for (int i = arr.size() - 1; i; --i) {
            arr[i - 1] += arr[i] / 10;
            arr[i] %= 10;
        }
        int i = arr[0] ? 0 : 1;
        string ans;
        for (; i < arr.size(); ++i) {
            ans += '0' + arr[i];
        }
        return ans;
    }
};
}

// 解法 2 · Multiplication & Addition
// This approach mimics how we multiply numbers by hand. We multiply the larger number by each digit of the smaller number (starting from the rightmost digit), shifting the result appropriately by appending zeros. Then we add all these partial products together. This simulates the grade-school multiplication algorithm but operates entirely on strings to handle arbitrarily large numbers.
// 时间: O(min(m, n) * (m + n)) 空间: O(m + n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/multiply-strings.md
namespace method2 {
class Solution {
public:
    string multiply(string num1, string num2) {
        if (num1 == "0" || num2 == "0") return "0";

        if (num1.size() < num2.size()) {
            return multiply(num2, num1);
        }

        string res = "";
        int zero = 0;
        for (int i = num2.size() - 1; i >= 0; --i) {
            string cur = mul(num1, num2[i], zero);
            res = add(res, cur);
            zero++;
        }

        return res;
    }

    string mul(string s, char d, int zero) {
        int i = s.size() - 1, carry = 0;
        int digit = d - '0';
        string cur;

        while (i >= 0 || carry) {
            int n = (i >= 0) ? s[i] - '0' : 0;
            int prod = n * digit + carry;
            cur.push_back((prod % 10) + '0');
            carry = prod / 10;
            i--;
        }

        reverse(cur.begin(), cur.end());
        return cur + string(zero, '0');
    }

    string add(string num1, string num2) {
        int i = num1.size() - 1, j = num2.size() - 1, carry = 0;
        string res;

        while (i >= 0 || j >= 0 || carry) {
            int n1 = (i >= 0) ? num1[i] - '0' : 0;
            int n2 = (j >= 0) ? num2[j] - '0' : 0;
            int total = n1 + n2 + carry;
            res.push_back((total % 10) + '0');
            carry = total / 10;
            i--;
            j--;
        }

        reverse(res.begin(), res.end());
        return res;
    }
};
}

using Solution = method1::Solution;
