// LeetCode 3481 · 应用替换 / Apply Substitutions · Medium
// 配套笔记  ../LT_3481_图与网格搜索_应用替换.md
// 手算样例 1（参数列表 → 参考结果）  [[["A","abc"],["B","def"]],"%A%_%B%"] → "abc_def"
// 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
// 07_图与网格搜索 / 02_拓扑排序 · 全局 #1309
// https://leetcode.cn/problems/apply-substitutions/
// 哈希表 + 递归、逐项迭代、memoization
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3481.Apply%20Substitutions/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3481.%20Apply%20Substitutions
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/apply-substitutions.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 递归
// 以 dfs(d[key]) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 占位符 $\%key\%$ 要换成映射值，而值里还可以再套占位符。替换键无环且至多 $10$ 个，递归展开即可。 若只做一层替换，嵌套占位符会留下百分号。先建哈希表，再对当前串找一对 $\%$。 $dfs$ 取出中间的键，先完全展开 $d[key]$，再拼回左右两侧并继续处理右段。题面保证每个占位符都有定义。
// 时间复杂度 O(m + n × L)，空间复杂度 O(m + n × L)。其中 m 为替换映射的长度，而 n 和 L 分别为文本字符串的长度和占位符的平均长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3481.Apply%20Substitutions/README.md
namespace method1 {
class Solution {
public:
    string applySubstitutions(vector<vector<string>>& replacements, string text) {
        unordered_map<string, string> d;
        for (const auto& e : replacements) {
            d[e[0]] = e[1];
        }
        auto dfs = [&](this auto&& dfs, const string& s) -> string {
            size_t i = s.find('%');
            if (i == string::npos) {
                return s;
            }
            size_t j = s.find('%', i + 1);
            if (j == string::npos) {
                return s;
            }
            string key = s.substr(i + 1, j - i - 1);
            string replacement = dfs(d[key]);
            return s.substr(0, i) + replacement + dfs(s.substr(j + 1));
        };
        return dfs(text);
    }
};
}

// 解法 2 · 哈希计数与位运算
// 时间 O(／text／^2)，空间 O(／replacements／ + ／text／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3481.%20Apply%20Substitutions
namespace method2 {
class Solution {
 public:
  string applySubstitutions(vector<vector<string>>& replacements, string text) {
    unordered_map<string, string> replaceMap;

    for (const vector<string>& replacement : replacements) {
      const string& key = replacement[0];
      const string& value = replacement[1];
      replaceMap[key] = value;
    }

    return evaluate(text, replaceMap);
  }

 private:
  // Evaluates the `text` and replaces the placeholders with the values
  // from the `replaceMap` recursively.
  string evaluate(const string& text,
                  const unordered_map<string, string>& replaceMap) {
    string res;
    int i = 0;
    while (i < text.length())
      if (text[i] == '%') {
        const int j = i + 1 + text.substr(i + 1).find('%');
        const string key = text.substr(i + 1, j - i - 1);
        const string value = replaceMap.at(key);
        res += evaluate(value, replaceMap);
        i = j + 1;
      } else {
        // 本轮对 res 的贡献是 text[i++]。手推时保留累加前后的两个值，检查是否多算了一次。
        res += text[i++];
      }
    return res;
  }
};
}

// 解法 3 · memoization
// 时间 O(r * 2^r)，空间 O(r * 2^r)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/apply-substitutions.cpp
namespace method3 {
class Solution {
public:
    string applySubstitutions(vector<vector<string>>& replacements, string text) {
        unordered_map<string, string> lookup, memo;
        const function<string (const string&)> replace = [&](const auto& s) {
            if (!memo.count(s)) {
                string result;
                for (int i = 0; i < size(s); ++i) {
                    if (s[i] != '%') {
                        result.push_back(s[i]);
                        continue;
                    }
                    int j = i + 1;
                    for (; j < size(s); ++j) {
                        if (s[j] == '%') {
                            break;
                        }
                    }
                    result += replace(lookup[s.substr(i + 1, j - (i + 1))]);
                    i = j;
                }
                memo[s] = result;
            }
            return memo[s];
        };

        for (const auto& x : replacements) {
            lookup[x[0]] = x[1];
        }
        return replace(text);
    }
};
}

using Solution = method1::Solution;
