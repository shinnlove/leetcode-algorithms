// LeetCode 1108 · IP 地址无效化 / Defanging an IP Address · Easy
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #656
// https://leetcode.cn/problems/defanging-an-ip-address/
// 直接替换
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1108.Defanging%20an%20IP%20Address/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 直接替换
// 题目只要求把每个 `.` 换成 `[.]`，并不需要校验或拆分各段。一次线性替换（或库函数 `replace`）即可，时间与地址长度成正比。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1108.Defanging%20an%20IP%20Address/README.md
namespace method1 {
class Solution {
public:
    string defangIPaddr(string address) {
        for (int i = address.size(); i >= 0; --i) {
            if (address[i] == '.') {
                address.replace(i, 1, "[.]");
            }
        }
        return address;
    }
};
}

// 解法 2 · 正则匹配实现
// 代码使用正则匹配。 完整实现位于本题的 C++ 文件。返回处 `return regex_replace(address, regex("[.]"), "[.]")` 给出了这一版最终取值的位置。
// 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1108.%20Defanging%20an%20IP%20Address
namespace method2 {
class Solution {
 public:
  string defangIPaddr(string address) {
    return regex_replace(address, regex("[.]"), "[.]");
  }
};
}

using Solution = method1::Solution;
