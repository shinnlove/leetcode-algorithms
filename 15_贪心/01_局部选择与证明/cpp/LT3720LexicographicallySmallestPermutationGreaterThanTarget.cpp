// LeetCode 3720 · 大于目标字符串的最小字典序排列 / Lexicographically Smallest Permutation Greater Than Target · Medium
// 配套笔记  ../LT_3720_贪心_大于目标字符串的最小字典序排列.md
// 手算样例 1（参数列表 → 参考结果）  ["abc","bba"] → "bca"
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1020
// https://leetcode.cn/problems/lexicographically-smallest-permutation-greater-than-target/
// 匹配前缀后选择最小较大字符、优化前
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-permutation-greater-than-target.cpp
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/472/c/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 匹配前缀后选择最小较大字符
// 严格大于 $target$ 的排列形如「公共前缀 + 更大字母 + 剩余升序」，公共前缀越长字典序越小。先尽量匹配 $target$ 得到最长前缀，再从该处回退，在分歧位换上仍有剩余的最小更大字母。 答案要严格大于 $target$，那么它一定形如：与 $target$ 的某个前缀完全相同，在紧接着的位置放一个比 $target$ 对应字符更大的字符，剩下的字符按升序排列。并且公共前缀越长，得到的排列越小，因此我们希望公共前缀尽可能长。 我们先用 $cnt$ 统计字符串 $s$ 中每个字符的出现次数，然后从左到右尽可能多地匹配 $target$：只要当前字符还有剩余就取出来接到答案后面，直到某个字符不够用为止，这样得到的就是最长的公共前缀。
// 时间 O(26 * n)，空间 O(26)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-permutation-greater-than-target.cpp
namespace method1 {
// Time:  O(26 * n)
// Space: O(26)

// freq table, greedy
class Solution {
public:
    string lexGreaterPermutation(string s, string target) {
        const auto& nxt = [](auto& cnt, int x) {
            for (int i = (x - 'a') + 1; i < size(cnt); ++i) {
                if (!cnt[i]) {
                    continue;
                }
                return static_cast<char>('a' + i);
            }
            return ' ';
        };

        vector<int> cnt(26);
        for (const auto& x : s) {
            // 1. cnt 以 x - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[x - 'a'];
        }
        vector<int> tmp(cnt);
        int j = -1;
        for (int i = 0; i < size(target); ++i) {
            const auto& y = nxt(tmp, target[i]);
            if (y != ' ') {
                j = i;
            }
            if (!tmp[target[i] - 'a']) {
                break;
            }
            // 2. tmp 以 target[i] - 'a' 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            --tmp[target[i] - 'a'];
        }
        string result;
        if (j == -1) {
            return result;
        }
        for (int i = 0; i < j; ++i) {
            result.push_back(target[i]);
            // 3. cnt 以 target[i] - 'a' 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            --cnt[target[i] - 'a'];
        }
        const auto& y = nxt(cnt, target[j]);
        result.push_back(y);
        --cnt[y - 'a'];
        for (int i = 0; i < size(cnt); ++i) {
            for (; cnt[i]; --cnt[i]) {
                result.push_back('a' + i);
            }
        }
        return result;
    }
};
}

// 解法 2 · 优化前
// 由于字典序要严格大于 $target$，且字典序越小越好，那么变大更靠右的字母是更优的。 倒着枚举变大的位置 $i$，看看能否把 $target[i]$ 变大。这要求： - $s$ 排列后，前缀 $[0,i-1]$ 和 $target$ 的 $[0,i-1]$ 相等，也就是要有足够的字母。把这部分字母从 $s$ 中消耗掉。 - 消耗之后，在 $[target[i]+1,z]$ 中，必须存在剩余可以用的字母。 - 如果存在，那么可以把 $target[i]$ 变大。 - 剩余字母按照从小到大的顺序排在 $target[i]$ 右边。
// 时间复杂度：O(n／\Sigma／)，其中 n 是 s 的长度，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(／\Sigma／)。返回值不计入。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/472/c/README.md
namespace method2 {
class Solution {
public:
    string lexGreaterPermutation(string s, string target) {
        int left[26]{};
        for (int i = 0; i < s.size(); i++) {
            // 1. left 以 s[i] - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            left[s[i] - 'a']++;
            left[target[i] - 'a']--; // 消耗 s 中的一个字母 target[i]
        }

        // 从右往左尝试
        for (int i = s.size() - 1; i >= 0; i--) {
            int b = target[i] - 'a';
            left[b]++; // 撤销消耗

            bool ok = true;
            for (int c : left) {
                if (c < 0) { // [0,i-1] 无法做到全部一样
                    ok = false;
                    break;
                }
            }
            if (!ok) {
                continue;
            }

            // 把 target[i] 增大到 j
            for (int j = b + 1; j < 26; j++) {
                if (left[j] == 0) {
                    continue;
                }

                // 2. left 以 j 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                left[j]--;
                target[i] = 'a' + j;
                target.resize(i + 1);

                for (int k = 0; k < 26; k++) {
                    target += string(left[k], 'a' + k);
                }
                return target;
            }
            // 增大失败，继续枚举
        }
        return "";
    }
};
}

using Solution = method1::Solution;
