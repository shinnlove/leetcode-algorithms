// LeetCode 1106 · 解析布尔表达式 / Parsing A Boolean Expression · Hard
// 配套笔记  ../LT_1106_栈与队列_解析布尔表达式.md
// 手算样例 1（参数列表 → 参考结果）  ["&(|(f))"] → false
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #918
// https://leetcode.cn/problems/parsing-a-boolean-expression/
// 栈、DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1106.Parsing%20A%20Boolean%20Expression/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1106.%20Parsing%20A%20Boolean%20Expression
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 栈
// 表达式含嵌套的 `!`、`&`、`|`，递归下降需要处理括号配对与逗号。从左到右扫描时，把 `t`、`f` 与算子压栈，遇 `)` 则弹出到算子，并按弹出的真假个数归约出新的 `t` 或 `f` 再入栈，相当于按括号层次求值。 逗号只作分隔，不必入栈。扫完后栈中只剩一个字符，即为整个表达式的值。 对于这种表达式解析问题，我们可以使用栈来辅助解决。 从左到右遍历表达式 `expression`，对于遍历到的每个字符 $c$： - 如果 $c$ 是 `"tf!&|"` 中的一个，我们直接将其入栈； - 如果 $c$ 是右括号 `')'`，我们将栈中元素依次出栈，直到遇到操作符 `'!'` 或 `'&'` 或 `'|'`。过程中我们用变量 $t$ 和 $f$ 记录出栈字符中 `'t'` 和 `'f'` 的个数。最后根据出栈字符的个数和操作符计算得到新的字符 `'t'` 或 `'f'`，并将其入栈。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是表达式 expression 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1106.Parsing%20A%20Boolean%20Expression/README.md
namespace method1 {
class Solution {
public:
    bool parseBoolExpr(string expression) {
        stack<char> stk;
        for (char c : expression) {
            if (c != '(' && c != ')' && c != ',')
                stk.push(c);
            else if (c == ')') {
                int t = 0, f = 0;
                while (stk.top() == 't' || stk.top() == 'f') {
                    t += stk.top() == 't';
                    f += stk.top() == 'f';
                    stk.pop();
                }
                char op = stk.top();
                stk.pop();
                if (op == '!') c = f ? 't' : 'f';
                if (op == '&') c = f ? 'f' : 't';
                if (op == '|') c = t ? 't' : 'f';
                stk.push(c);
            }
        }
        return stk.top() == 't';
    }
};
}

// 解法 2 · DFS
// 顺序解析令牌 O(n) 时间，显式或递归栈 O(括号嵌套深度)，保守上界 O(n)。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1106.%20Parsing%20A%20Boolean%20Expression
namespace method2 {
class Solution {
 public:
  bool parseBoolExpr(string expression) {
    int i = 0;
    return parse(expression, i);
  }

 private:
  bool parse(const string& exp, int& i) {
    if (exp[i] == 't') {
      ++i;
      return true;
    }
    if (exp[i] == 'f') {
      ++i;
      return false;
    }
    if (exp[i] == '!') {
      i += 2;
      bool ans = !parse(exp, i);
      ++i;
      return ans;
    }

    bool isAnd = exp[i] == '&';
    bool ans = isAnd;
    i += 2;
    while (exp[i] != ')') {
      bool parsed = parse(exp, i);
      if (isAnd)
        ans &= parsed;
      else
        ans |= parsed;
      if (exp[i] == ',')
        ++i;
    }
    ++i;
    return ans;
  }
};
}

using Solution = method1::Solution;
