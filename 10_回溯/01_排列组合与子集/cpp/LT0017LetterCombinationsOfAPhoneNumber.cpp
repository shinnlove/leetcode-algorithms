// LeetCode 17 · 电话号码的字母组合 / Letter Combinations of a Phone Number · Medium
// 配套笔记  ../LT_0017_回溯_电话号码的字母组合.md
// 每位选择对应字母，按位置递归。
// 手算样例 1（参数列表 → 参考结果）  ["23"] → ["ad","ae","af","bd","be","bf","cd","ce","cf"]
// 自测  区分按下标选择与按值去重。画出前两层，确认同一路径是否允许再次选择当前元素。
// 10_回溯 / 01_排列组合与子集 · 全局 #64
// https://leetcode.cn/problems/letter-combinations-of-a-phone-number/
// 遍历、DFS、按混合进制直接解码第 k 个组合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0017.Letter%20Combinations%20of%20a%20Phone%20Number/README.md
// 本版依据题面独立实现
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历
// 数字长度 $n ≤ 4$，答案至多 $4^n$ 种，枚举全部组合在复杂度上可以接受。本质是若干字母集合的笛卡尔积；若手写 $n$ 层循环，则 $n$ 不固定时无法写出。 从空串出发，每读入一位数字，就把当前所有前缀与该位对应字母再拼接一遍，得到新的前缀表。这相当于按层展开笛卡尔积。因此用数组保存数字到字母的映射，从只含空串的列表出发逐位扩展；输入为空时返回空列表。 我们先用一个数组或者哈希表存储每个数字对应的字母，然后遍历每个数字，将其对应的字母与之前的结果进行组合，得到新的结果。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
// 时间复杂度 O(4^n)，空间复杂度 O(4^n)。其中 n 是输入数字的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0017.Letter%20Combinations%20of%20a%20Phone%20Number/README.md
namespace method1 {
class Solution {
public:
    vector<string> letterCombinations(string digits) {
        if (digits.empty()) {
            return {};
        }
        vector<string> d = {"abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        vector<string> ans = {""};
        for (auto& i : digits) {
            string s = d[i - '2'];
            vector<string> t;
            for (auto& a : ans) {
                for (auto& b : s) {
                    t.push_back(a + b);
                }
            }
            ans = move(t);
        }
        return ans;
    }
};
}

// 解法 2 · DFS
// 以 dfs(i + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 方法一已经能枚举全部答案，但每一层都新开一张前缀表，中间字符串占用的空间始终是 $O(4^n)$。 若只沿一条路径向下走、走完再回溯，额外空间可以压到 $O(n)$，即递归深度与路径长度。为此按下标深度优先搜索：选定当前数字的一个字母后推进，返回时撤销选择。答案集合不变，只是生成方式从按层扩展改为一条路径走到底。 我们可以使用深度优先搜索的方法，枚举所有可能的字母组合。假设当前已经产生了一部分字母组合，但是还有一些数字没有被穷举到，此时我们取出下一个数字所对应的字母，然后依次枚举这个数字所对应的每一个字母，将它们添加到前面已经产生的字母组合后面，形成所有可能的组合。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
// 时间复杂度 O(4^n)，空间复杂度 O(n)。其中 n 是输入数字的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0017.Letter%20Combinations%20of%20a%20Phone%20Number/README.md
namespace method2 {
class Solution {
public:
    vector<string> letterCombinations(string digits) {
        if (digits.empty()) {
            return {};
        }
        vector<string> d = {"abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        vector<string> ans;
        string t;
        function<void(int)> dfs = [&](int i) {
            if (i >= digits.size()) {
                ans.push_back(t);
                return;
            }
            for (auto& c : d[digits[i] - '2']) {
                t.push_back(c);
                dfs(i + 1);
                t.pop_back();
            }
        };
        dfs(0);
        return ans;
    }
};
}

// 解法 3 · 按混合进制直接解码第 k 个组合
// 每个按键对应一个进制，数字 7、9 的进制是 4。把序号在各位进制下依次取余就能得到整组字符，无需维护搜索树的中间层。
// 令 d 为位数，P 为全部组合数。时间 O(dP)，逐个答案的暂存 O(d)，返回 O(dP)。
// 本版依据题面独立实现
namespace method3 {
class Solution {
public:
    vector<string> letterCombinations(string digits){
        vector<string>keys={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"},result;
        if(digits.empty())return result;int size=1;for(char c:digits)size*=keys[c-'0'].size();
        for(int t=0;t<size;t++){int n=t;string s;for(char c:digits){auto& k=keys[c-'0'];s+=k[n%k.size()];n/=k.size();}result.push_back(s);}return result;
    }
};
}

using Solution = method1::Solution;
