// LeetCode 420 · 强密码检验器 / Strong Password Checker · Hard
// 配套笔记  ../LT_0420_贪心_强密码检验器.md
// 手算样例 1（参数列表 → 参考结果）  ["a"] → 5
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1104
// https://leetcode.cn/problems/strong-password-checker/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0420.Strong%20Password%20Checker/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 按连续段、长度和字符类修正密码
// 强密码同时约束长度、字符种类与连续三段。插入、删除、替换对三类缺口的收益不同，不能只算一种操作。 按长度分类： $n<6$ 时插入既补长度也补种类； $6≤ n≤ 20$ 时用替换拆开长度为 $3$ 的连续段，并与缺的种类取最大； $n>20$ 必须先删除，且优先删掉「长度 $\bmod 3=0$」的连续段，因为一次删除就能少一次替换。 分类讨论把互相耦合的三种操作拆开，使每种长度只处理当时真正必需的修改。
// 固定字符种类，统计重复段并计算删除与替换。时间 O(n)，计数辅助 O(1)，若保存全部段长则为 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0420.Strong%20Password%20Checker/README.md
namespace method1 {
class Solution {
public:
    int strongPasswordChecker(string password) {
        int types = countTypes(password);
        int n = password.size();
        if (n < 6) return max(6 - n, 3 - types);
        // 边界自测  令 n 恰好等于 20，仍会进入这一分支。若改变比较符号，最小反例是什么？
        if (n <= 20) {
            int replace = 0, cnt = 0;
            char prev = '~';
            for (char& curr : password) {
                if (curr == prev)
                    ++cnt;
                else {
                    replace += cnt / 3;
                    cnt = 1;
                    prev = curr;
                }
            }
            replace += cnt / 3;
            return max(replace, 3 - types);
        }
        int replace = 0, remove = n - 20;
        int remove2 = 0;
        int cnt = 0;
        char prev = '~';
        for (char& curr : password) {
            if (curr == prev)
                ++cnt;
            else {
                if (remove > 0 && cnt >= 3) {
                    if (cnt % 3 == 0) {
                        --remove;
                        --replace;
                    } else if (cnt % 3 == 1)
                        ++remove2;
                }
                replace += cnt / 3;
                cnt = 1;
                prev = curr;
            }
        }
        if (remove > 0 && cnt >= 3) {
            if (cnt % 3 == 0) {
                --remove;
                --replace;
            } else if (cnt % 3 == 1)
                ++remove2;
        }
        replace += cnt / 3;

        int use2 = min(min(replace, remove2), remove / 2);
        replace -= use2;
        remove -= use2 * 2;

        int use3 = min(replace, remove / 3);
        replace -= use3;
        remove -= use3 * 3;
        return (n - 20) + max(replace, 3 - types);
    }

    int countTypes(string& s) {
        int a = 0, b = 0, c = 0;
        for (char& ch : s) {
            if (islower(ch))
                a = 1;
            else if (isupper(ch))
                b = 1;
            else if (isdigit(ch))
                c = 1;
        }
        return a + b + c;
    }
};
}

using Solution = method1::Solution;
