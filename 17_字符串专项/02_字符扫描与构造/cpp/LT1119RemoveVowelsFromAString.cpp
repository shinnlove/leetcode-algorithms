// LeetCode 1119 · 删去字符串中的元音 / Remove Vowels from a String · Easy
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1952
// https://leetcode.cn/problems/remove-vowels-from-a-string/
// 模拟、哈希集合、双指针 (In-Place)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1119.Remove%20Vowels%20from%20a%20String/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-vowels-from-a-string.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 过滤元音是逐字符判定，一次扫描并跳过 `aeiou` 即可拼出结果。多次调用替换函数会重复遍历，没有必要。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1119.Remove%20Vowels%20from%20a%20String/README.md
namespace method1 {
class Solution {
public:
    string removeVowels(string s) {
        string ans;
        for (char& c : s) {
            if (!(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')) {
                ans += c;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希集合
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间: O(n) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-vowels-from-a-string.md
namespace method2 {
class Solution {
public:
    string removeVowels(string s) {
        unordered_set<char> vowels = {'a', 'e', 'i', 'o', 'u'};
        string res;
        for (char c : s) {
            if (!vowels.count(c)) {
                res += c;
            }
        }
        return res;
    }
};
}

// 解法 3 · 双指针 (In-Place)
// 完整实现位于本题的 C++ 文件。返回处 `return s` 给出了这一版最终取值的位置。
// 时间: O(n) 空间: O(n) for the character array.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-vowels-from-a-string.md
namespace method3 {
class Solution {
public:
    string removeVowels(string s) {
        int j = 0;
        for (int i = 0; i < s.size(); i++) {
            if (string("aeiou").find(s[i]) == string::npos) {
                s[j++] = s[i];
            }
        }
        s.resize(j);
        return s;
    }
};
}

using Solution = method1::Solution;
