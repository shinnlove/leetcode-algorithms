// LeetCode 2405 · 子字符串的最优划分 / Optimal Partition of String · Medium
// 配套笔记  ../LT_2405_贪心_子字符串的最优划分.md
// 手算样例 1（参数列表 → 参考结果）  ["abacaba"] → 4
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1219
// https://leetcode.cn/problems/optimal-partition-of-string/
// 贪心、贪心 (哈希集合)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2405.Optimal%20Partition%20of%20String/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/optimal-partition-of-string.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 划分方案随段数指数增长， $n ≤ 10^5$ 无法枚举。题目要求每段字符互异且份数最少，等价于每段尽量长：当前段再纳入某字符会重复时才切开。 小写字母仅 $26$ 个，用一个整数 $mask$ 的各位记录本段已出现字母。遇冲突则份数加一并清空 $mask$，再纳入当前字符。一遍扫描即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2405.Optimal%20Partition%20of%20String/README.md
namespace method1 {
class Solution {
public:
    int partitionString(string s) {
        int ans = 1, mask = 0;
        for (char& c : s) {
            int x = c - 'a';
            if (mask >> x & 1) {
                ++ans;
                mask = 0;
            }
            mask |= 1 << x;
        }
        return ans;
    }
};
}

// 解法 2 · 贪心 (哈希集合)
// To minimize the number of substrings, we want each substring to be as long as possible while containing only unique characters. A greedy approach works perfectly here: extend the current substring until we encounter a duplicate character, then start a new substring. We use a hash set to track characters in the current substring. When we see a character already in the set, we've found a duplicate, so we increment our count a…
// 时间: O(n) 空间: O(1) since we have at most 26 different characters.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/optimal-partition-of-string.md
namespace method2 {
class Solution {
public:
    int partitionString(string s) {
        unordered_set<char> curSet;
        int res = 1;
        for (char c : s) {
            if (curSet.count(c)) {
                res++;
                curSet.clear();
            }
            curSet.insert(c);
        }
        return res;
    }
};
}

// 解法 3 · 贪心 (Array)
// Instead of using a set and clearing it on each partition, we can track the last index where each character appeared. A character causes a conflict only if its last occurrence is within the current partition (at or after the start index). This approach avoids the overhead of clearing the set and uses constant extra space since we only need to track `26` lowercase letters.
// 时间: O(n) 空间: O(1) since we have at most 26 different characters.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/optimal-partition-of-string.md
namespace method3 {
class Solution {
public:
    int partitionString(string s) {
        vector<int> lastIdx(26, -1);
        int res = 1, start = 0;
        for (int i = 0; i < s.size(); i++) {
            int j = s[i] - 'a';
            // 边界自测  令 lastIdx[j] 恰好等于 start，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (lastIdx[j] >= start) {
                start = i;
                res++;
            }
            lastIdx[j] = i;
        }
        return res;
    }
};
}

using Solution = method1::Solution;
