// LeetCode 2109 · 向字符串添加空格 / Adding Spaces to a String · Medium
// 02_双指针 / 01_相向与同向指针 · 全局 #895
// https://leetcode.cn/problems/adding-spaces-to-a-string/
// 双指针、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2109.Adding%20Spaces%20to%20a%20String/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2109.%20Adding%20Spaces%20to%20a%20String
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 要在给定下标处插入空格且保持原相对顺序。若每次对字符串做插入，后面字符反复移动，总代价可达二次。 $spaces$ 已递增，与 $s$ 的下标同步扫描即可在线性时间内决定每个位置是否先写空格。 用指针 $j$ 指向下一个空格位置，遍历 $s$ 时若当前下标等于 $spaces[j]$ 则先追加空格，再追加字符，最后拼接。 我们可以用双指针 $i$ 和 $j$ 分别指向字符串 $s$ 和数组 $spaces$ 的头部，然后从头到尾遍历字符串 $s$，当 $i$ 等于 $spaces[j]$ 时，我们往结果字符串中添加一个空格，然后 $j$ 自增 $1$。接下来，我们将 $s[i]$ 添加到结果字符串中，然后 $i$ 自增 $1$。继续这个过程，直到遍历完字符串 $s$。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是字符串 s 和数组 spaces 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2109.Adding%20Spaces%20to%20a%20String/README.md
namespace method1 {
class Solution {
public:
    string addSpaces(string s, vector<int>& spaces) {
        string ans = "";
        for (int i = 0, j = 0; i < s.size(); ++i) {
            if (j < spaces.size() && i == spaces[j]) {
                ans += ' ';
                ++j;
            }
            ans += s[i];
        }
        return ans;
    }
};
}


using Solution = method1::Solution;
