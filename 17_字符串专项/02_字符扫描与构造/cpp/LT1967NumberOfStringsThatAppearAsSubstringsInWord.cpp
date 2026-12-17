// LeetCode 1967 · 作为子字符串出现在单词中的字符串数目 / Number of Strings That Appear as Substrings in Word · Easy
// 配套笔记  ../LT_1967_字符串专项_作为子字符串出现在单词中的字符串数目.md
// 手算样例 1（参数列表 → 参考结果）  [["a","abc","bc","d"],"abc"] → 3
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #856
// https://leetcode.cn/problems/number-of-strings-that-appear-as-substrings-in-word/
// 模拟、暴力、AC 自动机
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1967.Number%20of%20Strings%20That%20Appear%20as%20Substrings%20in%20Word/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/254/a/1967.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 模式串与文本都较短，直接判断 $p$ 是否为 $word$ 的子串并计数即可，无需自动机。
// 时间复杂度 O(nm)，空间复杂度 O(1)。其中 n 和 m 分别为 patterns 和 word 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1967.Number%20of%20Strings%20That%20Appear%20as%20Substrings%20in%20Word/README.md
namespace method1 {
class Solution {
public:
    int numOfStrings(vector<string>& patterns, string word) {
        int ans = 0;
        for (auto& p : patterns) {
            ans += word.find(p) != string::npos;
        }
        return ans;
    }
};
}

// 解法 2 · 暴力
// 遍历 $patterns$。如果 $patterns[i]$ 在 $word$ 中，把答案增加一。
// 时间复杂度：O(nL)，其中 n 是 word 的长度，L 是 patterns 中所有字符串的长度之和。 空间复杂度：O(1)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/254/a/1967.md
namespace method2 {
class Solution {
public:
    int numOfStrings(vector<string>& patterns, string word) {
        int ans = 0;
        for (auto& pattern : patterns) {
            if (word.contains(pattern)) {
                ans++;
            }
        }
        return ans;
    }
};
}

// 解法 3 · AC 自动机
// - 时间复杂度：$O(nL)$，其中 $n$ 是 $word$ 的长度，$L$ 是 $patterns$ 中所有字符串的长度之和。 - 空间复杂度：$O(1)$。 原理见 OI Wiki。学习之前推荐先阅读 字典树原理讲解 和 KMP 原理讲解。 ⚠注：本题数据范围小，AC 自动机运行时间比暴力慢。读者可以在 P3808 AC 自动机（简单版） 提交数据范围更大的版本。
// 时间复杂度：O(L／\Sigma／ + n)，其中 n 是 word 的长度，L 是 patterns 中所有字符串的长度之和，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(L／\Sigma／ + n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/254/a/1967.md
namespace method3 {
struct Node {
    Node* son[26]{};
    Node* fail; // 当 node.son[i] 失配时，node.fail.son[i] 即为下一个待匹配节点（等于 root 则表示没有匹配）
    Node* last; // 后缀链接（suffix link），用来快速跳到一定是某个模式串末尾的节点（等于 root 则表示匹配结束）
    int cnt = 0; // node 是 cnt 个模式串的末尾
};

struct AhoCorasick {
    Node* root = new Node();

    // 把模式串 pattern 插入 AC 自动机（代码和字典树一样）
    void put(string& pattern) {
        Node* cur = root;
        for (char ch : pattern) {
            ch -= 'a';
            if (cur->son[ch] == nullptr) {
                cur->son[ch] = new Node();
            }
            cur = cur->son[ch];
        }
        cur->cnt++;
    }

    // BFS，构建 AC 自动机的 fail 和 last，方便快速查询
    void build_fail() {
        root->fail = root->last = root;

        queue<Node*> q;
        for (auto& son : root->son) {
            if (son == nullptr) {
                son = root;
                continue;
            }
            son->fail = son->last = root; // 第一层的 fail 都指向根节点
            q.push(son);
        }

        // BFS
        while (!q.empty()) {
            Node* cur = q.front();
            q.pop();
            for (int i = 0; i < 26; i++) {
                auto& son = cur->son[i];
                if (son == nullptr) {
                    // 把虚拟子节点 cur.son[i] 设置为 cur.fail.son[i]
                    // 方便失配时直接跳到下一个可能匹配的位置（但不一定是某个模式串的末尾）
                    son = cur->fail->son[i];
                    continue;
                }
                son->fail = cur->fail->son[i]; // 计算失配位置
                // 沿着 last 往上走，可以直接跳到一定是某个模式串末尾的节点（如果跳到 root 表示匹配结束）
                son->last = son->fail->cnt ? son->fail : son->fail->last;
                q.push(son);
            }
        }
    }
};

class Solution {
public:
    int numOfStrings(vector<string>& patterns, string word) {
        AhoCorasick ac;
        for (auto& pattern : patterns) {
            ac.put(pattern);
        }
        ac.build_fail();

        Node* cur = ac.root;
        int ans = 0;
        for (char ch : word) {
            cur = cur->son[ch - 'a']; // 如果没有匹配，相当于移动到 fail 的 son[ch-'a']
            // 可能匹配更短的模式串，要继续在 last 链上找
            for (Node* match = cur; match->cnt >= 0; match = match->last) {
                ans += match->cnt;
                match->cnt = -1; // 避免重复统计
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
