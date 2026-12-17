package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 1061 · 按字典序排列最小的等效字符串 / Lexicographically Smallest Equivalent String · Medium
 * 配套笔记  ../LT_1061_图与网格搜索_按字典序排列最小的等效字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["parker","morris","parser"] → "makkek"
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #939
 * https://leetcode.cn/problems/lexicographically-smallest-equivalent-string/
 * 并查集
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1061.Lexicographically%20Smallest%20Equivalent%20String/README.md
 */
public class LT1061LexicographicallySmallestEquivalentString {
    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        return new Method1.Solution().smallestEquivalentString(s1, s2, baseStr);
    }

    /**
     * 解法 1 · 并查集
     * 等价关系可传递，要把 $baseStr$ 每个字符换成其所在等价类的最小字母。 $26$ 个字母用并查集维护连通分量即可。 合并 $s1[i]$ 与 $s2[i]$ 时，总是把较大的根挂到较小的根上，使代表元即字典序最小字符。 最后对 $baseStr$ 每个字符输出其根对应的字母。 我们可以使用并查集来处理等价字符的关系。每个字符可以看作一个节点，等价关系可以看作是连接这些节点的边。通过并查集，我们可以将所有等价的字符归为一类，并且在查询时能够快速找到每个字符的代表元素。我们在进行合并操作时，始终将代表元素设置为字典序最小的字符，这样可以确保最终得到的字符串是按字典序排列的最小等价字符串。
     * 时间复杂度 O((n + m) log ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s1 和 s2 的长度，而 m 是字符串 baseStr 的长度，而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1061.Lexicographically%20Smallest%20Equivalent%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final int[] p = new int[26];

            public String smallestEquivalentString(String s1, String s2, String baseStr) {
                // 等价关系可传递，要把 baseStr 每个字符换成其所在等价类的最小字母。 26 个字母用并查集维护连通分量即可。 合并 s1[i] 与 s2[i] 时，总是把较大的根挂到较小的根上，使代表元即字典序最小字符。 最后对 baseStr 每个字符输出其根对应的字母。
                for (int i = 0; i < p.length; ++i) {
                    p[i] = i;
                }
                for (int i = 0; i < s1.length(); ++i) {
                    int x = s1.charAt(i) - 'a';
                    int y = s2.charAt(i) - 'a';
                    // 1. 样例 1 中，观察本行执行后 px 的变化（节选）  15 → 0 → 17 → 10。
                    int px = find(x), py = find(y);
                    if (px < py) {
                        p[py] = px;
                    } else {
                        p[px] = py;
                    }
                }
                char[] s = baseStr.toCharArray();
                for (int i = 0; i < s.length; ++i) {
                    s[i] = (char) ('a' + find(s[i] - 'a'));
                }
                return String.valueOf(s);
            }

            private int find(int x) {
                if (p[x] != x) {
                    // 2. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1061, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1061,\"name\":\"smallestEquivalentString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"parker\",\"morris\",\"parser\"],\"expected\":\"makkek\"},{\"inputs\":[\"hello\",\"world\",\"hold\"],\"expected\":\"hdld\"},{\"inputs\":[\"leetcode\",\"programs\",\"sourcecode\"],\"expected\":\"aauaaaaada\"}]}";
}
