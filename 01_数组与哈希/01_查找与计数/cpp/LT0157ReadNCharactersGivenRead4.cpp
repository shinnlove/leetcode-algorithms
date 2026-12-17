// LeetCode 157 · 用 Read4 读取 N 个字符 / Read N Characters Given Read4 · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #1394
// https://leetcode.cn/problems/read-n-characters-given-read4/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0157.Read%20N%20Characters%20Given%20Read4/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 只能通过 $read4$ 读文件，且本题 $read$ 只调用一次。需要的字符数可能不是 $4$ 的倍数，最后一次还可能不足 $4$ 个。循环调用 $read4$ 写入临时缓冲，再拷到目标，凑满 $n$ 或读到文件末尾即停。
// 时间复杂度 O(n)。其中 n 为要读取的字符数目。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0157.Read%20N%20Characters%20Given%20Read4/README.md
namespace method1 {
/**
 * The read4 API is defined in the parent class Reader4.
 *     int read4(char *buf4);
 */

class Solution {
public:
    /**
     * @param buf Destination buffer
     * @param n   Number of characters to read
     * @return    The number of actual characters read
     */
    int read(char* buf, int n) {
        char buf4[4];
        int i = 0, v = 5;
        while (v >= 4) {
            v = read4(buf4);
            for (int j = 0; j < v; ++j) {
                buf[i++] = buf4[j];
                if (i >= n) {
                    return n;
                }
            }
        }
        return i;
    }
};
}


using Solution = method1::Solution;
