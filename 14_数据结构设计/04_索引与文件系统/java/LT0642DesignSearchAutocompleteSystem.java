package com.shinnlove.springall.algorithm.leetcode.design_14.index;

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
 * LeetCode 642 · 设计搜索自动补全系统 / Design Search Autocomplete System · Hard
 * 配套笔记  ../LT_0642_数据结构设计_设计搜索自动补全系统.md
 * 自测  先建立一个已有条目，再尝试访问不存在的分支。确认只读操作不会意外创建新条目。
 * 14_数据结构设计 / 04_索引与文件系统 · 全局 #533
 * https://leetcode.cn/problems/design-search-autocomplete-system/
 * Trie、Optimize with 堆
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-search-autocomplete-system.md
 */
public class LT0642DesignSearchAutocompleteSystem {
    /**
     * 解法 1 · Trie
     * Autocomplete works by finding sentences that share a common prefix with what the user has typed so far. A trie is ideal for prefix-based lookups. We build a trie where each node stores all sentences that pass through it along with their frequencies. As the user types, we walk down the trie character by character. At any node, we have direct access to all matching sentences and can sort them by frequency (highest first) and …
     * 时间: O(n · k + m · (n + \frac{m}{k}) · log(n + \frac{m}{k})) 空间: O(k · (n · k + m))
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-search-autocomplete-system.md
     */
    public static class Method1 {
        public static class TrieNode {
            Map<Character, TrieNode> children;
            Map<String, Integer> sentences;
            public TrieNode() {
                children = new HashMap<>();
                sentences = new HashMap<>();
            }
        }

        public static class AutocompleteSystem {
            TrieNode root;
            TrieNode currNode;
            TrieNode dead;
            StringBuilder currSentence;

            public AutocompleteSystem(String[] sentences, int[] times) {
                root = new TrieNode();
                for (int i = 0; i < sentences.length; i++) {
                    addToTrie(sentences[i], times[i]);
                }

                currSentence = new StringBuilder();
                currNode = root;
                dead = new TrieNode();
            }

            public List<String> input(char c) {
                if (c == '#') {
                    addToTrie(currSentence.toString(), 1);
                    currSentence.setLength(0);
                    currNode = root;
                    return new ArrayList<String>();
                }

                currSentence.append(c);
                if (!currNode.children.containsKey(c)) {
                    currNode = dead;
                    return new ArrayList<String>();
                }

                currNode = currNode.children.get(c);
                List<String> sentences = new ArrayList<>(currNode.sentences.keySet());
                Collections.sort(sentences, (a, b) -> {
                    int hotA = currNode.sentences.get(a);
                    int hotB = currNode.sentences.get(b);
                    if (hotA == hotB) {
                        return a.compareTo(b);
                    }

                    return hotB - hotA;
                });

                List<String> ans = new ArrayList<>();
                for (int i = 0; i < Math.min(3, sentences.size()); i++) {
                    ans.add(sentences.get(i));
                }

                return ans;
            }

            private void addToTrie(String sentence, int count) {
                TrieNode node = root;
                for (char c: sentence.toCharArray()) {
                    if (!node.children.containsKey(c)) {
                        node.children.put(c, new TrieNode());
                    }

                    node = node.children.get(c);
                    // 查 sentences 时，键 sentence 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    node.sentences.put(sentence, node.sentences.getOrDefault(sentence, 0) + count);
                }
            }
        }
    }

    /**
     * 解法 2 · Optimize with 堆
     * Sorting all matching sentences every time is expensive when there are many matches. Since we only need the top 3 results, we can use a heap to find them more efficiently. By building a min-heap of size 3, we process each sentence once and keep only the best candidates. In languages with linear-time heapify (like Python's `heapq.nsmallest`), this gives a performance boost over full sorting.
     * 时间: O(n · k + m · (n + \frac{m}{k})) 空间: O(k · (n · k + m))
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-search-autocomplete-system.md
     */
    public static class Method2 {
        public static class TrieNode {
            Map<Character, TrieNode> children;
            Map<String, Integer> sentences;
            public TrieNode() {
                children = new HashMap<>();
                sentences = new HashMap<>();
            }
        }

        public static class AutocompleteSystem {
            TrieNode root;
            TrieNode currNode;
            TrieNode dead;
            StringBuilder currSentence;

            public AutocompleteSystem(String[] sentences, int[] times) {
                root = new TrieNode();
                for (int i = 0; i < sentences.length; i++) {
                    addToTrie(sentences[i], times[i]);
                }

                currSentence = new StringBuilder();
                currNode = root;
                dead = new TrieNode();
            }

            public List<String> input(char c) {
                if (c == '#') {
                    addToTrie(currSentence.toString(), 1);
                    currSentence.setLength(0);
                    currNode = root;
                    return new ArrayList<String>();
                }

                currSentence.append(c);
                if (!currNode.children.containsKey(c)) {
                    currNode = dead;
                    return new ArrayList<String>();
                }

                currNode = currNode.children.get(c);
                PriorityQueue<String> heap = new PriorityQueue<>((a, b) -> {
                    int hotA = currNode.sentences.get(a);
                    int hotB = currNode.sentences.get(b);
                    if (hotA == hotB) {
                        return b.compareTo(a);
                    }

                    return hotA - hotB;
                });

                for (String sentence: currNode.sentences.keySet()) {
                    heap.add(sentence);
                    if (heap.size() > 3) {
                        heap.remove();
                    }
                }

                List<String> ans = new ArrayList<>();
                while (!heap.isEmpty()) {
                    ans.add(heap.remove());
                }

                Collections.reverse(ans);
                return ans;
            }

            private void addToTrie(String sentence, int count) {
                TrieNode node = root;
                for (char c: sentence.toCharArray()) {
                    if (!node.children.containsKey(c)) {
                        node.children.put(c, new TrieNode());
                    }

                    node = node.children.get(c);
                    // 查 sentences 时，键 sentence 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    node.sentences.put(sentence, node.sentences.getOrDefault(sentence, 0) + count);
                }
            }
        }
    }


    /**
     * 解法 3 · 前缀树 + 排序/优先队列
     * 以 dfs(node, q) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 每次输入一个字符，要返回当前前缀下热度最高的三句。对全部句子做前缀扫描，句子数与长度都会让延迟变大。 字典树节点记下句子与热度；`input` 沿当前前缀走到节点后 DFS 收集子树，按 $(-\text{热度}, \text{字典序})$ 排序取前三。`#` 把刚输入的句子写回树中。
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0642.Design%20Search%20Autocomplete%20System/README.md
     */
    public static class Method3 {
        public static class Trie {
            Trie[] children = new Trie[27];
            int v;
            String w = "";

            void insert(String w, int t) {
                Trie node = this;
                for (char c : w.toCharArray()) {
                    int idx = c == ' ' ? 26 : c - 'a';
                    if (node.children[idx] == null) {
                        node.children[idx] = new Trie();
                    }
                    node = node.children[idx];
                }
                node.v += t;
                node.w = w;
            }

            Trie search(String pref) {
                Trie node = this;
                for (char c : pref.toCharArray()) {
                    int idx = c == ' ' ? 26 : c - 'a';
                    if (node.children[idx] == null) {
                        return null;
                    }
                    node = node.children[idx];
                }
                return node;
            }
        }

        public static class AutocompleteSystem {
            private Trie trie = new Trie();
            private StringBuilder t = new StringBuilder();

            public AutocompleteSystem(String[] sentences, int[] times) {
                int i = 0;
                for (String s : sentences) {
                    trie.insert(s, times[i++]);
                }
            }

            public List<String> input(char c) {
                List<String> res = new ArrayList<>();
                if (c == '#') {
                    trie.insert(t.toString(), 1);
                    t = new StringBuilder();
                    return res;
                }
                t.append(c);
                Trie node = trie.search(t.toString());
                if (node == null) {
                    return res;
                }
                PriorityQueue<Trie> q
                    = new PriorityQueue<>((a, b) -> a.v == b.v ? b.w.compareTo(a.w) : a.v - b.v);
                dfs(node, q);
                while (!q.isEmpty()) {
                    res.add(0, q.poll().w);
                }
                return res;
            }

            private void dfs(Trie node, PriorityQueue q) {
                if (node == null) {
                    return;
                }
                if (node.v > 0) {
                    q.offer(node);
                    if (q.size() > 3) {
                        q.poll();
                    }
                }
                for (Trie nxt : node.children) {
                    dfs(nxt, q);
                }
            }
        }

        /**
         * Your AutocompleteSystem object will be instantiated and called as such:
         * AutocompleteSystem obj = new AutocompleteSystem(sentences, times);
         * List<String> param_1 = obj.input(c);
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(642, new Class<?>[]{Method1.AutocompleteSystem.class, Method2.AutocompleteSystem.class, Method3.AutocompleteSystem.class}, CASES);
    }

    private static final String CASES = "{\"id\":642,\"name\":\"input\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"AutocompleteSystem\",\"input\",\"input\",\"input\",\"input\"],[[[\"i love you\",\"island\",\"iroman\",\"i love leetcode\"],[5,3,2,2]],[\"i\"],[\" \"],[\"a\"],[\"#\"]]],\"expected\":[null,[\"i love you\",\"island\",\"i love leetcode\"],[\"i love you\",\"i love leetcode\"],[],[]]}]}";
}
