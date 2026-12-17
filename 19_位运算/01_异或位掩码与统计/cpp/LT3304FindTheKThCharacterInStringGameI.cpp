// LeetCode 3304 · 找出第 K 个字符 I / Find the K-th Character in String Game I · Easy
// 配套笔记  ../LT_3304_位运算_找出第_K_个字符_I.md
// 手算样例 1（参数列表 → 参考结果）  [5] → "b"
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #674
// https://leetcode.cn/problems/find-the-k-th-character-in-string-game-i/
// 模拟、位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3304.Find%20the%20K-th%20Character%20in%20String%20Game%20I/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3304.%20Find%20the%20K-th%20Character%20in%20String%20Game%20I
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 每次操作把当前串每位字母后移一位再拼到末尾，长度翻倍。 $k ≤ 500$，直接模拟直到长度不小于 $k$ 即可。 不必真正维护字符串对象：用 $0..25$ 表示相对 $a$ 的偏移，复制时统一加一并对 $26$ 取模。 长度足够后取下标 $k-1$ 对应的字母。 我们可以使用一个数组 $word$ 来存储每次操作后的字符串，当 $word$ 的长度小于 $k$ 时，我们不断地对 $word$ 进行操作。 最后返回 $word[k - 1]$ 即可。
// 时间复杂度 O(k)，空间复杂度 O(k)。其中 k 为输入参数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3304.Find%20the%20K-th%20Character%20in%20String%20Game%20I/README.md
namespace method1 {
class Solution {
public:
    char kthCharacter(int k) {
        vector<int> word;
        word.push_back(0);
        // 边界自测  令 word.size() 恰好等于 k，不会进入循环体。若改变比较符号，最小反例是什么？
        while (word.size() < k) {
            int m = word.size();
            for (int i = 0; i < m; ++i) {
                word.push_back((word[i] + 1) % 26);
            }
        }
        return 'a' + word[k - 1];
    }
};
}

// 解法 2 · 位运算
// 时间 O(log k)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3304.%20Find%20the%20K-th%20Character%20in%20String%20Game%20I
namespace method2 {
class Solution {
 public:
  char kthCharacter(unsigned k) {
    return 'a' + popcount(k - 1);
  }
};
}

using Solution = method1::Solution;
