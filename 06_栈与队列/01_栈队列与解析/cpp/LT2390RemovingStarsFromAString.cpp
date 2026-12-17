// LeetCode 2390 · 从字符串中移除星号 / Removing Stars From a String · Medium
// 配套笔记  ../LT_2390_栈与队列_从字符串中移除星号.md
// 星号删除最近的有效字符。
// 手算样例 1（参数列表 → 参考结果）  ["leet**cod*e"] → "lecoe"
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #399
// https://leetcode.cn/problems/removing-stars-from-a-string/
// 栈模拟、双指针、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2390.Removing%20Stars%20From%20a%20String/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/removing-stars-from-a-string.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈模拟
// 每个星号删除其左侧最近的非星号。 $n ≤ 10^5$，模拟多次扫描字符串会重复移动。 栈中只保留尚未被删的字母：遇字母入栈，遇星号弹栈。最后拼接即为结果。 我们可以使用栈模拟操作过程。遍历字符串 $s$，如果当前字符不是星号，则将其入栈；如果当前字符是星号，则将栈顶元素出栈。 最后我们将栈中元素拼接成字符串返回即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2390.Removing%20Stars%20From%20a%20String/README.md
namespace method1 {
class Solution {
public:
    string removeStars(string s) {
        string ans;
        for (char c : s) {
            if (c == '*') {
                ans.pop_back();
            } else {
                ans.push_back(c);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 双指针
// We can avoid extra space by using the input array itself. A left pointer `l` tracks where the next valid character should be placed, while a right pointer `r` scans through the string. For stars, we decrement `l` to "undo" the last character. For regular characters, we write them at position `l` and increment `l`. The result is the substring from `0` to `l`.
// 时间: O(n) 空间: O(1) or O(n) depending on the language.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/removing-stars-from-a-string.md
namespace method2 {
class Solution {
public:
    string removeStars(string s) {
        int l = 0;

        for (int r = 0; r < s.size(); r++) {
            if (s[r] == '*') {
                l--;
            } else {
                s[l] = s[r];
                l++;
            }
        }
        return s.substr(0, l);
    }
};
}

// 解法 3 · 枚举所有候选
// Each star removes the closest non-star character to its left. The simplest approach is to simulate this process directly: scan for a star, remove it along with the character before it, then repeat until no more removals are possible. This is straightforward but inefficient because each removal requires rebuilding the string. In the loop, we iterate with index `i` to find each star.
// 时间: O(n ^ 2) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/removing-stars-from-a-string.md
namespace method3 {
class Solution {
public:
    string removeStars(string s) {
        while (true) {
            bool flag = false;
            for (int i = 1; i < s.size(); ++i) {
                if (s[i] == '*' && s[i - 1] != '*') {
                    s = s.substr(0, i - 1) + s.substr(i + 1);
                    flag = true;
                    break;
                }
            }
            if (!flag) {
                break;
            }
        }
        return s;
    }
};
}

using Solution = method1::Solution;
