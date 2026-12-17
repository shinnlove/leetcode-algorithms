package com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 386 · 字典序排数 / Lexicographical Numbers · Medium
 * 配套笔记  ../LT_0386_Trie与字典检索_字典序排数.md
 * 手算样例 1（参数列表 → 参考结果）  [13] → [1,10,11,12,13,2,3,4,5,6,7,8,9]
 * 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
 * 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #740
 * https://leetcode.cn/problems/lexicographical-numbers/
 * 迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0386.Lexicographical%20Numbers/README.md
 */
public class LT0386LexicographicalNumbers {
    public List<Integer> lexicalOrder(int n) {
        return new Method1.Solution().lexicalOrder(n);
    }

    /**
     * 解法 1 · 迭代
     * 输出 $[1,n]$ 的字典序。排序全部数字为 $O(n log n log n)$。十叉树上前序遍历即字典序。 从 $1$ 出发：能乘 $10$ 则深入下一层；否则若个位为 $9$ 或 $v+1>n$ 则回退，再加一到兄弟。迭代 $n$ 次恰好枚举每个数一次。 我们首先定义一个变量 $v$，初始时 $v = 1$。然后我们从 $1$ 开始迭代，每次迭代都将 $v$ 添加到答案数组中。然后，如果 $v × 10 ≤ n$，我们将 $v$ 更新为 $v × 10$；否则，如果 $v \bmod 10 = 9$ 或者 $v + 1 > n$，我们就循环将 $v$ 除以 $10$。循环结束后，我们将 $v$ 加一。继续迭代，直到我们添加了 $n$ 个数到答案数组中。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是给定的整数 n。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0386.Lexicographical%20Numbers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> lexicalOrder(int n) {
                // 输出 [1,n] 的字典序。排序全部数字为 O(n \log n \log n)。十叉树上前序遍历即字典序。 从 1 出发：能乘 10 则深入下一层；否则若个位为 9 或 v+1>n 则回退，再加一到兄弟。迭代 n 次恰好枚举每个数一次。
                List<Integer> ans = new ArrayList<>(n);
                int v = 1;
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,10] → [1,10,11] → [1,10,11,12]。
                    ans.add(v);
                    if (v * 10 <= n) {
                        v *= 10;
                    } else {
                        while (v % 10 == 9 || v + 1 > n) {
                            v /= 10;
                        }
                        ++v;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归
     * 以 dfs(lst, n, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0301_0400/s0386_lexicographical_numbers/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> lexicalOrder(int n) {
                List<Integer> lst = new ArrayList<>();
                dfs(lst, n, 0);
                return lst;
            }

            private void dfs(List<Integer> lst, int n, int num) {
                for (int i = 0; i <= 9; i++) {
                    // 样例 1 中，观察本行执行后 cur 的变化（节选）  0 → 1 → 10 → 100。
                    int cur = 10 * num + i;
                    // get rid of 0
                    if (cur == 0) {
                        continue;
                    }
                    // when larger than n, return to the previous level
                    if (cur > n) {
                        return;
                    }
                    lst.add(cur);
                    dfs(lst, n, cur);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(386, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":386,\"name\":\"lexicalOrder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[13],\"expected\":[1,10,11,12,13,2,3,4,5,6,7,8,9]},{\"inputs\":[2],\"expected\":[1,2]}]}";
}
