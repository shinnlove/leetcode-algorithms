// LeetCode 2781 · 最长合法子字符串的长度 / Length of the Longest Valid Substring · Hard
// 配套笔记  ../LT_2781_滑动窗口_最长合法子字符串的长度.md
// 手算样例 1（参数列表 → 参考结果）  ["cbaaaabc",["aaa","cb"]] → 4
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1085
// https://leetcode.cn/problems/length-of-the-longest-valid-substring/
// 哈希表 + 双指针、哈希集合、字典树
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2781.Length%20of%20the%20Longest%20Valid%20Substring/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2781.%20Length%20of%20the%20Longest%20Valid%20Substring
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 双指针
// 合法子串不含 $forbidden$ 中的任一串为子串，求最长长度。禁用串长度不超过 $10$，但 $word$ 长达 $10^5$，枚举全部子串不可行。 右端点 $j$ 向右时，只需检查以 $j$ 结尾、长度不超过 $10$ 且仍落在当前左端右侧的后缀是否落在禁用集合中；一旦命中就把左端收到禁串之后。窗口长度的最大值即为答案。
// 时间复杂度 O(n max(／forbidden[i]／^2) + m)，空间复杂度 O(m)。其中 n 和 m 分别表示字符串 word 和 forbidden 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2781.Length%20of%20the%20Longest%20Valid%20Substring/README.md
namespace method1 {
class Solution {
public:
    int longestValidSubstring(string word, vector<string>& forbidden) {
        unordered_set<string> s(forbidden.begin(), forbidden.end());
        int ans = 0, n = word.size();
        for (int i = 0, j = 0; j < n; ++j) {
            for (int k = j; k > max(j - 10, i - 1); --k) {
                if (s.count(word.substr(k, j - k + 1))) {
                    i = k + 1;
                    break;
                }
            }
            // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, j - i + 1);
        }
        return ans;
    }
};
}

// 解法 2 · 哈希集合
// 时间 O(100n) = O(n)，空间 O(／forbidden)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2781.%20Length%20of%20the%20Longest%20Valid%20Substring
namespace method2 {
struct TrieNode {
 public:
  unordered_map<char, shared_ptr<TrieNode>> children;
  bool isWord = false;
};

class Trie {
 public:
  void insert(const string& word) {
    shared_ptr<TrieNode> node = root;
    for (const char c : word) {
      if (node->children[c] == nullptr)
        node->children[c] = make_shared<TrieNode>();
      node = node->children[c];
    }
    node->isWord = true;
  }

  bool search(const string& word, int l, int r) {
    shared_ptr<TrieNode> node = root;
    for (int j = l; j <= r; ++j) {
      const char c = word[j];
      if (node->children[c] == nullptr)
        return false;
      node = node->children[c];
    }
    return node->isWord;
  }

 private:
  shared_ptr<TrieNode> root = make_shared<TrieNode>();
};

class Solution {
 public:
  int longestValidSubstring(string word, vector<string>& forbidden) {
    int ans = 0;
    Trie trie;

    for (const string& s : forbidden)
      trie.insert(s);

    // r is the rightmost index to make word[l..r] a valid substring.
    int r = word.length() - 1;
    for (int l = word.length() - 1; l >= 0; --l) {
      for (int end = l; end < min(l + 10, r + 1); ++end)
        if (trie.search(word, l, end)) {
          r = end - 1;
          break;
        }
      // 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
      ans = max(ans, r - l + 1);
    }

    return ans;
  }
};
}

// 解法 3 · 字典树
// 时间 O(10n) = O(n)，空间 O(／forbidden)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2781.%20Length%20of%20the%20Longest%20Valid%20Substring
namespace method3 {
class Solution {
 public:
  int longestValidSubstring(string word, vector<string>& forbidden) {
    int ans = 0;
    unordered_set<string> forbiddenSet{forbidden.begin(), forbidden.end()};

    // r is the rightmost index to make word[l..r] a valid substring.
    int r = word.length() - 1;
    for (int l = word.length() - 1; l >= 0; --l) {
      for (int end = l; end < min(l + 10, r + 1); ++end)
        if (forbiddenSet.contains(word.substr(l, end - l + 1))) {
          r = end - 1;
          break;
        }
      // 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
      ans = max(ans, r - l + 1);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
