// LeetCode 345 · 反转字符串中的元音字母 / Reverse Vowels of a String · Easy
// 配套笔记  ../LT_0345_双指针_反转字符串中的元音字母.md
// 仅交换两端元音。
// 手算样例 1（参数列表 → 参考结果）  ["IceCreAm"] → "AceCreIm"
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #155
// https://leetcode.cn/problems/reverse-vowels-of-a-string/
// 双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0345.Reverse%20Vowels%20of%20a%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 只反转元音，辅音位置不动。抽出元音再写回需额外数组。与反转整串相同，但只在元音上交换。 两端指针跳过非元音，相遇前交换，再继续收缩。元音集合用字符串（或集合）判定大小写。 我们可以用两个指针 $i$ 和 $j$，初始时分别指向字符串的首尾。 每次循环判断 $i$ 指向的字符是否是元音字母，如果不是则向后移动 $i$；同理，判断 $j$ 指向的字符是否是元音字母，如果不是则向前移动 $j$。如果此时 $i \lt j$，那么 $i$ 和 $j$ 指向的字符都是元音字母，交换这两个字符。然后向后移动 $i$，向前移动 $j$。继续上述操作，直到 $i ≥ j$。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
// 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 \Sigma 是字符集的大小。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0345.Reverse%20Vowels%20of%20a%20String/README.md
namespace method1 {
class Solution {
public:
    string reverseVowels(string s) {
        bool vowels[128];
        memset(vowels, false, sizeof(vowels));
        for (char c : "aeiouAEIOU") {
            vowels[c] = true;
        }
        // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
        int i = 0, j = s.size() - 1;
        while (i < j) {
            while (i < j && !vowels[s[i]]) {
                ++i;
            }
            while (i < j && !vowels[s[j]]) {
                --j;
            }
            if (i < j) {
                swap(s[i++], s[j--]);
            }
        }
        return s;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/345.%20Reverse%20Vowels%20of%20a%20String
namespace method2 {
class Solution {
 public:
  string reverseVowels(string s) {
    int l = 0;
    // r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
    int r = s.length() - 1;

    while (l < r) {
      while (l < r && !isVowel(s[l]))
        ++l;
      while (l < r && !isVowel(s[r]))
        --r;
      swap(s[l++], s[r--]);
    }

    return s;
  }

 private:
  bool isVowel(char c) {
    static constexpr string_view kVowels = "aeiouAEIOU";
    return kVowels.find(c) != string_view::npos;
  }
};
}

using Solution = method1::Solution;
