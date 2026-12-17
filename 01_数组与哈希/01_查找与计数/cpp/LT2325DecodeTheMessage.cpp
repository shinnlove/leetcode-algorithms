// LeetCode 2325 · 解密消息 / Decode the Message · Easy
// 配套笔记  ../LT_2325_数组与哈希_解密消息.md
// 手算样例 1（参数列表 → 参考结果）  ["the quick brown fox jumps over the lazy dog","vkbs bs t suepuv"] → "this is a secret"
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1212
// https://leetcode.cn/problems/decode-the-message/
// 数组或哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2325.Decode%20the%20Message/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数组或哈希表
// 密钥按首次出现的字母依次对应 $a,b,c,\ldots$。 $key$ 与 $message$ 均不超过 $2000$，建表后替换即可。 用哈希表记下每个字母第一次出现时分到的明文，空格保持空格。遍历 $message$ 按表写出译文，避免对每个字符重新扫描密钥。
// 时间复杂度 O(m + n)，空间复杂度 O(C)。其中 m 和 n 分别为 key 和 message 的长度；而 C 为字符集大小。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2325.Decode%20the%20Message/README.md
namespace method1 {
class Solution {
public:
    string decodeMessage(string key, string message) {
        char d[128]{};
        d[' '] = ' ';
        char i = 'a';
        for (char& c : key) {
            if (!d[c]) {
                d[c] = i++;
            }
        }
        for (char& c : message) {
            c = d[c];
        }
        return message;
    }
};
}

using Solution = method1::Solution;
