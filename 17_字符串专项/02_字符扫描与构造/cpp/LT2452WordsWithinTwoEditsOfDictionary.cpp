// LeetCode 2452 · 距离字典两次编辑以内的单词 / Words Within Two Edits of Dictionary · Medium
// 配套笔记  ../LT_2452_字符串专项_距离字典两次编辑以内的单词.md
// 手算样例 1（参数列表 → 参考结果）  [["word","note","ants","wood"],["wood","joke","moat"]] → ["word","note","wood"]
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #622
// https://leetcode.cn/problems/words-within-two-edits-of-dictionary/
// 暴力枚举、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2452.Words%20Within%20Two%20Edits%20of%20Dictionary/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2452.%20Words%20Within%20Two%20Edits%20of%20Dictionary
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 暴力枚举
// 两组各至多 $100$、单词长至多 $100$，对每个查询扫描词典，统计对应位置不等的个数，小于 $3$ 即合法。找到一个匹配即可收入答案并跳出。 我们直接遍历数组 $queries$ 中的每个单词 $s$，再遍历数组 $dictionary$ 中的每个单词 $t$，如果存在一个单词 $t$ 与 $s$ 的编辑距离小于 $3$，则将 $s$ 加入答案数组中，然后退出内层循环的遍历。如果不存在这样的单词 $t$，则继续遍历下一个单词 $s$。
// 时间复杂度 O(mnl)。其中 m 和 n 分别是数组 queries 和 dictionary 的长度，而 l 是单词的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2452.Words%20Within%20Two%20Edits%20of%20Dictionary/README.md
namespace method1 {
class Solution {
public:
    vector<string> twoEditWords(vector<string>& queries, vector<string>& dictionary) {
        vector<string> ans;
        for (auto& s : queries) {
            for (auto& t : dictionary) {
                int cnt = 0;
                for (int i = 0; i < s.size(); ++i) {
                    cnt += s[i] != t[i];
                }
                // 边界自测  令 cnt 恰好等于 3，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (cnt < 3) {
                    ans.emplace_back(s);
                    break;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(q · ／dictionary／／dictionary[i]／)，空间 O(q)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2452.%20Words%20Within%20Two%20Edits%20of%20Dictionary
namespace method2 {
class Solution {
 public:
  vector<string> twoEditWords(vector<string>& queries,
                              vector<string>& dictionary) {
    vector<string> ans;

    for (const string& query : queries)
      for (const string& word : dictionary)
        if (inner_product(query.begin(), query.end(), word.begin(), 0, plus<>(),
                          not_equal_to<char>()) < 3) {
          ans.push_back(query);
          break;
        }

    return ans;
  }
};
}

// 解法 3 · hash
// 时间 O(25 * l * (n + q))，空间 O(25 * l * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/words-within-two-edits-of-dictionary.cpp
namespace method3 {
// Time:  O(25 * l * (n + q))
// Space: O(25 * l * n)

// hash
class Solution {
public:
    vector<string> twoEditWords(vector<string>& queries, vector<string>& dictionary) {
        static const uint64_t MOD = (1ull << 64) - 59;  // largest 64-bit prime
        static const uint64_t BASE = 113;
        vector<uint64_t> POW = {1};
        const auto& add = [](uint64_t a, uint64_t b) {
            if (MOD - a <= b) {
                b -= MOD;  // relied on unsigned integer overflow in order to give the expected results
            }
            return a + b;
        };
        const auto& sub = [&](uint64_t a, uint64_t b) {
            return add(a, MOD - b);
        };
        const auto& mult = [&](uint64_t a, uint64_t b)  { 
            uint64_t result = 0;
            // 边界自测  令 a 恰好等于 b，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (a < b) {
                swap(a, b);
            }
            while (b > 0)  { 
                if (b % 2 == 1) {
                    result = add(result, a);
                }
                a = add(a, a);
                b /= 2; 
            } 
            return result;
        };
        const auto& pow = [&](int i) {
            while (!(i < size(POW))) {
                POW.emplace_back(mult(POW.back(), BASE));
            }
            return POW[i];
        };
    
        unordered_set<uint64_t> lookup;
        for (const auto& w : dictionary) {
            uint64_t h = 0;
            for (int i = 0; i < size(w); ++i) {
                h = add(h, mult(sub(w[i], 'a'), pow(i)));
            }
            for (int i = 0; i < size(w); ++i) {
                for (char x = 'a'; x <= 'z'; ++x) {
                    if (x == w[i]) {
                        continue;
                    }
                    lookup.emplace(add(h, mult(sub(x, w[i]), pow(i))));
                }
            }
        }
        vector<string> result;
        for (const auto& w : queries) {
            uint64_t h = 0;
            for (int i = 0; i < size(w); ++i) {
                h = add(h, mult(sub(w[i], 'a'), pow(i)));
            }
            for (int i = 0; i < size(w); ++i) {
                char x = 'a';
                for (; x <= 'z'; ++x) {
                    if (x == w[i]) {
                        continue;
                    }
                    if (lookup.count(add(h, mult(sub(x, w[i]), pow(i))))) {
                        break;
                    }
                }
                if (x <= 'z') {
                    result.emplace_back(w);
                    break;
                }
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
