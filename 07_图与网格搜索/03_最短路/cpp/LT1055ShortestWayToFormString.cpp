// LeetCode 1055 · 形成字符串的最短路径 / Shortest Way to Form String · Medium
// 配套笔记  ../LT_1055_图与网格搜索_形成字符串的最短路径.md
// 手算样例 1（参数列表 → 参考结果）  ["abc","abcbc"] → 2
// 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
// 07_图与网格搜索 / 03_最短路 · 全局 #1784
// https://leetcode.cn/problems/shortest-way-to-form-string/
// 双指针、Concatenate until Subsequence、Inverted Index and 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1055.Shortest%20Way%20to%20Form%20String/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-way-to-form-string.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 把 $target$ 拆成最少段，每段都是 $source$ 的子序列。 $m,n≤ 1000$，可对每一段在 $source$ 上走一遍双指针。 从 $target$ 的当前位置 $j$ 出发，在 $source$ 上尽量多匹配；若一轮结束后 $j$ 没有前进，则 $source$ 缺少某个字符，无解。否则段数加一，继续。 直到 $j$ 走到 $n$。
// 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别为字符串 source 和 target 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1055.Shortest%20Way%20to%20Form%20String/README.md
namespace method1 {
class Solution {
public:
    int shortestWay(string source, string target) {
        int m = source.size(), n = target.size();
        int ans = 0, j = 0;
        // 边界自测  令 j 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while (j < n) {
            int i = 0;
            bool ok = false;
            while (i < m && j < n) {
                if (source[i] == target[j]) {
                    ok = true;
                    ++j;
                }
                ++i;
            }
            if (!ok) {
                return -1;
            }
            ++ans;
        }
        return ans;
    }
};
}

// 解法 2 · Concatenate until Subsequence
// The most straightforward approach is to literally concatenate copies of `source` until `target` becomes a subsequence of the concatenated string. We first check if all characters in `target` exist in `source`; if not, it is impossible. Then we keep appending `source` to itself and check after each concatenation whether `target` is now a subsequence. The number of concatenations gives us our answer.
// 时间: O(T^2 · S) 空间: O(TS)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-way-to-form-string.md
namespace method2 {
class Solution {
public:
    int shortestWay(string source, string target) {

        // Boolean array to mark all characters of the source
        bool sourceChars[26] = {false};
        for (char c : source) {
            sourceChars[c - 'a'] = true;
        }

        // Check if all characters of the target are present in the source
        // If any character is not present, return -1
        for (char c : target) {
            if (!sourceChars[c - 'a']) {
                return -1;
            }
        }

        // Concatenate source until the target is a subsequence of the concatenated string
        string concatenatedSource = source;
        int count = 1;
        while (!isSubsequence(target, concatenatedSource)) {
            concatenatedSource += source;
            count++;
        }

        // Number of concatenations done
        return count;
    }

    // To check if toCheck is a subsequence of inString
    bool isSubsequence(string toCheck, string inString) {
        int i = 0, j = 0;
        while (i < toCheck.length() && j < inString.length()) {
            if (toCheck[i] == inString[j]) {
                i++;
            }
            j++;
        }

        return i == toCheck.length();
    }
};
}

// 解法 3 · Inverted Index and 二分查找
// The two-pointer approach scans through `source` linearly for each character in `target`, which can be slow. We can speed this up by precomputing the positions of each character in `source`. For any character we need to find, we use binary search to quickly locate the next occurrence at or after our current position. If no such occurrence exists, we wrap to the beginning of `source` and start a new subsequence.
// 时间: O(S + T log(S)) 空间: O(S)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-way-to-form-string.md
namespace method3 {
class Solution {
public:
    int shortestWay(string source, string target) {

        // Array to store the vector of charToIndices of each character in source
        vector < int > charToIndices[26];
        for (int i = 0; i < source.size(); i++) {
            charToIndices[source[i] - 'a'].push_back(i);
        }

        // The current index in source
        int sourceIterator = 0;

        // Number of times we have to iterate through source to get target
        int count = 1;

        // Find all characters of target in source
        for (int i = 0; i < target.size(); i++) {

            // If the character is not present in source, return -1
            if (charToIndices[target[i] - 'a'].size() == 0) {
                return -1;
            }

            // Binary search to find the index of the character in source next to the source iterator
            vector < int > indices = charToIndices[target[i] - 'a'];
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int index = lower_bound(indices.begin(), indices.end(), sourceIterator) - indices.begin();

            // If we have reached the end of the list, we need to iterate
            // through source again, hence first index of character in source.
            if (index == indices.size()) {
                count++;
                sourceIterator = indices[0] + 1;
            } else {
                sourceIterator = indices[index] + 1;
            }
        }

        return count;
    }
};
}

using Solution = method1::Solution;
