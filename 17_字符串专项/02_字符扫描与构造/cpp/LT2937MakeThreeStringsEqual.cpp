// LeetCode 2937 · 使三个字符串相等 / Make Three Strings Equal · Easy
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1966
// https://leetcode.cn/problems/make-three-strings-equal/
// 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2937.Make%20Three%20Strings%20Equal/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 每次只能删某一串的最后一个字符，最终三串相等当且仅当它们共享一段非空公共前缀，且该前缀即最终串。枚举前缀长度 $i$：三位字符首次分叉时，前缀只能到 $i$。 $i=0$ 则无法得到非空相等串。否则删除次数为总长减去 $3i$。若一直相等，则取最短串长度。 $n ≤ 100$，一次对齐扫描即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为三个字符串的最小长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2937.Make%20Three%20Strings%20Equal/README.md
namespace method1 {
class Solution {
public:
    int findMinimumOperations(string s1, string s2, string s3) {
        int s = s1.size() + s2.size() + s3.size();
        int n = min({s1.size(), s2.size(), s3.size()});
        for (int i = 0; i < n; ++i) {
            if (!(s1[i] == s2[i] && s2[i] == s3[i])) {
                return i == 0 ? -1 : s - 3 * i;
            }
        }
        return s - 3 * n;
    }
};
}

using Solution = method1::Solution;
