package com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary;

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
 * LeetCode 212 · 单词搜索 II / Word Search II · Hard
 * 配套笔记  ../LT_0212_Trie与字典检索_单词搜索_II.md
 * 同时搜索多个单词，用 Trie 共享前缀并剪枝。
 * 手算样例 2（参数列表 → 参考结果）  [[["a","b"],["c","d"]],["abcb"]] → []
 * 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
 * 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #122
 * https://leetcode.cn/problems/word-search-ii/
 * 前缀树 + DFS、回溯、字典树
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0212.Word%20Search%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-for-word-ii.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/word-search-ii.cpp
 */
public class LT0212WordSearchII {
    public List<String> findWords(char[][] board, String[] words) {
        return new Method1.Solution().findWords(board, words);
    }

    public List<String> findWordsV2(char[][] board, String[] words) {
        return new Method2.Solution().findWords(board, words);
    }

    public List<String> findWordsV3(char[][] board, String[] words) {
        return new Method3.Solution().findWords(board, words);
    }

    /**
     * 解法 1 · 前缀树 + DFS
     * 以 dfs(tree, i, j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 对每个单词在棋盘上单独 DFS，会在相同前缀上重复搜索。先把 $words$ 建成前缀树，即可在格子扩展时同步走树并剪枝。 从每个格子出发，沿树上存在的边四向搜索；走到词尾则记录答案，并将 $ref$ 置为 $-1$ 以免重复输出。 我们首先将 $words$ 中的单词构建成前缀树，前缀树的每个节点包含一个长度为 $26$ 的数组 `children`，表示该节点的子节点，数组的下标表示子节点对应的字符，数组的值表示子节点的引用。同时，每个节点还包含一个整数 $ref$，表示该节点对应的单词在 $words$ 中的引用，如果该节点不是单词的结尾，则 $ref$ 的值为 $-1$。 接下来，我们对于 `board` 中的每个单元格，从该单元格出发，进行深度优先搜索，搜索过程中，如果当前单词不是前缀树中的单词，则剪枝，如果当前单词是前缀树中的单词，则将该单词加入答案，并将该单词在前缀树中的引用置为 $-1$，表示该单词已经被找到，不需要再次搜索。
     * 时间复杂度 O(mn 3^{l-1})，空间复杂度 O(kl)。其中 m 和 n 分别是 board 的行数和列数。而 l 和 k 分别是 words 中的单词的平均长度和单词的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0212.Word%20Search%20II/README.md
     */
    public static class Method1 {
        public static class Trie {
            Trie[] children = new Trie[26];
            int ref = -1;

            public void insert(String w, int ref) {
                // 对每个单词在棋盘上单独 DFS，会在相同前缀上重复搜索。先把 words 建成前缀树，即可在格子扩展时同步走树并剪枝。 从每个格子出发，沿树上存在的边四向搜索；走到词尾则记录答案，并将 ref 置为 -1 以免重复输出。
                Trie node = this;
                for (int i = 0; i < w.length(); ++i) {
                    int j = w.charAt(i) - 'a';
                    if (node.children[j] == null) {
                        node.children[j] = new Trie();
                    }
                    node = node.children[j];
                }
                node.ref = ref;
            }
        }

        public static class Solution {
            private char[][] board;
            private String[] words;
            private List<String> ans = new ArrayList<>();

            public List<String> findWords(char[][] board, String[] words) {
                this.board = board;
                this.words = words;
                Trie tree = new Trie();
                for (int i = 0; i < words.length; ++i) {
                    tree.insert(words[i], i);
                }
                int m = board.length, n = board[0].length;
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        dfs(tree, i, j);
                    }
                }
                return ans;
            }

            private void dfs(Trie node, int i, int j) {
                int idx = board[i][j] - 'a';
                if (node.children[idx] == null) {
                    return;
                }
                node = node.children[idx];
                if (node.ref != -1) {
                    ans.add(words[node.ref]);
                    node.ref = -1;
                }
                char c = board[i][j];
                board[i][j] = '#';
                int[] dirs = {-1, 0, 1, 0, -1};
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k], y = j + dirs[k + 1];
                    if (x >= 0 && x < board.length && y >= 0 && y < board[0].length && board[x][y] != '#') {
                        dfs(node, x, y);
                    }
                }
                board[i][j] = c;
            }
        }
    }

    /**
     * 解法 2 · 回溯
     * For each word, we try to trace it on the board by walking through adjacent cells (up/down/left/right). To avoid using the same cell twice in one word path, we temporarily mark the cell as visited, and then restore it after exploring (classic backtracking). If we can match all characters of a word in order, that word is found and added to the result.
     * 时间: O(w * m * n * 4 * 3 ^ t - 1) 空间: O(t)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-for-word-ii.md
     */
    public static class Method2 {
        public static class Solution {
            public List<String> findWords(char[][] board, String[] words) {
                int ROWS = board.length, COLS = board[0].length;
                List<String> res = new ArrayList<>();

                for (String word : words) {
                    boolean flag = false;
                    for (int r = 0; r < ROWS && !flag; r++) {
                        for (int c = 0; c < COLS; c++) {
                            if (board[r][c] != word.charAt(0)) continue;
                            if (backtrack(board, r, c, word, 0)) {
                                res.add(word);
                                flag = true;
                                break;
                            }
                        }
                    }
                }
                return res;
            }

            private boolean backtrack(char[][] board, int r, int c, String word, int i) {
                if (i == word.length()) return true;
                if (r < 0 || c < 0 || r >= board.length ||
                    c >= board[0].length || board[r][c] != word.charAt(i))
                    return false;

                board[r][c] = '*';
                boolean ret = backtrack(board, r + 1, c, word, i + 1) ||
                              backtrack(board, r - 1, c, word, i + 1) ||
                              backtrack(board, r, c + 1, word, i + 1) ||
                              backtrack(board, r, c - 1, word, i + 1);
                board[r][c] = word.charAt(i);
                return ret;
            }
        }
    }

    /**
     * 解法 3 · 字典树
     * 以 dfs(board, r, c, root, "") 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * Searching each word separately repeats the same work many times. A Trie (prefix tree) lets us share work: while walking on the board, we only continue paths that match some prefix of the given words. So the board `DFS` explores "possible prefixes", and whenever the Trie node says this prefix is a complete word, we record it. We also need to avoid reusing the same cell in a single path, so we keep a visited set during the cu…
     * 时间 O(m * n * 4 * 3^(h - 1)) ~= O(m * n * 3^h), h is the height of trie，空间 O(t), t is the number of nodes in trie；时间: O(m * n * 4 * 3 ^ {t - 1} + s) 空间: O(s)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-for-word-ii.md
     */
    public static class Method3 {
        public static class TrieNode {
            Map<Character, TrieNode> children;
            boolean isWord;

            public TrieNode() {
                children = new HashMap<>();
                isWord = false;
            }

            public void addWord(String word) {
                TrieNode cur = this;
                for (char c : word.toCharArray()) {
                    cur.children.putIfAbsent(c, new TrieNode());
                    cur = cur.children.get(c);
                }
                cur.isWord = true;
            }
        }

        public static class Solution {
            private Set<String> res;
            private boolean[][] visit;

            public List<String> findWords(char[][] board, String[] words) {
                TrieNode root = new TrieNode();
                for (String word : words) {
                    root.addWord(word);
                }

                int ROWS = board.length, COLS = board[0].length;
                res = new HashSet<>();
                visit = new boolean[ROWS][COLS];

                for (int r = 0; r < ROWS; r++) {
                    for (int c = 0; c < COLS; c++) {
                        dfs(board, r, c, root, "");
                    }
                }
                return new ArrayList<>(res);
            }

            private void dfs(char[][] board, int r, int c, TrieNode node, String word) {
                int ROWS = board.length, COLS = board[0].length;
                if (r < 0 || c < 0 || r >= ROWS ||
                    c >= COLS || visit[r][c] ||
                    !node.children.containsKey(board[r][c])) {
                    return;
                }

                visit[r][c] = true;
                node = node.children.get(board[r][c]);
                word += board[r][c];
                if (node.isWord) {
                    res.add(word);
                }

                dfs(board, r + 1, c, node, word);
                dfs(board, r - 1, c, node, word);
                dfs(board, r, c + 1, node, word);
                dfs(board, r, c - 1, node, word);

                visit[r][c] = false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(212, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":212,\"name\":\"findWords\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"o\",\"a\",\"a\",\"n\"],[\"e\",\"t\",\"a\",\"e\"],[\"i\",\"h\",\"k\",\"r\"],[\"i\",\"f\",\"l\",\"v\"]],[\"oath\",\"pea\",\"eat\",\"rain\"]],\"expected\":[\"eat\",\"oath\"]},{\"inputs\":[[[\"a\",\"b\"],[\"c\",\"d\"]],[\"abcb\"]],\"expected\":[]}]}";
}
