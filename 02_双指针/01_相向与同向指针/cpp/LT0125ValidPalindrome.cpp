// LeetCode 125 · 验证回文串 / Valid Palindrome · Easy
// 02_双指针 / 01_相向与同向指针 · 全局 #58
// https://leetcode.cn/problems/valid-palindrome/
// 双指针、过滤并反转后整体比较、用显式栈比较过滤后的前后半段
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0125.Valid%20Palindrome/README.md
// 本版依据题面独立实现
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 判断忽略大小写与非字母数字后的串是否回文。先筛出合法字符再反转比较， $n ≤ 2× 10^5$ 时间可以，但要额外 $O(n)$ 空间。 回文只需对称位置相等。两端指针同时向中间走：遇到非法字符就跳过，合法字符则忽略大小写比较。一次扫描、常数空间即可。 我们用双指针 $i$ 和 $j$ 分别指向字符串 $s$ 的两端，接下来循环以下过程，直至 $i ≥ j$： 1. 如果 $s[i]$ 不是字母或数字，指针 $i$ 右移一位，继续下一次循环； 1. 如果 $s[j]$ 不是字母或数字，指针 $j$ 左移一位，继续下一次循环； 1. 如果 $s[i]$ 和 $s[j]$ 的小写形式不相等，返回 `false`； 1. 否则，指针 $i$ 右移一位，指针 $j$ 左移一位，继续下一次循环。 循环结束，返回 `true`。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0125.Valid%20Palindrome/README.md
namespace method1 {
class Solution {
public:
    bool isPalindrome(string s) {
        int i = 0, j = s.size() - 1;
        while (i < j) {
            if (!isalnum(s[i])) {
                ++i;
            } else if (!isalnum(s[j])) {
                --j;
            } else if (tolower(s[i]) != tolower(s[j])) {
                return false;
            } else {
                ++i;
                --j;
            }
        }
        return true;
    }
};
}

// 解法 2 · 过滤并反转后整体比较
// 一次过滤出字母数字并折叠为小写。对照反序列，保留中间字符串便于调试。
// 时间 O(n)，辅助 O(n)。
// 本版依据题面独立实现
namespace method2 {
class Solution {
public:
    bool isPalindrome(string s){
        string a;for(unsigned char c:s)if(isalnum(c))a+=tolower(c);
        return equal(a.begin(),a.end(),a.rbegin());
    }
};
}

// 解法 3 · 用显式栈比较过滤后的前后半段
// 先统计有效字符数，再顺序扫描。前半段入栈，奇数长度跳过正中间的有效字符，后半段逐个与栈顶核对。
// 时间 O(n)，辅助 O(n)。
// 本版依据题面独立实现
namespace method3 {
class Solution {
public:
    bool isPalindrome(string s){
        int n=count_if(s.begin(),s.end(),[](unsigned char c){return isalnum(c);});vector<char> a;int i=0;
        for(unsigned char x:s){if(!isalnum(x))continue;char c=tolower(x);
            if(i<n/2)a.push_back(c);else if(i>=(n+1)/2){if(a.back()!=c)return false;a.pop_back();}i++;}
        return true;
    }
};
}

using Solution = method1::Solution;
