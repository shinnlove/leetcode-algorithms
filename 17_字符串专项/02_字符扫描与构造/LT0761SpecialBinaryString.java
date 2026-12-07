package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.PriorityQueue;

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
 * LeetCode 761 · 特殊的二进制字符串 / Special Binary String · Hard
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1512
 * https://leetcode.cn/problems/special-binary-string/
 * 递归 + 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0761.Special%20Binary%20String/README.md
 */
public class LT0761SpecialBinaryString {
    public String makeLargestSpecial(String s) {
        return new Method1.Solution().makeLargestSpecial(s);
    }

    /**
     * 解法 1 · 递归 + 排序
     * 特殊二进制串与合法括号串同构： $1$ 配 $0$。交换相邻特殊子串可使字典序变大，长度仅 $50$，但应利用递归结构而非枚举交换。 整串由若干并列的「 $1+$ 特殊串 $+0$」组成，内部仍是特殊串。要最大，应把各段内部先最大化，再按字典序从大到小拼接。 用计数找到每个平衡段，对去掉外壳后的内部递归，得到的列表逆序排序后连接。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0761.Special%20Binary%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String makeLargestSpecial(String s) {
                if ("".equals(s)) {
                    return "";
                }
                List<String> ans = new ArrayList<>();
                int cnt = 0;
                for (int i = 0, j = 0; i < s.length(); ++i) {
                    cnt += s.charAt(i) == '1' ? 1 : -1;
                    if (cnt == 0) {
                        String t = "1" + makeLargestSpecial(s.substring(j + 1, i)) + "0";
                        ans.add(t);
                        j = i + 1;
                    }
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                ans.sort(Comparator.reverseOrder());
                return String.join("", ans);
            }
        }
    }


    /**
     * 解法 2 · 优先队列、队列
     * 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0701_0800/s0761_special_binary_string/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public String makeLargestSpecial(String s) {
                if (s == null || s.isEmpty() || s.length() == 2) {
                    return s;
                }
                PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> b.compareTo(a));
                int acc = 1;
                int prev = 0;
                for (int i = 1; i <= s.length(); i++) {
                    if (acc == 0) {
                        if (!(prev == 0 && i == s.length())) {
                            pq.add(makeLargestSpecial(s.substring(prev, i)));
                        }
                        prev = i;
                    }
                    if (i == s.length()) {
                        break;
                    }
                    if (s.charAt(i) == '1') {
                        acc++;
                    } else {
                        acc--;
                    }
                }
                StringBuilder ans = new StringBuilder();
                while (!pq.isEmpty()) {
                    // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                    ans.append(pq.poll());
                }
                if (ans.isEmpty()) {
                    ans.append('1');
                    ans.append(makeLargestSpecial(s.substring(1, s.length() - 1)));
                    ans.append('0');
                }
                return ans.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(761, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":761,\"name\":\"makeLargestSpecial\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"11011000\"],\"expected\":\"11100100\"},{\"inputs\":[\"10\"],\"expected\":\"10\"}]}";
}
