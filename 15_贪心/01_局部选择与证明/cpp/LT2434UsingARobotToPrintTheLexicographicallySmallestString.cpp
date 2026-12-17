// LeetCode 2434 · 使用机器人打印字典序最小的字符串 / Using a Robot to Print the Lexicographically Smallest String · Medium
// 配套笔记  ../LT_2434_贪心_使用机器人打印字典序最小的字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["zza"] → "azz"
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1109
// https://leetcode.cn/problems/using-a-robot-to-print-the-lexicographically-smallest-string/
// 贪心 + 栈、状态遍历、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2434.Using%20a%20Robot%20to%20Print%20the%20Lexicographically%20Smallest%20String/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/314/c/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/314/c/old.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 栈
// $n ≤ 10^5$，用栈模拟纸带：字符必须先入栈再弹出到答案。字典序最小意味着能弹出时，若栈顶不大于剩余未读的最小字符，就应立刻弹出。 先计数剩余字符，维护尚未出现的最小字母 $mi$。依次入栈，并在栈顶 $≤ mi$ 时持续出栈。
// 时间复杂度 O(n + ／\Sigma／)，空间复杂度 O(n)。其中 n 为字符串 s 的长度，而 ／\Sigma／ 为字符集大小，本题中 ／\Sigma／ = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2434.Using%20a%20Robot%20to%20Print%20the%20Lexicographically%20Smallest%20String/README.md
namespace method1 {
class Solution {
public:
    string robotWithString(string s) {
        int cnt[26] = {0};
        // 1. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        for (char& c : s) ++cnt[c - 'a'];
        char mi = 'a';
        string stk;
        string ans;
        for (char& c : s) {
            // 2. cnt 以 c - 'a' 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            --cnt[c - 'a'];
            while (mi < 'z' && cnt[mi - 'a'] == 0) ++mi;
            stk += c;
            while (!stk.empty() && stk.back() <= mi) {
                // 3. 本轮对 ans 的贡献是 stk.back()。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += stk.back();
                stk.pop_back();
            }
        }
        return ans;
    }
};
}

// 解法 2 · 栈
// 根据题意，$t$ 中字符是先进后出的，是一个栈。 问题相当于从左到右遍历 $s$，在允许用一个辅助栈的前提下，计算能得到的字典序最小的字符串。 看示例 2，$s=bac$： - $s[0]=b$ 入栈，能立刻出栈吗？ - 如果立刻出栈，那么答案的第一个字母是 $b$。 - 如果不出栈，后面遍历到 $a$ 的时候把 $a$ 出栈，那么答案的第一个字母就会是 $a$，字典序更小。 - 因此，如果我们发现后面有更小的字母，那就不出栈。 - $s[1]=a$ 入栈，能立刻出栈吗？ - 如果立刻出栈，那么答案的第一个字母是 $a$。 - 如果不出栈，后面也没有更小的字母了。把 $c$ 入栈再出栈，答案的第一个字母是 $c$，不是最优的。 - 因此，如果我们发现当前字母比剩余字母（后缀 $s[i+1:]$）中的最小值还小，那么就立刻出栈。
// 时间复杂度：O(n)，其中 n 是 s 的长度。每个字母入栈出栈各恰好一次，所以二重循环的时间复杂度是 O(n)。 空间复杂度：O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/314/c/README.md
namespace method2 {
class Solution {
public:
    string robotWithString(string s) {
        int n = s.size();
        // 计算后缀最小值
        vector<char> suf_min(n + 1);
        suf_min[n] = 'z';
        for (int i = n - 1; i >= 0; i--) {
            suf_min[i] = min(suf_min[i + 1], s[i]);
        }

        string ans;
        stack<char> st;
        for (int i = 0; i < n; i++) {
            st.push(s[i]);
            while (!st.empty() && st.top() <= suf_min[i + 1]) {
                // 本轮对 ans 的贡献是 st.top()。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += st.top();
                st.pop();
            }
        }
        return ans;
    }
};
}

// 解法 3 · 哈希计数
// $t$ 是一个栈。 问题相当于从左到右遍历 $s$，在允许用一个辅助栈的前提下，计算能得到的字典序最小的字符串。 贪心地思考，为了让字典序最小，在遍历 $s$ 的过程中，如果栈顶字符 $≤$ 后续字符（未入栈）的最小值，那么应该出栈并加到答案末尾，否则应当继续遍历，取到比栈顶字符小的那个字符，这样才能保证字典序最小。 代码实现时，为了快速判断剩余字符的最小值，我们可以先统计 $s$ 每个字符的出现次数 $cnt$，然后在遍历 $s$ 的过程中更新 $cnt$，这样 $cnt$ 中第一个正数对应的字符就是剩余字符中最小的。
// 时间复杂度：O(n+／\Sigma／)，其中 n 为 s 的长度，／\Sigma／ 为字符集合的大小，本题中字符均为小写字母，所以 ／\Sigma／=26。注意到每个字母只会入栈出栈各一次，且 min 只增不减，因此时间复杂度为 O(n+／\Sigma／)。 空间复杂度：O(n+／\Sigma／)。最坏情况下栈需要 O(n) 的空间。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/314/c/old.md
namespace method3 {
class Solution {
public:
    string robotWithString(string s) {
        string ans;
        int cnt[26]{}, min = 0; // min 表示剩余最小字母
        // 1. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        for (char c : s) ++cnt[c - 'a'];
        stack<char> st;
        for (char c : s) {
            // 2. cnt 以 c - 'a' 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            --cnt[c - 'a'];
            while (min < 25 && cnt[min] == 0) ++min;
            st.push(c);
            while (!st.empty() && st.top() - 'a' <= min) {
                // 3. 本轮对 ans 的贡献是 st.top()。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += st.top();
                st.pop();
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
