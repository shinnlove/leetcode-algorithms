// LeetCode 1404 · 将二进制表示减到 1 的步骤数 / Number of Steps to Reduce a Number in Binary Representation to One · Medium
// 配套笔记  ../LT_1404_位运算_将二进制表示减到_1_的步骤数.md
// 手算样例 1（参数列表 → 参考结果）  ["1101"] → 6
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #971
// https://leetcode.cn/problems/number-of-steps-to-reduce-a-number-in-binary-representation-to-one/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1404.Number%20of%20Steps%20to%20Reduce%20a%20Number%20in%20Binary%20Representation%20to%20One/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 按题意反复对整数做「奇数加一、偶数右移」， $s$ 最长 $500$，若每次在二进制串上做加法并处理进位，最坏每次加一可能扫过整串。 从最低位向前看：当前位为 $0$ 时只需一次右移；为 $1$ 时先加一变成偶数再右移，加一产生的进位会向高位传播。因此不必改写字符串，用布尔 $carry$ 记录尚未消化的加一即可。 自右向左扫描 $s[1:]$（最高位单独处理），遇 $1$ 则步数加二并置位进位，遇 $0$ 则步数加一。扫描结束后若进位仍在，最高位还需再计一步。 我们模拟操作 $1$ 和 $2$，同时维护一个进位 $carry$ 来表示当前是否有进位，初始时 $carry = false$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1404.Number%20of%20Steps%20to%20Reduce%20a%20Number%20in%20Binary%20Representation%20to%20One/README.md
namespace method1 {
class Solution {
public:
    int numSteps(string s) {
        int ans = 0;
        bool carry = false;
        for (int i = s.size() - 1; i; --i) {
            char c = s[i];
            if (carry) {
                if (c == '0') {
                    c = '1';
                    carry = false;
                } else
                    c = '0';
            }
            if (c == '1') {
                ++ans;
                carry = true;
            }
            ++ans;
        }
        if (carry) ++ans;
        return ans;
    }
};
}

// 解法 2 · 修改二进制字符串
// 既然是个二进制字符串，那么可以从最后一位就知道当前的数字是偶数还是奇数。然后根据规则对这个二进制字符串进行操作就好了。类似于字符串表示的数字进行加法。 稍微有点难度的就是二进制进行加一的操作，需要一个进位 carry 表示是否有进位。carry 默认是 1，表示要对当前的二进制字符串加 1. C++代码如下：
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/1400-1499/1404.%20Number%20of%20Steps%20to%20Reduce%20a%20Number%20in%20Binary%20Representation%20to%20One%20%E5%B0%86%E4%BA%8C%E8%BF%9B%E5%88%B6%E8%A1%A8%E7%A4%BA%E5%87%8F%E5%88%B0%201%20%E7%9A%84%E6%AD%A5%E9%AA%A4%E6%95%B0.md
namespace method2 {
class Solution {
public:
    int numSteps(string s) {
        int step = 0;
        while (s != "1") {
            int len = s.size();
            if (s[len - 1] == '1') {
                addOne(s);
            } else {
                s = s.substr(0, len - 1);
            }
            step ++;
        }
        return step;
    }
    void addOne(string& s) {
        int N = s.size();
        int carry = 1;
        for (int i = N - 1; i >= 0; --i) {
            if (s[i] == '1') {
                if (carry == 1) {
                    s[i] = '0';
                    carry = 1;
                }
            } else {
                if (carry == 1) {
                    s[i] = '1';
                    carry = 0;
                }
            }
        }
        if (carry == 1) {
            s = "1" + s;
        }
    }
};
}

using Solution = method1::Solution;
