// LeetCode 2840 · 判断通过操作能否让字符串相等 II / Check if Strings Can be Made Equal With Operations II · Medium
// 配套笔记  ../LT_2840_字符串专项_判断通过操作能否让字符串相等_II.md
// 手算样例 1（参数列表 → 参考结果）  ["abcdba","cabdab"] → true
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1864
// https://leetcode.cn/problems/check-if-strings-can-be-made-equal-with-operations-ii/
// 计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2840.Check%20if%20Strings%20Can%20be%20Made%20Equal%20With%20Operations%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 操作仍只能交换同奇偶下标，与上一题相同，只是长度更大。偶数位与奇数位各自可任意重排，两组计数相等即可。
// 时间复杂度 O(n + ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 \Sigma 是字符集。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2840.Check%20if%20Strings%20Can%20be%20Made%20Equal%20With%20Operations%20II/README.md
namespace method1 {
class Solution {
public:
    bool checkStrings(string s1, string s2) {
        vector<vector<int>> cnt(2, vector<int>(26, 0));
        for (int i = 0; i < s1.size(); ++i) {
            // cnt 以 i & 1][s1[i] - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[i & 1][s1[i] - 'a'];
            --cnt[i & 1][s2[i] - 'a'];
        }
        for (int i = 0; i < 26; ++i) {
            if (cnt[0][i] || cnt[1][i]) {
                return false;
            }
        }
        return true;
    }
};
}

// 解法 2 · 哈希计数
// 有一个更强的结论：改成 $j-i=2$，也是一样的。 既然可以交换相距为 $2$ 的字符，那么相距为 $4$ 的字符可以通过多次交换实现。例如 $x-y-z$ 变成 $y-x-z$ 变成 $y-z-x$ 变成 $z-y-x$。 依此类推，所有相距为偶数的字符都可以随意交换。 所以只需要看下标为偶数的字符个数是否都一样，以及下标为奇数的字符个数是否都一样。
// 时间复杂度：O(n+／\Sigma／)，其中 n 是 s_1 的长度，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(／\Sigma／)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/112/b/README.md
namespace method2 {
class Solution {
public:
    bool checkStrings(string s1, string s2) {
        int cnt1[2][26]{}, cnt2[2][26]{};
        for (int i = 0; i < s1.length(); i++) {
            // cnt1 以 i % 2][s1[i] - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt1[i % 2][s1[i] - 'a']++;
            cnt2[i % 2][s2[i] - 'a']++;
        }
        return memcmp(cnt1, cnt2, sizeof(cnt1)) == 0;
    }
};
}

using Solution = method1::Solution;
