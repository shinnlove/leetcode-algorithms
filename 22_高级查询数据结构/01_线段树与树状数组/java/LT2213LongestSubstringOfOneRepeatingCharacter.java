package com.shinnlove.springall.algorithm.leetcode.advanced_22.segment;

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
 * LeetCode 2213 · 由单个字符重复的最长子字符串 / Longest Substring of One Repeating Character · Hard
 * 配套笔记  ../LT_2213_高级查询数据结构_由单个字符重复的最长子字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["babacc","bcb",[1,3,3]] → [3,3,4]
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1824
 * https://leetcode.cn/problems/longest-substring-of-one-repeating-character/
 * 线段树
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2213.Longest%20Substring%20of%20One%20Repeating%20Character/README.md
 */
public class LT2213LongestSubstringOfOneRepeatingCharacter {
    public int[] longestRepeating(String s, String queryCharacters, int[] queryIndices) {
        return new Method1.Solution().longestRepeating(s, queryCharacters, queryIndices);
    }

    /**
     * 解法 1 · 线段树
     * 每次单点改写后都要回答整串中「同一字符连续段」的最大长度。 $|s|$ 与询问次数均为 $10^5$，每次重扫或重建游程都会超时。单点修改只影响邻近游程，需要能在对数时间内合并左右信息。 线段树每个节点维护区间左端连续长 $lmx$、右端连续长 $rmx$、以及区间内最长连续长 $mx$。向上合并时，若左右子区间在中缝处字符相同，则可以拼出跨越中点的新段，并在整段被同字符填满时延长前缀或后缀。 修改落到叶子后沿路径 $pushup$，再查询根节点的 $mx$。单次 $O(log n)$，总时间 $O((n+q) log n)$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n log n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2213.Longest%20Substring%20of%20One%20Repeating%20Character/README.md
     */
    public static class Method1 {
        public static class Node {
            int l, r;
            int lmx, rmx, mx;

            Node(int l, int r) {
                this.l = l;
                this.r = r;
                lmx = rmx = mx = 1;
            }
        }

        public static class SegmentTree {
            private char[] s;
            private Node[] tr;

            public SegmentTree(char[] s) {
                int n = s.length;
                this.s = s;
                tr = new Node[n << 2];
                build(1, 1, n);
            }

            public void build(int u, int l, int r) {
                tr[u] = new Node(l, r);
                if (l == r) {
                    return;
                }
                // 1. 样例 1 中，观察本行执行后 mid 的变化（节选）  3 → 2 → 1 → 5。
                int mid = (l + r) >> 1;
                build(u << 1, l, mid);
                build(u << 1 | 1, mid + 1, r);
                pushup(u);
            }

            public void modify(int u, int x, char v) {
                if (tr[u].l == x && tr[u].r == x) {
                    s[x - 1] = v;
                    return;
                }
                int mid = (tr[u].l + tr[u].r) >> 1;
                if (x <= mid) {
                    modify(u << 1, x, v);
                } else {
                    modify(u << 1 | 1, x, v);
                }
                pushup(u);
            }

            public int query(int u, int l, int r) {
                if (tr[u].l >= l && tr[u].r <= r) {
                    return tr[u].mx;
                }
                int mid = (tr[u].l + tr[u].r) >> 1;
                int ans = 0;
                if (r <= mid) {
                    ans = query(u << 1, l, r);
                }
                if (l > mid) {
                    // 2. ans 是滚动维护的历史最大值。新候选 query(u << 1 | 1, l, r) 不能改进时保留原值。
                    ans = Math.max(ans, query(u << 1 | 1, l, r));
                }
                return ans;
            }

            private void pushup(int u) {
                Node root = tr[u];
                Node left = tr[u << 1], right = tr[u << 1 | 1];
                root.mx = Math.max(left.mx, right.mx);
                root.lmx = left.lmx;
                root.rmx = right.rmx;
                int a = left.r - left.l + 1;
                int b = right.r - right.l + 1;
                if (s[left.r - 1] == s[right.l - 1]) {
                    if (left.lmx == a) {
                        root.lmx += right.lmx;
                    }
                    if (right.rmx == b) {
                        root.rmx += left.rmx;
                    }
                    root.mx = Math.max(root.mx, left.rmx + right.lmx);
                }
            }
        }

        public static class Solution {
            public int[] longestRepeating(String s, String queryCharacters, int[] queryIndices) {
                SegmentTree tree = new SegmentTree(s.toCharArray());
                int k = queryIndices.length;
                int[] ans = new int[k];
                int n = s.length();
                for (int i = 0; i < k; ++i) {
                    int x = queryIndices[i] + 1;
                    char v = queryCharacters.charAt(i);
                    tree.modify(1, x, v);
                    ans[i] = tree.query(1, 1, n);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2213, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2213,\"name\":\"longestRepeating\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"babacc\",\"bcb\",[1,3,3]],\"expected\":[3,3,4]},{\"inputs\":[\"abyzz\",\"aa\",[2,1]],\"expected\":[2,3]}]}";
}
