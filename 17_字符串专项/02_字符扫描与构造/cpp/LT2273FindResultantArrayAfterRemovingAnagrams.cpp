// LeetCode 2273 · 移除字母异位词后的结果数组 / Find Resultant Array After Removing Anagrams · Easy
// 配套笔记  ../LT_2273_字符串专项_移除字母异位词后的结果数组.md
// 手算样例 1（参数列表 → 参考结果）  [["abba","baba","bbaa","cd","cd"]] → ["abba","cd"]
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1363
// https://leetcode.cn/problems/find-resultant-array-after-removing-anagrams/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2273.Find%20Resultant%20Array%20After%20Removing%20Anagrams/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 反复删除与前一个词互为字母异位词的词，直到相邻都不是。词数与词长都很小，一次从左到右保留「与答案末尾不是异位词」的词即可，因为删除不影响更早已经合法的相邻对。 先放入 $words[0]$，其后仅当 $check(s,t)$ 判定不是异位词时追加。 $check$ 用计数数组比较，长度不同则一定保留。
// 时间复杂度 O(L)，空间复杂度 O(／\Sigma／)。其中 L 是数组 words 的长度，而 \Sigma 是字符集，这里是小写英文字母，所以 ／\Sigma／ = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2273.Find%20Resultant%20Array%20After%20Removing%20Anagrams/README.md
namespace method1 {
class Solution {
public:
    vector<string> removeAnagrams(vector<string>& words) {
        auto check = [](string& s, string& t) -> bool {
            if (s.size() != t.size()) {
                return true;
            }
            int cnt[26]{};
            for (char& c : s) {
                // cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++cnt[c - 'a'];
            }
            for (char& c : t) {
                if (--cnt[c - 'a'] < 0) {
                    return true;
                }
            }
            return false;
        };

        vector<string> ans = {words[0]};
        for (int i = 1; i < words.size(); ++i) {
            if (check(words[i - 1], words[i])) {
                ans.emplace_back(words[i]);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 时间复杂度：O(nL) 或者 O(nLlog L)，其中 n 是 words 的长度，L≤ 10 是 words[i] 的最大长度。 空间复杂度：O(L)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/293/a/2273.md
namespace method2 {
class Solution {
public:
    vector<string> removeAnagrams(vector<string>& words) {
        string base = "";
        int k = 0;
        for (auto& word : words) {
            string s = word;
            // 直接重排 s 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            ranges::sort(s);
            if (s != base) {
                base = move(s);
                words[k++] = word; // 保留 word
            }
        }
        words.resize(k);
        return words;
    }
};
}

// 解法 3 · 递归调用实现
// 时间 O(\Sigma ／words[i]／)，空间 O(\Sigma ／words[i]／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2273.%20Find%20Resultant%20Array%20After%20Removing%20Anagrams
namespace method3 {
class Solution {
 public:
  vector<string> removeAnagrams(vector<string>& words) {
    vector<string> ans;

    for (int i = 0; i < words.size();) {
      int j = i + 1;
      while (j < words.size() && isAnagram(words[i], words[j]))
        ++j;
      ans.push_back(words[i]);
      i = j;
    }

    return ans;
  }

 private:
  bool isAnagram(const string& a, const string& b) {
    if (a.length() != b.length())
      return false;

    vector<int> count(26);

    for (const char c : a)
      // 1. count 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      ++count[c - 'a'];

    for (const char c : b)
      // 2. count 以 c - 'a' 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
      --count[c - 'a'];

    return ranges::all_of(count, [](const int c) { return c == 0; });
  }
};
}

using Solution = method1::Solution;
