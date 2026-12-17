// LeetCode 459 · 重复的子字符串 / Repeated Substring Pattern · Easy
// 配套笔记  ../LT_0459_字符串专项_重复的子字符串.md
// 整个字符串能否由更短单元重复构成。
// 手算样例 1（参数列表 → 参考结果）  ["abab"] → true
// 自测  试一组前后缀重合的模式。匹配失败时，有哪些已匹配的字符仍可复用？
// 17_字符串专项 / 04_模式匹配 · 全局 #380
// https://leetcode.cn/problems/repeated-substring-pattern/
// 双倍字符串
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0459.Repeated%20Substring%20Pattern/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双倍字符串
// 判断 $s$ 是否由某一真前缀重复而成。枚举前缀长度并比较是 $O(n^2)$。 构造 $s+s$，从下标 $1$ 起查找 $s$：若第一次出现的位置小于 $n$，说明 $s$ 在拼接串内部对齐，即存在周期。 查找从 $1$ 开始是为了避开开头的平凡匹配；位置等于 $n$ 表示只在正中间对齐，没有更小周期。 若长度为 $n$ 的字符串 $s$ 由 $m$ 个重复子串组成，将 $s$ 拼接在自身上，得到字符串 $ss$，长度为 $2n$，此时若从下标 $1$ 开始查找 $s$，那么查找到的下标一定小于 $s$ 的长度。 若长度为 $n$ 的字符串 $s$ 不由重复子串组成，将 $s$ 拼接在自身上，得到字符串 $ss$，长度为 $2n$，此时若从下标 $1$ 开始查找 $s$，那么查找到的下标一定等于 $s$ 的长度。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0459.Repeated%20Substring%20Pattern/README.md
namespace method1 {
class Solution {
public:
    bool repeatedSubstringPattern(string s) {
        return (s + s).find(s, 1) < s.size();
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/repeated-substring-pattern.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

// KMP solution.
class Solution {
public:
    bool repeatedSubstringPattern(string str) {
        vector<int> prefix = getPrefix(str);
        return prefix.back() != -1 &&
               (prefix.back() + 1) % (str.length() - prefix.back() - 1) == 0;
    }

private:
    vector<int> getPrefix(const string& pattern) {
        vector<int> prefix(pattern.length(), -1);
        int j = -1;
        for (int i = 1; i < pattern.length(); ++i) {
            while (j > -1 && pattern[j + 1] != pattern[i]) {
                j = prefix[j];
            }
            if (pattern[j + 1] == pattern[i]) {
                ++j;
            }
            prefix[i] = j;
        }
        return prefix;
    }
};
}

// 解法 3 · 递归调用实现
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/ShusenTang/LeetCode/blob/17fdd4c39a37f2466eac3e1059f6485e0397371e/solutions/459.%20Repeated%20Substring%20Pattern.md
namespace method3 {
class Solution {
private:
    // bool isOK(string s, const int &sub_len){
    //     for(int i = 0; i < sub_len; i++){
    //         for(int j = 1; j < s.size() / sub_len; j++)
    //             if(s[j * sub_len + i] != s[(j-1) * sub_len + i]) return false;
    //     }
    //     return true;
    // }
    bool isOK(string s, const int &sub_len){ // 这种写法比上面的更简洁貌似也更快
        for(int i = 1; i < s.size() / sub_len; i++)
            if(s.substr(i * sub_len, sub_len) != s.substr(0, sub_len)) return false;
        return true;
    }
public:
    bool repeatedSubstringPattern(string s) {
        for(int i = 1; i <= s.size() / 2; i++){
            if(s.size() % i != 0) continue;
            if(isOK(s, i)) return true;
        }
        return false;
    }
};
}

using Solution = method1::Solution;
