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
 * LeetCode 1268 · 搜索推荐系统 / Search Suggestions System · Medium
 * 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #176
 * https://leetcode.cn/problems/search-suggestions-system/
 * 排序 + 前缀树、排序 + 二分查找、排序 + 二分查找 (Built-In Function)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1268.Search%20Suggestions%20System/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-suggestions-system.md
 */
public class LT1268SearchSuggestionsSystem {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        return new Method1.Solution().suggestedProducts(products, searchWord);
    }

    public List<List<String>> suggestedProductsV2(String[] products, String searchWord) {
        return new Method2.Solution().suggestedProducts(products, searchWord);
    }

    public List<List<String>> suggestedProductsV3(String[] products, String searchWord) {
        return new Method3.Solution().suggestedProducts(products, searchWord);
    }

    /**
     * 解法 1 · 排序 + 前缀树
     * 每多输入一个字母，要给出当前前缀下字典序最小的三个商品。商品数 $1000$，可先排序再插入前缀树，使每个节点按插入顺序最多留下三个下标，它们即该前缀的前三名。 沿 $searchWord$ 走树，把途经节点上的下标表映射回商品名。排序保证插入顺序即字典序，前缀树保证按前缀定位。 题目要求在输入 $searchWord$ 的每一个字母后，推荐 `products` 数组中前缀与 $searchWord$ 相同的最多三个产品。如果前缀相同的可推荐产品超过三个，按字典序返回最小的三个。 找前缀相同的产品，可以使用前缀树；而要返回字典序最小的三个产品，我们可以先对 `products` 数组进行排序，然后将排序后的数组下标存入前缀树中。 前缀树的每个节点维护以下信息： - `children`：这是一个长度为 $26$ 的数组，用于存储当前节点的子节点，`children[i]` 表示当前节点的子节点中字符为 `i + 'a'` 的节点。
     * 时间复杂度 O(L log n + m)，空间复杂度 O(L)。其中 L 是 products 数组所有字符串的长度之和，而 n 和 m 分别是 products 数组的长度和 searchWord 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1268.Search%20Suggestions%20System/README.md
     */
    public static class Method1 {
        public static class Trie {
            Trie[] children = new Trie[26];
            List<Integer> v = new ArrayList<>();

            public void insert(String w, int i) {
                // 每多输入一个字母，要给出当前前缀下字典序最小的三个商品。商品数 1000，可先排序再插入前缀树，使每个节点按插入顺序最多留下三个下标，它们即该前缀的前三名。 沿 searchWord 走树，把途经节点上的下标表映射回商品名。排序保证插入顺序即字典序，前缀树保证按前缀定位。
                Trie node = this;
                for (int j = 0; j < w.length(); ++j) {
                    int idx = w.charAt(j) - 'a';
                    if (node.children[idx] == null) {
                        node.children[idx] = new Trie();
                    }
                    node = node.children[idx];
                    if (node.v.size() < 3) {
                        node.v.add(i);
                    }
                }
            }

            public List<Integer>[] search(String w) {
                Trie node = this;
                int n = w.length();
                List<Integer>[] ans = new List[n];
                Arrays.setAll(ans, k -> new ArrayList<>());
                for (int i = 0; i < n; ++i) {
                    int idx = w.charAt(i) - 'a';
                    if (node.children[idx] == null) {
                        break;
                    }
                    node = node.children[idx];
                    ans[i] = node.v;
                }
                return ans;
            }
        }

        public static class Solution {
            public List<List<String>> suggestedProducts(String[] products, String searchWord) {
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(products);
                Trie trie = new Trie();
                for (int i = 0; i < products.length; ++i) {
                    trie.insert(products[i], i);
                }
                List<List<String>> ans = new ArrayList<>();
                for (List<Integer> v : trie.search(searchWord)) {
                    List<String> t = new ArrayList<>();
                    for (int i : v) {
                        t.add(products[i]);
                    }
                    ans.add(t);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序 + 二分查找
     * Once products are sorted, all products sharing a prefix form a contiguous block. Instead of scanning all products for each prefix, we use binary search to find where this block starts. Since the prefix grows character by character, the start position can only move forward, so we keep track of it across iterations.
     * 时间: O(n log n + m * w * log N) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-suggestions-system.md
     */
    public static class Method2 {
        public static class Solution {
            public List<List<String>> suggestedProducts(String[] products, String searchWord) {
                List<List<String>> res = new ArrayList<>();
                int m = searchWord.length();
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(products);

                StringBuilder prefix = new StringBuilder();
                int start = 0;

                for (int i = 0; i < m; i++) {
                    prefix.append(searchWord.charAt(i));
                    start = binarySearch(products, prefix.toString(), start);

                    List<String> cur = new ArrayList<>();
                    for (int j = start; j < Math.min(start + 3, products.length); j++) {
                        if (products[j].startsWith(prefix.toString())) {
                            cur.add(products[j]);
                        } else {
                            break;
                        }
                    }

                    res.add(cur);
                }

                return res;
            }

            private int binarySearch(String[] products, String target, int start) {
                int l = start, r = products.length;
                while (l < r) {
                    int mid = l + (r - l) / 2;
                    if (products[mid].compareTo(target) >= 0) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 3 · 排序 + 二分查找 (Built-In Function)
     * This approach is identical to the previous one, but uses built-in binary search functions provided by the language. Functions like `bisect_left` in Python or `lower_bound` in C++ handle the binary search logic, making the code cleaner and less error-prone.
     * 时间: O(n log n + m * w * log N) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-suggestions-system.md
     */
    public static class Method3 {
        public static class Solution {
            public List<List<String>> suggestedProducts(String[] products, String searchWord) {
                List<List<String>> res = new ArrayList<>();
                int m = searchWord.length();
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(products);

                String prefix = "";
                int start = 0;
                for (int i = 0; i < m; i++) {
                    prefix += searchWord.charAt(i);
                    int idx = Arrays.binarySearch(products, start, products.length, prefix);
                    start = idx >= 0 ? idx : -(idx + 1);

                    List<String> cur = new ArrayList<>();
                    for (int j = start; j < Math.min(start + 3, products.length); j++) {
                        if (products[j].startsWith(prefix)) {
                            cur.add(products[j]);
                        } else {
                            break;
                        }
                    }

                    res.add(cur);
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1268, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1268,\"name\":\"suggestedProducts\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"mobile\",\"mouse\",\"moneypot\",\"monitor\",\"mousepad\"],\"mouse\"],\"expected\":[[\"mobile\",\"moneypot\",\"monitor\"],[\"mobile\",\"moneypot\",\"monitor\"],[\"mouse\",\"mousepad\"],[\"mouse\",\"mousepad\"],[\"mouse\",\"mousepad\"]]},{\"inputs\":[[\"havana\"],\"havana\"],\"expected\":[[\"havana\"],[\"havana\"],[\"havana\"],[\"havana\"],[\"havana\"],[\"havana\"]]}]}";
}
