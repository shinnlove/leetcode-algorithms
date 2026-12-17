package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 336 · 回文对 / Palindrome Pairs · Hard
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1160
 * https://leetcode.cn/problems/palindrome-pairs/
 * 逐项迭代
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/336.%20Palindrome%20Pairs
 */
public class LT0336PalindromePairs {
    public List<List<Integer>> palindromePairs(String[] words) {
        return new Method1.Solution().palindromePairs(words);
    }

    /**
     * 解法 1 · 哈希计数与位运算
     * 更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(nk^2), 其中 n = ／words／ and k = ／words[i]，空间 O(nk)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/336.%20Palindrome%20Pairs
     */
    public static class Method1 {
        public static class Solution {
          public List<List<Integer>> palindromePairs(String[] words) {
            List<List<Integer>> ans = new ArrayList<>();
            Map<String, Integer> map = new HashMap<>(); // {reversed word: its index}

            for (int i = 0; i < words.length; ++i)
              map.put(new StringBuilder(words[i]).reverse().toString(), i);

            for (int i = 0; i < words.length; ++i) {
              final String word = words[i];
              // a special case to prevent duplicate calculation
              if (map.containsKey("") && map.get("") != i && isPalindrome(word))
                ans.add(Arrays.asList(i, map.get("")));
              for (int j = 1; j <= word.length(); ++j) {
                final String l = word.substring(0, j);
                final String r = word.substring(j);
                if (map.containsKey(l) && map.get(l) != i && isPalindrome(r))
                  ans.add(Arrays.asList(i, map.get(l)));
                if (map.containsKey(r) && map.get(r) != i && isPalindrome(l))
                  ans.add(Arrays.asList(map.get(r), i));
              }
            }

            return ans;
          }

          private boolean isPalindrome(final String word) {
            int l = 0;
            int r = word.length() - 1;
            while (l < r)
              if (word.charAt(l++) != word.charAt(r--))
                return false;
            return true;
          }
        }
    }


    /**
     * 解法 2 · 前缀树
     * 方法一对每个切点在哈希表中查完整逆串。把词插入前缀树后，可沿另一词反向走字符，在结点处读取下标，避免每次构造整段逆串。后缀（前缀）为回文时在对应深度取树中词号，语义与方法一相同。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0336.Palindrome%20Pairs/README.md
     */
    public static class Method2 {
        public static class Trie {
            Trie[] children = new Trie[26];
            Integer v;

            void insert(String w, int i) {
                Trie node = this;
                for (char c : w.toCharArray()) {
                    c -= 'a';
                    if (node.children[c] == null) {
                        node.children[c] = new Trie();
                    }
                    node = node.children[c];
                }
                node.v = i;
            }

            Integer search(String w, int i, int j) {
                Trie node = this;
                for (int k = j; k >= i; --k) {
                    int idx = w.charAt(k) - 'a';
                    if (node.children[idx] == null) {
                        return null;
                    }
                    node = node.children[idx];
                }
                return node.v;
            }
        }

        public static class Solution {
            public List<List<Integer>> palindromePairs(String[] words) {
                Trie trie = new Trie();
                int n = words.length;
                for (int i = 0; i < n; ++i) {
                    trie.insert(words[i], i);
                }
                List<List<Integer>> ans = new ArrayList<>();
                for (int i = 0; i < n; ++i) {
                    String w = words[i];
                    int m = w.length();
                    for (int j = 0; j <= m; ++j) {
                        if (isPalindrome(w, j, m - 1)) {
                            Integer k = trie.search(w, 0, j - 1);
                            if (k != null && k != i) {
                                ans.add(Arrays.asList(i, k));
                            }
                        }
                        if (j != 0 && isPalindrome(w, 0, j - 1)) {
                            Integer k = trie.search(w, j, m - 1);
                            if (k != null && k != i) {
                                ans.add(Arrays.asList(k, i));
                            }
                        }
                    }
                }
                return ans;
            }

            // TLE
            // private boolean isPalindrome(String w, int i, int j) {
            //     for (; i < j; ++i, --j) {
            //         if (w.charAt(i) != w.charAt(j)) {
            //             return false;
            //         }
            //     }
            //     return true;
            // }

            private boolean isPalindrome(String w, int start, int end) {
                int i = start, j = end;
                for (; i < j; ++i, --j) {
                    if (w.charAt(i) != w.charAt(j)) {
                        return false;
                    }
                }
                return true;
            }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 两词拼接为回文。若枚举所有有序对再检测，词数与长度乘积过大。把一词切开，若一侧已是回文，则另一侧的逆串若在词表中即可配对。 哈希表记下每个词的下标。对 $w$ 的每个切点，前缀为回文则找后缀逆，后缀为回文则找前缀逆；切点 $j=0$ 只计一侧以免空串重复。代码按切点同时检查两侧。
     * 时间复杂度 O(Σ ／w_i／^2)，空间复杂度 O(Σ ／w_i／)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0336.Palindrome%20Pairs/README.md
     */
    public static class Method3 {
        public static class Solution {
            public List<List<Integer>> palindromePairs(String[] words) {
                Map<String, Integer> d = new HashMap<>();
                for (int i = 0; i < words.length; ++i) {
                    d.put(words[i], i);
                }
                List<List<Integer>> ans = new ArrayList<>();
                for (int i = 0; i < words.length; ++i) {
                    String w = words[i];
                    int m = w.length();
                    for (int j = 0; j <= m; ++j) {
                        String a = w.substring(0, j);
                        String b = w.substring(j);
                        String ra = new StringBuilder(a).reverse().toString();
                        String rb = new StringBuilder(b).reverse().toString();
                        if (d.containsKey(ra) && d.get(ra) != i && b.equals(rb)) {
                            ans.add(Arrays.asList(i, d.get(ra)));
                        }
                        if (j > 0 && d.containsKey(rb) && d.get(rb) != i && a.equals(ra)) {
                            ans.add(Arrays.asList(d.get(rb), i));
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(336, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":336,\"name\":\"palindromePairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"abcd\",\"dcba\",\"lls\",\"s\",\"sssll\"]],\"expected\":[[0,1],[1,0],[3,2],[2,4]]},{\"inputs\":[[\"bat\",\"tab\",\"cat\"]],\"expected\":[[0,1],[1,0]]},{\"inputs\":[[\"a\",\"\"]],\"expected\":[[0,1],[1,0]]}]}";
}
