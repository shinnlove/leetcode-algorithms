package com.shinnlove.springall.algorithm.leetcode.backtracking_10.combinations;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 17 · 电话号码的字母组合 / Letter Combinations of a Phone Number · Medium
 * 配套笔记  ../LT_0017_回溯_电话号码的字母组合.md
 * 每位选择对应字母，按位置递归。
 * 手算样例 1（参数列表 → 参考结果）  ["23"] → ["ad","ae","af","bd","be","bf","cd","ce","cf"]
 * 自测  区分按下标选择与按值去重。画出前两层，确认同一路径是否允许再次选择当前元素。
 * 10_回溯 / 01_排列组合与子集 · 全局 #64
 * https://leetcode.cn/problems/letter-combinations-of-a-phone-number/
 * 遍历、DFS、按混合进制直接解码第 k 个组合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0017.Letter%20Combinations%20of%20a%20Phone%20Number/README.md
 * 本版依据题面独立实现
 */
public class LT0017LetterCombinationsOfAPhoneNumber {
    public List<String> letterCombinations(String digits) {
        return new Method1.Solution().letterCombinations(digits);
    }

    public List<String> letterCombinationsV2(String digits) {
        return new Method2.Solution().letterCombinations(digits);
    }

    public List<String> letterCombinationsV3(String digits) {
        return new Method3.Solution().letterCombinations(digits);
    }

    /**
     * 解法 1 · 遍历
     * 数字长度 $n ≤ 4$，答案至多 $4^n$ 种，枚举全部组合在复杂度上可以接受。本质是若干字母集合的笛卡尔积；若手写 $n$ 层循环，则 $n$ 不固定时无法写出。 从空串出发，每读入一位数字，就把当前所有前缀与该位对应字母再拼接一遍，得到新的前缀表。这相当于按层展开笛卡尔积。因此用数组保存数字到字母的映射，从只含空串的列表出发逐位扩展；输入为空时返回空列表。 我们先用一个数组或者哈希表存储每个数字对应的字母，然后遍历每个数字，将其对应的字母与之前的结果进行组合，得到新的结果。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
     * 时间复杂度 O(4^n)，空间复杂度 O(4^n)。其中 n 是输入数字的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0017.Letter%20Combinations%20of%20a%20Phone%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> letterCombinations(String digits) {
                // 数字长度 n \le 4，答案至多 4^n 种，枚举全部组合在复杂度上可以接受。本质是若干字母集合的笛卡尔积；若手写 n 层循环，则 n 不固定时无法写出。 从空串出发，每读入一位数字，就把当前所有前缀与该位对应字母再拼接一遍，得到新的前缀表。这相当于按层展开笛卡尔积。因此用数组保存数字到字母的映射，从只含空串的列表出发逐位扩展；输入为空时返回空列表。
                List<String> ans = new ArrayList<>();
                if (digits.length() == 0) {
                    return ans;
                }
                ans.add("");
                String[] d = new String[] {"abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
                for (char i : digits.toCharArray()) {
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  "abc" → "def"。
                    String s = d[i - '2'];
                    List<String> t = new ArrayList<>();
                    for (String a : ans) {
                        for (String b : s.split("")) {
                            t.add(a + b);
                        }
                    }
                    ans = t;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 方法一已经能枚举全部答案，但每一层都新开一张前缀表，中间字符串占用的空间始终是 $O(4^n)$。 若只沿一条路径向下走、走完再回溯，额外空间可以压到 $O(n)$，即递归深度与路径长度。为此按下标深度优先搜索：选定当前数字的一个字母后推进，返回时撤销选择。答案集合不变，只是生成方式从按层扩展改为一条路径走到底。 我们可以使用深度优先搜索的方法，枚举所有可能的字母组合。假设当前已经产生了一部分字母组合，但是还有一些数字没有被穷举到，此时我们取出下一个数字所对应的字母，然后依次枚举这个数字所对应的每一个字母，将它们添加到前面已经产生的字母组合后面，形成所有可能的组合。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
     * 时间复杂度 O(4^n)，空间复杂度 O(n)。其中 n 是输入数字的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0017.Letter%20Combinations%20of%20a%20Phone%20Number/README.md
     */
    public static class Method2 {
        public static class Solution {
            private final String[] d = {"abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
            private String digits;
            private List<String> ans = new ArrayList<>();
            private StringBuilder t = new StringBuilder();

            public List<String> letterCombinations(String digits) {
                // 方法一已经能枚举全部答案，但每一层都新开一张前缀表，中间字符串占用的空间始终是 O(4^n)。 若只沿一条路径向下走、走完再回溯，额外空间可以压到 O(n)，即递归深度与路径长度。为此按下标深度优先搜索：选定当前数字的一个字母后推进，返回时撤销选择。答案集合不变，只是生成方式从按层扩展改为一条路径走到底。
                if (digits.length() == 0) {
                    return ans;
                }
                this.digits = digits;
                dfs(0);
                return ans;
            }

            private void dfs(int i) {
                if (i >= digits.length()) {
                    ans.add(t.toString());
                    return;
                }
                // 样例 1 中，观察本行执行后 s 的变化（节选）  "abc" → "def" → "def" → "def"。
                String s = d[digits.charAt(i) - '2'];
                for (char c : s.toCharArray()) {
                    t.append(c);
                    dfs(i + 1);
                    t.deleteCharAt(t.length() - 1);
                }
            }
        }
    }

    /**
     * 解法 3 · 按混合进制直接解码第 k 个组合
     * 每个按键对应一个进制，数字 7、9 的进制是 4。把序号在各位进制下依次取余就能得到整组字符，无需维护搜索树的中间层。
     * 令 d 为位数，P 为全部组合数。时间 O(dP)，逐个答案的暂存 O(d)，返回 O(dP)。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution {
            public List<String> letterCombinations(String digits){
                String[] keys={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};List<String> result=new ArrayList<>();
                if(digits.isEmpty())return result;int size=1;
                for(char c:digits.toCharArray())size*=keys[c-'0'].length();
                for(int t=0;t<size;t++){int n=t;StringBuilder word=new StringBuilder();
                    for(char c:digits.toCharArray()){String k=keys[c-'0'];word.append(k.charAt(n%k.length()));n/=k.length();}
                    result.add(word.toString());}return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(17, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":17,\"name\":\"letterCombinations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"23\"],\"expected\":[\"ad\",\"ae\",\"af\",\"bd\",\"be\",\"bf\",\"cd\",\"ce\",\"cf\"]},{\"inputs\":[\"2\"],\"expected\":[\"a\",\"b\",\"c\"]}]}";
}
