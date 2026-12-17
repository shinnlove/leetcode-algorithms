// LeetCode 32 · 最长有效括号 / Longest Valid Parentheses · Hard
// 配套笔记  ../LT_0032_栈与队列_最长有效括号.md
// 求最长合法连续段，需要边界下标。
// 手算样例 1（参数列表 → 参考结果）  ["(()"] → 2
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #104
// https://leetcode.cn/problems/longest-valid-parentheses/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0032.Longest%20Valid%20Parentheses/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 枚举每个子串再用栈判定是否有效，时间复杂度为 $O(n^2)$ 乃至 $O(n^3)$。 $n ≤ 3 × 10^4$，无法通过。 大量子串互相重叠：以某一位置结尾的最长有效括号，可以由更短的有效段拼接得到。因此可以按结尾位置递推。 有效括号串只能以右括号结尾。若 $s[i-1]$ 与前一位配成一对，长度即为再往前那段加上 $2$；若前一位也是右括号，则先跨过已经配好的一段，再判断这段之前是否还能配上一个左括号。我们可以定义 $f[i]$ 为以 $s[i-1]$ 结尾的最长有效长度，按上述两种配对方式转移，答案取 $max f[i]$。 我们定义 $f[i]$ 表示以 $s[i-1]$ 结尾的最长有效括号的长度，那么答案就是 $max\limits_{i=1}^n f[i]$。 - 如果 $s[i-1]$ 是左括号，那么以 $s[i-1]$ 结尾的最长有效括号的长度一定为 $0$，因此 $f[i] = 0$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0032.Longest%20Valid%20Parentheses/README.md
namespace method1 {
class Solution {
public:
    int longestValidParentheses(string s) {
        int n = s.size();
        int f[n + 1];
        memset(f, 0, sizeof(f));
        for (int i = 2; i <= n; ++i) {
            if (s[i - 1] == ')') {
                if (s[i - 2] == '(') {
                    f[i] = f[i - 2] + 2;
                } else {
                    int j = i - f[i - 1] - 1;
                    if (j && s[j - 1] == '(') {
                        f[i] = f[i - 1] + 2 + f[j - 1];
                    }
                }
            }
        }
        return *max_element(f, f + n + 1);
    }
};
}

// 解法 2 · 显式栈实现
// - 时间复杂度：$O(n)$，其中 $n$ 是 $s$ 的长度。 - 空间复杂度：$O(n)$。 既然栈中保存的是未配对的下标，那么从栈顶加一的位置到 $i$，就是已配对的连续括号，长度为 $i$ 减去栈顶，更新答案的最大值。 特殊情况： 1. 例如 $s = )()$，其中 $s[0]$ 是永远无法配对的右括号。把这种括号的下标入栈，从而保证「栈顶加一」是有效括号的左端点。 2. 如果栈为空呢？此时有效括号的左端点是 $0$。我们可以在一开始，往栈中添加一个 $-1$，这样可以兼容「栈顶加一」是有效括号的左端点，从而简化代码逻辑。
// ## 优化：O(1) 空间复杂度
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/32.md
namespace method2 {
class Solution {
public:
    int longestValidParentheses(string s) {
        stack<int> st; // 未配对括号的下标
        st.push(-1); // 栈底元素表示永远无法配对的括号下标
        int ans = 0;

        for (int i = 0; i < s.size(); i++) {
            if (s[i] == '(') {
                st.push(i); // 保存左括号的下标
            } else if (st.size() > 1) {
                st.pop(); // 右括号与栈顶的左括号配对
                ans = max(ans, i - st.top()); // 从 st.top()+1 到 i 都已配对，长为 i - st.top()
            } else { // s[i] 是永远无法配对的右括号
                st.top() = i; // 替换栈底
            }
        }

        return ans;
    }
};
}

// 解法 3 · 递归调用实现
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-valid-parentheses.cpp
namespace method3 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    int longestValidParentheses(string s) {
        return max(length(s.begin(), s.end(), '('), length(s.rbegin(), s.rend(), ')'));
    }

private:
    template<typename T>
    int length(T begin, T end, char c) {
        int len = 0, depth = 0;
        T start = begin;
        for (T it = begin; it != end; ++it) {
            if (*it == c) {
                ++depth;
            } else {
                --depth;
                // 边界自测  令 depth 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (depth < 0) {
                    start = next(it);
                    depth = 0;
                } else {
                    if (depth == 0) {
                        len = max(len, static_cast<int>(distance(start, it)) + 1);
                    }
                }
            }
        }
        return len;
    }
};
}

using Solution = method1::Solution;
