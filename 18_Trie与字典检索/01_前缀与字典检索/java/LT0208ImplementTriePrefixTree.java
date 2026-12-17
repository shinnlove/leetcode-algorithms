package com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 208 · 实现 Trie (前缀树) / Implement Trie (Prefix Tree) · Medium
 * 配套笔记  ../LT_0208_Trie与字典检索_实现_Trie_(前缀树).md
 * 插入查找前缀，终止标记区分完整词与前缀。
 * 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
 * 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #76
 * https://leetcode.cn/problems/implement-trie-prefix-tree/
 * 按字符建 Trie 节点、分别保存完整词与所有非空前缀、对有序词表查询前缀下界
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0208.Implement%20Trie%20%28Prefix%20Tree%29/README.md
 * 本版依据题面独立实现
 */
public class LT0208ImplementTriePrefixTree {
    /**
     * 解法 1 · 按字符建 Trie 节点
     * 多次查询公共前缀时，若对每个单词扫描全部已插入词，则会重复比较相同前缀。字符均为小写，可用 $26$ 叉树按字符分层。 插入时沿路径创建结点并在末尾置 $isEnd$；查询前缀走同一路径，search 再检查终点是否为词尾。 前缀树每个节点包括两部分： 1. 指向子节点的指针数组 $children$，对于本题而言，数组长度为 $26$，即小写英文字母的数量。 $children[0]$ 对应小写字母 $a$，...， $children[25]$ 对应小写字母 $z$。 1. 布尔字段 $isEnd$，表示该节点是否为字符串的结尾。 ### 1. 插入字符串 我们从字典树的根开始，插入字符串。对于当前字符对应的子节点，有两种情况： - 子节点存在。沿着指针移动到子节点，继续处理下一个字符。 - 子节点不存在。创建一个新的子节点，记录在 $children$ 数组的对应位置上，然后沿着指针移动到子节点，继续搜索下一个字符。
     * 时间复杂度方面，插入字符串的时间复杂度为 O(m／\Sigma／)，查找前缀的时间复杂度为 O(m)，其中 m 为字符串的长度，而 ／\Sigma／ 为字符集的大小（本题中为 26）。空间复杂度为 O(qm／\Sigma／)，其中 q 为插入的字符串数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0208.Implement%20Trie%20%28Prefix%20Tree%29/README.md
     */
    public static class Method1 {
        public static class Trie {
            private Trie[] children;
            private boolean isEnd;

            public Trie() {
                children = new Trie[26];
            }

            public void insert(String word) {
                // 多次查询公共前缀时，若对每个单词扫描全部已插入词，则会重复比较相同前缀。字符均为小写，可用 26 叉树按字符分层。 插入时沿路径创建结点并在末尾置 isEnd；查询前缀走同一路径，search 再检查终点是否为词尾。
                Trie node = this;
                for (char c : word.toCharArray()) {
                    // 样例 1 中，观察本行执行后 idx 的变化（节选）  0 → 15 → 15 → 11。
                    int idx = c - 'a';
                    if (node.children[idx] == null) {
                        node.children[idx] = new Trie();
                    }
                    node = node.children[idx];
                }
                node.isEnd = true;
            }

            public boolean search(String word) {
                Trie node = searchPrefix(word);
                return node != null && node.isEnd;
            }

            public boolean startsWith(String prefix) {
                Trie node = searchPrefix(prefix);
                return node != null;
            }

            private Trie searchPrefix(String s) {
                Trie node = this;
                for (char c : s.toCharArray()) {
                    int idx = c - 'a';
                    if (node.children[idx] == null) {
                        return null;
                    }
                    node = node.children[idx];
                }
                return node;
            }
        }
    }

    /**
     * 解法 2 · 分别保存完整词与所有非空前缀
     * 两个集合区分完整命中和只作为前缀的命中。查询只有一次哈希查找，插入时生成每个前缀的代价要算入。
     * 长度 L 的词插入最坏 O(L²) 次字符复制，查询期望 O(L)，空间按全部已保存前缀的字符总数计。
     * 本版依据题面独立实现
     */
    public static class Method2 {
        public static class Trie {
            private final Set<String> words=new HashSet<>(), prefixes=new HashSet<>();
            public void insert(String word){words.add(word);for(int i=1;i<=word.length();i++)prefixes.add(word.substring(0,i));}
            public boolean search(String word){return words.contains(word);}
            public boolean startsWith(String prefix){return prefixes.contains(prefix);}
        }
    }

    /**
     * 解法 3 · 对有序词表查询前缀下界
     * 有共同前缀的词在字典序中连续。取第一个不小于 prefix 的词，只要它以 prefix 开头，前缀就存在。无需为每个前缀建立节点。
     * n 个词，比较一次最多 L 个字符。Java/C++ 插入、查找 O(L log(n+1))；Python 有序数组插入另需 O(n) 次元素移动。存储所有完整词。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Trie {
            private final NavigableSet<String> words=new TreeSet<>();
            public void insert(String word){words.add(word);}
            public boolean search(String word){return words.contains(word);}
            public boolean startsWith(String prefix){String s=words.ceiling(prefix);return s!=null&&s.startsWith(prefix);}
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(208, new Class<?>[]{Method1.Trie.class, Method2.Trie.class, Method3.Trie.class}, CASES);
    }

    private static final String CASES = "{\"id\":208,\"name\":\"Trie\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Trie\",\"insert\",\"search\",\"search\",\"startsWith\",\"insert\",\"search\"],[[],[\"apple\"],[\"apple\"],[\"app\"],[\"app\"],[\"app\"],[\"app\"]]],\"expected\":[null,null,true,false,true,null,true]}]}";
}
