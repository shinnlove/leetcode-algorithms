// LeetCode 2578 · 最小和分割 / Split With Minimum Sum · Easy
// 配套笔记  ../LT_2578_贪心_最小和分割.md
// 手算样例 1（参数列表 → 参考结果）  [4325] → 59
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1418
// https://leetcode.cn/problems/split-with-minimum-sum/
// 计数 + 贪心、排序 + 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2578.Split%20With%20Minimum%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数 + 贪心
// 把 $num$ 的数位分成两个整数，使二者之和最小。高位应尽量小，故较小的数位应轮流放到两个数的高位。 统计 $0$– $9$ 的次数后，从小到大交替接到两个数的末尾，等价于让两个数的位数尽量接近且高位都尽量小。
// 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为 num 的位数；而 C 为 num 中不同数字的个数，本题中 C ≤ 10。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2578.Split%20With%20Minimum%20Sum/README.md
namespace method1 {
class Solution {
public:
    int splitNum(int num) {
        int cnt[10]{};
        int n = 0;
        for (; num; num /= 10) {
            // 1. cnt 以 num % 10 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[num % 10];
            ++n;
        }
        int ans[2]{};
        for (int i = 0, j = 0; i < n; ++i) {
            while (cnt[j] == 0) {
                ++j;
            }
            // 2. cnt 以 j 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            --cnt[j];
            ans[i & 1] = ans[i & 1] * 10 + j;
        }
        return ans[0] + ans[1];
    }
};
}

// 解法 2 · 排序 + 贪心
// 方法一用手写计数保证线性。位数至多十位，排序字符串后取偶数位与奇数位分别拼成两个整数，分配规则相同，实现更短。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为 num 的位数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2578.Split%20With%20Minimum%20Sum/README.md
namespace method2 {
class Solution {
public:
    int splitNum(int num) {
        string s = to_string(num);
        // 先确定 s 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        sort(s.begin(), s.end());
        int ans[2]{};
        for (int i = 0; i < s.size(); ++i) {
            ans[i & 1] = ans[i & 1] * 10 + s[i] - '0';
        }
        return ans[0] + ans[1];
    }
};
}

// 解法 3 · 排序, 贪心
// 时间 O(mlogm), m = O(logn)，空间 O(m)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/split-with-minimum-sum.cpp
namespace method3 {
// Time:  O(mlogm), m = O(logn)
// Space: O(m)

// sort, greedy
class Solution {
public:
    int splitNum(int num) {
        vector<int> sorted_num;
        for (; num; num /= 10)  {
            sorted_num.emplace_back(num % 10);
        }
        sort(begin(sorted_num), end(sorted_num));
        int result = 0;
        for (int i = 0; i < size(sorted_num); ++i) {
            if (i % 2 == size(sorted_num) % 2) {
                result *= 10;
            }
            result += sorted_num[i];
        }
        return result;
    }
};
}

using Solution = method1::Solution;
