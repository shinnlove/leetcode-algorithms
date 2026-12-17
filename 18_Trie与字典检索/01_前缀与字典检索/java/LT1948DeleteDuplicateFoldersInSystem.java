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
 * LeetCode 1948 · 删除系统中的重复文件夹 / Delete Duplicate Folders in System · Hard
 * 配套笔记  ../LT_1948_Trie与字典检索_删除系统中的重复文件夹.md
 * 手算样例 1（参数列表 → 参考结果）  [[["a"],["c"],["d"],["a","b"],["c","b"],["d","a"]]] → [["d"],["d","a"]]
 * 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
 * 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #1752
 * https://leetcode.cn/problems/delete-duplicate-folders-in-system/
 * 字典树 + DFS、排序、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1948.Delete%20Duplicate%20Folders%20in%20System/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/delete-duplicate-folders-in-system.cpp
 */
public class LT1948DeleteDuplicateFoldersInSystem {
    public List<List<String>> deleteDuplicateFolder(List<List<String>> paths) {
        return new Method1.Solution().deleteDuplicateFolder(paths);
    }

    public List<List<String>> deleteDuplicateFolderV2(List<List<String>> paths) {
        return new Method2.Solution().deleteDuplicateFolder(paths);
    }

    /**
     * 解法 1 · 字典树 + DFS
     * 两棵子树结构（含子文件夹名）相同则整棵删除。路径条数与深度较大，不能两两序列化比较所有子树对。 先把路径插入字典树，再 DFS 把每个结点的子树编码为排序后的字符串。相同编码的结点互相标记删除。 第二次 DFS 跳过已删结点，收集仍存在的根到叶路径。
     * 目录节点 n，签名字符串总长 S。后序编码并哈希子树，字节点排序累计至多 O(n log n) 次键比较，时间 O(S+n log n)，存储 O(S+n)，深链可使 S 达 O(n²)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1948.Delete%20Duplicate%20Folders%20in%20System/README.md
     */
    public static class Method1 {
        public static class Trie {
            Map<String, Trie> children;
            boolean deleted;

            public Trie() {
                children = new HashMap<>();
                deleted = false;
            }
        }

        public static class Solution {
            public List<List<String>> deleteDuplicateFolder(List<List<String>> paths) {
                Trie root = new Trie();
                for (List<String> path : paths) {
                    Trie cur = root;
                    for (String name : path) {
                        if (!cur.children.containsKey(name)) {
                            cur.children.put(name, new Trie());
                        }
                        cur = cur.children.get(name);
                    }
                }

                Map<String, Trie> g = new HashMap<>();

                var dfs = new Function<Trie, String>() {
                    @Override
                    public String apply(Trie node) {
                        if (node.children.isEmpty()) {
                            return "";
                        }
                        List<String> subs = new ArrayList<>();
                        for (var entry : node.children.entrySet()) {
                            // 样例 1 中，观察本行执行后 subs 的变化（节选）  ["b()"] → ["a(b())"] → ["b()"] → ["a(b())","c(b())"]。
                            subs.add(entry.getKey() + "(" + apply(entry.getValue()) + ")");
                        }
                        Collections.sort(subs);
                        String s = String.join("", subs);
                        if (g.containsKey(s)) {
                            node.deleted = true;
                            g.get(s).deleted = true;
                        } else {
                            g.put(s, node);
                        }
                        return s;
                    }
                };

                dfs.apply(root);

                List<List<String>> ans = new ArrayList<>();
                List<String> path = new ArrayList<>();

                var dfs2 = new Function<Trie, Void>() {
                    @Override
                    public Void apply(Trie node) {
                        if (node.deleted) {
                            return null;
                        }
                        if (!path.isEmpty()) {
                            ans.add(new ArrayList<>(path));
                        }
                        for (Map.Entry<String, Trie> entry : node.children.entrySet()) {
                            path.add(entry.getKey());
                            apply(entry.getValue());
                            path.remove(path.size() - 1);
                        }
                        return null;
                    }
                };

                dfs2.apply(root);

                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序、哈希计数
     * 时间 O(n * m * l + l * tlogt + l * t^2), m is the max number of folders in a path,，空间 O(l * t^2)；时间 O(10 · \Sigma ／paths[i][j]／)，空间 O(10 · \Sigma ／paths[i][j]／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1948.%20Delete%20Duplicate%20Folders%20in%20System
     */
    public static class Method2 {
        public static class TrieNode {
          public Map<String, TrieNode> children = new HashMap<>();
          public boolean deleted = false;
        }

        public static class Solution {
          public List<List<String>> deleteDuplicateFolder(List<List<String>> paths) {
            List<List<String>> ans = new ArrayList<>();
            Map<String, List<TrieNode>> subtreeToNodes = new HashMap<>();

            Collections.sort(paths,
                             Comparator.<List<String>>comparingInt(List::size).thenComparing((a, b) -> {
                               for (int i = 0; i < Math.min(a.size(), b.size()); ++i) {
                                 final int c = a.get(i).compareTo(b.get(i));
                                 if (c != 0)
                                   return c;
                               }
                               return 0;
                             }));

            for (List<String> path : paths) {
              TrieNode node = root;
              for (final String s : path) {
                node.children.putIfAbsent(s, new TrieNode());
                node = node.children.get(s);
              }
            }

            buildSubtreeToRoots(root, subtreeToNodes);

            for (List<TrieNode> nodes : subtreeToNodes.values())
              if (nodes.size() > 1)
                for (TrieNode node : nodes)
                  node.deleted = true;

            constructPath(root, new ArrayList<>(), ans);
            return ans;
          }

          private TrieNode root = new TrieNode();

          private StringBuilder buildSubtreeToRoots(TrieNode node,
                                                    Map<String, List<TrieNode>> subtreeToNodes) {
            StringBuilder sb = new StringBuilder("(");
            for (final String s : node.children.keySet()) {
              TrieNode child = node.children.get(s);
              sb.append(s).append(buildSubtreeToRoots(child, subtreeToNodes));
            }
            sb.append(")");
            final String subtree = sb.toString();
            if (!subtree.equals("()")) {
              subtreeToNodes.putIfAbsent(subtree, new ArrayList<>());
              subtreeToNodes.get(subtree).add(node);
            }
            return sb;
          }

          private void constructPath(TrieNode node, List<String> path, List<List<String>> ans) {
            for (final String s : node.children.keySet()) {
              TrieNode child = node.children.get(s);
              if (!child.deleted) {
                // 样例 1 中，观察本行执行后 path 的变化（节选）  ["d"] → ["d","a"]。
                path.add(s);
                constructPath(child, path, ans);
                path.remove(path.size() - 1);
              }
            }
            if (!path.isEmpty())
              ans.add(new ArrayList<>(path));
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1948, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1948,\"name\":\"deleteDuplicateFolder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"a\"],[\"c\"],[\"d\"],[\"a\",\"b\"],[\"c\",\"b\"],[\"d\",\"a\"]]],\"expected\":[[\"d\"],[\"d\",\"a\"]]},{\"inputs\":[[[\"a\"],[\"c\"],[\"a\",\"b\"],[\"c\",\"b\"],[\"a\",\"b\",\"x\"],[\"a\",\"b\",\"x\",\"y\"],[\"w\"],[\"w\",\"y\"]]],\"expected\":[[\"c\"],[\"c\",\"b\"],[\"a\"],[\"a\",\"b\"]]},{\"inputs\":[[[\"a\",\"b\"],[\"c\",\"d\"],[\"c\"],[\"a\"]]],\"expected\":[[\"c\"],[\"c\",\"d\"],[\"a\"],[\"a\",\"b\"]]},{\"inputs\":[[[\"a\"],[\"a\",\"x\"],[\"a\",\"x\",\"y\"],[\"a\",\"z\"],[\"b\"],[\"b\",\"x\"],[\"b\",\"x\",\"y\"],[\"b\",\"z\"]]],\"expected\":[]},{\"inputs\":[[[\"a\"],[\"a\",\"x\"],[\"a\",\"x\",\"y\"],[\"a\",\"z\"],[\"b\"],[\"b\",\"x\"],[\"b\",\"x\",\"y\"],[\"b\",\"z\"],[\"b\",\"w\"]]],\"expected\":[[\"b\"],[\"b\",\"w\"],[\"b\",\"z\"],[\"a\"],[\"a\",\"z\"]]}]}";
}
