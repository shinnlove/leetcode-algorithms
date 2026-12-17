package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 151 · 反转字符串中的单词 / Reverse Words in a String · Medium
 * 配套笔记  ../LT_0151_字符串专项_反转字符串中的单词.md
 * 反转单词顺序并规范空格。
 * 手算样例 1（参数列表 → 参考结果）  ["the sky is blue"] → "blue is sky the"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #63
 * https://leetcode.cn/problems/reverse-words-in-a-string/
 * 单词边界切分后逆序输出、从右向左扫描，直接按目标顺序拼接、整串反转，再逐词反转并压紧空格
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0151.Reverse%20Words%20in%20a%20String/README.md
 * 本版依据题面独立实现
 */
public class LT0151ReverseWordsInAString {
    public String reverseWords(String s) {
        return new Method1.Solution().reverseWords(s);
    }

    public String reverseWordsV2(String s) {
        return new Method2.Solution().reverseWords(s);
    }

    public String reverseWordsV3(String s) {
        return new Method3.Solution().reverseWords(s);
    }

    /**
     * 解法 1 · 单词边界切分后逆序输出
     * 要反转单词顺序并挤掉多余空格。 $n≤ 10^4$。用双指针扫描，跳过空格后截出每个单词，收集后再整体反转拼接，首尾与词间空格自然消失。 我们可以使用双指针 $i$ 和 $j$，每次找到一个单词，将其添加到结果列表中，最后将结果列表反转，再拼接成字符串即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0151.Reverse%20Words%20in%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String reverseWords(String s) {
                // 要反转单词顺序并挤掉多余空格。 n\le 10^4。用双指针扫描，跳过空格后截出每个单词，收集后再整体反转拼接，首尾与词间空格自然消失。
                List<String> words = new ArrayList<>();
                int n = s.length();
                for (int i = 0; i < n;) {
                    while (i < n && s.charAt(i) == ' ') {
                        ++i;
                    }
                    // 1. 边界自测  令 i 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (i < n) {
                        StringBuilder t = new StringBuilder();
                        int j = i;
                        while (j < n && s.charAt(j) != ' ') {
                            t.append(s.charAt(j++));
                        }
                        // 2. 样例 1 中，观察本行执行后 words 的变化（节选）  ["the"] → ["the","sky"] → ["the","sky","is"] → ["the","sky","is","blue"]。
                        words.add(t.toString());
                        i = j;
                    }
                }
                Collections.reverse(words);
                return String.join(" ", words);
            }
        }
    }

    /**
     * 解法 2 · 从右向左扫描，直接按目标顺序拼接
     * 从右端跳过空格，向左找到单词开头后直接写入输出。写词之前按是否已有输出决定要不要加一个空格。
     * 时间 O(n)，结果缓冲 O(n)。
     * 本版依据题面独立实现
     */
    public static class Method2 {
        public static class Solution {
            public String reverseWords(String s){
                int r=s.length();StringBuilder out=new StringBuilder();
                while(r>0){while(r>0&&s.charAt(r-1)==' ')r--;if(r==0)break;
                    int l=r;while(l>0&&s.charAt(l-1)!=' ')l--;
                    if(out.length()>0)out.append(' ');out.append(s,l,r);r=l;}
                return out.toString();
            }
        }
    }

    /**
     * 解法 3 · 整串反转，再逐词反转并压紧空格
     * 整串反转后，词的次序已经正确，只有内部字符方向和多余空格需要修复。写入游标始终不超过读取游标。
     * 时间 O(n)。C++ 在值参数缓冲区原地处理，Java/Python 的可变字符副本占 O(n)。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution {
            public String reverseWords(String s){
                char[] a=new StringBuilder(s).reverse().toString().toCharArray();int i=0,w=0;
                while(i<a.length){while(i<a.length&&a[i]==' ')i++;if(i==a.length)break;
                    if(w>0)a[w++]=' ';int left=w;
                    while(i<a.length&&a[i]!=' ')a[w++]=a[i++];
                    for(int l=left,r=w-1;l<r;l++,r--){char t=a[l];a[l]=a[r];a[r]=t;}}
                return new String(a,0,w);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(151, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":151,\"name\":\"reverseWords\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"the sky is blue\"],\"expected\":\"blue is sky the\"},{\"inputs\":[\"  hello world  \"],\"expected\":\"world hello\"},{\"inputs\":[\"a good   example\"],\"expected\":\"example good a\"}]}";
}
