package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 1106 · 解析布尔表达式 / Parsing A Boolean Expression · Hard
 * 配套笔记  ../LT_1106_栈与队列_解析布尔表达式.md
 * 手算样例 1（参数列表 → 参考结果）  ["&(|(f))"] → false
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #918
 * https://leetcode.cn/problems/parsing-a-boolean-expression/
 * 栈、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1106.Parsing%20A%20Boolean%20Expression/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1106.%20Parsing%20A%20Boolean%20Expression
 */
public class LT1106ParsingABooleanExpression {
    public boolean parseBoolExpr(String expression) {
        return new Method1.Solution().parseBoolExpr(expression);
    }

    public boolean parseBoolExprV2(String expression) {
        return new Method2.Solution().parseBoolExpr(expression);
    }

    /**
     * 解法 1 · 栈
     * 表达式含嵌套的 `!`、`&`、`|`，递归下降需要处理括号配对与逗号。从左到右扫描时，把 `t`、`f` 与算子压栈，遇 `)` 则弹出到算子，并按弹出的真假个数归约出新的 `t` 或 `f` 再入栈，相当于按括号层次求值。 逗号只作分隔，不必入栈。扫完后栈中只剩一个字符，即为整个表达式的值。 对于这种表达式解析问题，我们可以使用栈来辅助解决。 从左到右遍历表达式 `expression`，对于遍历到的每个字符 $c$： - 如果 $c$ 是 `"tf!&|"` 中的一个，我们直接将其入栈； - 如果 $c$ 是右括号 `')'`，我们将栈中元素依次出栈，直到遇到操作符 `'!'` 或 `'&'` 或 `'|'`。过程中我们用变量 $t$ 和 $f$ 记录出栈字符中 `'t'` 和 `'f'` 的个数。最后根据出栈字符的个数和操作符计算得到新的字符 `'t'` 或 `'f'`，并将其入栈。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是表达式 expression 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1106.Parsing%20A%20Boolean%20Expression/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean parseBoolExpr(String expression) {
                // 表达式含嵌套的 !、&、|，递归下降需要处理括号配对与逗号。从左到右扫描时，把 t、f 与算子压栈，遇 ) 则弹出到算子，并按弹出的真假个数归约出新的 t 或 f 再入栈，相当于按括号层次求值。 逗号只作分隔，不必入栈。扫完后栈中只剩一个字符，即为整个表达式的值。
                Deque<Character> stk = new ArrayDeque<>();
                for (char c : expression.toCharArray()) {
                    if (c != '(' && c != ')' && c != ',') {
                        // 样例 1 中，观察本行执行后 stk 的变化（节选）  [&] → [|,&] → [f,|,&]。
                        stk.push(c);
                    } else if (c == ')') {
                        int t = 0, f = 0;
                        while (stk.peek() == 't' || stk.peek() == 'f') {
                            t += stk.peek() == 't' ? 1 : 0;
                            f += stk.peek() == 'f' ? 1 : 0;
                            stk.pop();
                        }
                        char op = stk.pop();
                        c = 'f';
                        if ((op == '!' && f > 0) || (op == '&' && f == 0) || (op == '|' && t > 0)) {
                            c = 't';
                        }
                        stk.push(c);
                    }
                }
                return stk.peek() == 't';
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 以 dfs(expression, left, i - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 顺序解析令牌 O(n) 时间，显式或递归栈 O(括号嵌套深度)，保守上界 O(n)。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1106.%20Parsing%20A%20Boolean%20Expression
     */
    public static class Method2 {
        public static class Solution {
          public boolean parseBoolExpr(String expression) {
            return dfs(expression, 0, expression.length() - 1);
          }

          private boolean dfs(final String expression, int s, int e) {
            if (s == e)
              return expression.charAt(s) == 't';

            List<Boolean> exps = new ArrayList<>();
            int layer = 0;
            int left = 0;
            char op = ' ';

            for (int i = s; i <= e; ++i) {
              char c = expression.charAt(i);
              if (layer == 0 && (c == '!' || c == '&' || c == '|'))
                op = c;
              else if (c == '(' && ++layer == 1)
                left = i + 1;
              else if (c == ')' && --layer == 0)
                exps.add(dfs(expression, left, i - 1));
              else if (c == ',' && layer == 1) {
                exps.add(dfs(expression, left, i - 1));
                left = i + 1;
              }
            }

            if (op == '&') {
              boolean ans = true;
              for (boolean exp : exps)
                ans &= exp;
              return ans;
            }

            if (op == '|') {
              boolean ans = false;
              for (boolean exp : exps)
                ans |= exp;
              return ans;
            }

            return !exps.get(0);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1106, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1106,\"name\":\"parseBoolExpr\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"&(|(f))\"],\"expected\":false},{\"inputs\":[\"|(f,f,f,t)\"],\"expected\":true},{\"inputs\":[\"!(&(f,t))\"],\"expected\":true}]}";
}
