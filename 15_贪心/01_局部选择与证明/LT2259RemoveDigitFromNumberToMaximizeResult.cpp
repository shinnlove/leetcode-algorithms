// LeetCode 2259 · 移除指定数字得到的最大结果 / Remove Digit From Number to Maximize Result · Easy
// 15_贪心 / 01_局部选择与证明 · 全局 #1211
// https://leetcode.cn/problems/remove-digit-from-number-to-maximize-result/
// 暴力枚举、贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2259.Remove%20Digit%20From%20Number%20to%20Maximize%20Result/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 暴力枚举
// 必须删去恰好一个给定数字，使剩下的十进制串最大。长度不超过 $100$，每种删除位置拼出新串再取最大即可。 枚举所有等于 $digit$ 的下标 $i$，比较 $number[:i]+number[i+1:]$。字符串比较与数值比较一致。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为字符串 number 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2259.Remove%20Digit%20From%20Number%20to%20Maximize%20Result/README.md
namespace method1 {
class Solution {
public:
    string removeDigit(string number, char digit) {
        string ans = "0";
        for (int i = 0, n = number.size(); i < n; ++i) {
            char d = number[i];
            if (d == digit) {
                string t = number.substr(0, i) + number.substr(i + 1, n - i);
                if (ans < t) {
                    ans = t;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 贪心
// 方法一要生成并比较多段字符串。从左到右看，若某次出现的 $digit$ 小于它的下一位，删掉它会立刻让高位变大，这就是最优。若不存在这样的下降，则删最后一次出现，以免高位变小。 一遍记下最后位置 $last$，遇到 $d < number[i+1]$ 即可提前结束。时间降为线性。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 number 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2259.Remove%20Digit%20From%20Number%20to%20Maximize%20Result/README.md
namespace method2 {
class Solution {
public:
    string removeDigit(string number, char digit) {
        int n = number.size();
        int last = -1;
        for (int i = 0; i < n; ++i) {
            char d = number[i];
            if (d == digit) {
                last = i;
                if (i + 1 < n && number[i] < number[i + 1]) {
                    break;
                }
            }
        }
        return number.substr(0, last) + number.substr(last + 1);
    }
};
}

using Solution = method1::Solution;
