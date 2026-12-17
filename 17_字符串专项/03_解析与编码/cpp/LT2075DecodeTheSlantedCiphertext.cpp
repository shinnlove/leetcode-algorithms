// LeetCode 2075 · 解码斜向换位密码 / Decode the Slanted Ciphertext · Medium
// 配套笔记  ../LT_2075_字符串专项_解码斜向换位密码.md
// 手算样例 1（参数列表 → 参考结果）  ["ch   ie   pr",3] → "cipher"
// 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
// 17_字符串专项 / 03_解析与编码 · 全局 #1444
// https://leetcode.cn/problems/decode-the-slanted-ciphertext/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2075.Decode%20the%20Slanted%20Ciphertext/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 密文按行填入矩阵后再沿对角线读出。已知行数则可还原列数，按对角线模拟即可。 $n ≤ 10^6$，每个字符访问一次。 从每一列顶出发向右下走，追加字符，最后去掉题面保证的尾随空格。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 encodedText 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2075.Decode%20the%20Slanted%20Ciphertext/README.md
namespace method1 {
class Solution {
public:
    string decodeCiphertext(string encodedText, int rows) {
        string ans;
        int cols = encodedText.size() / rows;
        for (int j = 0; j < cols; ++j) {
            for (int x = 0, y = j; x < rows && y < cols; ++x, ++y) {
                ans += encodedText[x * cols + y];
            }
        }
        while (ans.size() && ans.back() == ' ') {
            ans.pop_back();
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
