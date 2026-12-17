package com.shinnlove.springall.algorithm.leetcode.string_17.encoding;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 13 · 罗马数字转整数 / Roman to Integer · Easy
 * 配套笔记  ../LT_0013_字符串专项_罗马数字转整数.md
 * 较小数字在较大数字左侧时相减。
 * 手算样例 1（参数列表 → 参考结果）  ["III"] → 3
 * 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
 * 17_字符串专项 / 03_解析与编码 · 全局 #84
 * https://leetcode.cn/problems/roman-to-integer/
 * 哈希表 + 模拟、优先消费六个减法双字符、按千百十个位的合法串贪心消耗
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0013.Roman%20to%20Integer/README.md
 * 本版依据题面独立实现
 */
public class LT0013RomanToInteger {
    public int romanToInt(String s) {
        return new Method1.Solution().romanToInt(s);
    }

    public int romanToIntV2(String s) {
        return new Method2.Solution().romanToInt(s);
    }

    public int romanToIntV3(String s) {
        return new Method3.Solution().romanToInt(s);
    }

    /**
     * 解法 1 · 哈希表 + 模拟
     * 从左到右扫描，遇到 $IV$、 $IX$ 等六种减法组合再特殊处理，其余字符直接累加，在 $|s| ≤ 15$ 的范围内可以接受，但特例容易遗漏。 一个字符应当减去，当且仅当它比右侧相邻字符小；末位永远是加。因此不必枚举那六种组合。我们可以用哈希表记录每个字符的数值，从左到右比较相邻两位以决定正负，最后补上末位即可。 我们先用哈希表 $d$ 记录每个字符对应的数值，然后从左到右遍历字符串 $s$，如果当前字符对应的数值小于右边字符对应的数值，则减去当前字符对应的数值，否则加上当前字符对应的数值。
     * 时间复杂度 O(n)，空间复杂度 O(m)。其中 n 和 m 分别为字符串 s 的长度和字符集的大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0013.Roman%20to%20Integer/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int romanToInt(String s) {
                String cs = "IVXLCDM";
                int[] vs = {1, 5, 10, 50, 100, 500, 1000};
                Map<Character, Integer> d = new HashMap<>();
                for (int i = 0; i < vs.length; ++i) {
                    // 样例 1 中，观察本行执行后 d 的变化（节选）  {I:1} → {V:5,I:1} → {V:5,X:10,I:1} → {V:5,X:10,I:1,L:50}。
                    d.put(cs.charAt(i), vs[i]);
                }
                int n = s.length();
                int ans = d.get(s.charAt(n - 1));
                for (int i = 0; i < n - 1; ++i) {
                    int sign = d.get(s.charAt(i)) < d.get(s.charAt(i + 1)) ? -1 : 1;
                    ans += sign * d.get(s.charAt(i));
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 优先消费六个减法双字符
     * 从左到右先检查 IV、IX、XL、XC、CD、CM，有匹配就一次消费两字符。其余位置按单字符计值。
     * 时间 O(n)，辅助 O(1)，规则表大小固定。
     * 本版依据题面独立实现
     */
    public static class Method2 {
        public static class Solution {
            public int romanToInt(String s){
                String symbols="IVXLCDM";int[] single={1,5,10,50,100,500,1000};
                Map<String,Integer> pairs=Map.of("IV",4,"IX",9,"XL",40,"XC",90,"CD",400,"CM",900);
                int sum=0;for(int i=0;i<s.length();){Integer pair=i+1<s.length()?pairs.get(s.substring(i,i+2)):null;
                    if(pair!=null){sum+=pair;i+=2;}else sum+=single[symbols.indexOf(s.charAt(i++))];}
                return sum;
            }
        }
    }

    /**
     * 解法 3 · 按千百十个位的合法串贪心消耗
     * 题面保证输入合法。按 M、CM、D 等从大到小匹配前缀，消耗一个前缀就累加对应值。规则顺序保证每次匹配最长的当前数位。
     * 时间 O(13n)，辅助 O(1)，13 是固定的符号数。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution {
            public int romanToInt(String s){
                String[] t={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
                int[] v={1000,900,500,400,100,90,50,40,10,9,5,4,1};int pos=0,sum=0;
                for(int j=0;j<t.length;j++)while(s.startsWith(t[j],pos)){sum+=v[j];pos+=t[j].length();}return sum;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(13, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":13,\"name\":\"romanToInt\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"III\"],\"expected\":3},{\"inputs\":[\"LVIII\"],\"expected\":58},{\"inputs\":[\"MCMXCIV\"],\"expected\":1994},{\"inputs\":[\"CDXLIV\"],\"expected\":444}]}";
}
