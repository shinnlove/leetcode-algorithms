// LeetCode 1010 · 总持续时间可被 60 整除的歌曲 / Pairs of Songs With Total Durations Divisible by 60 · Medium
// 配套笔记  ../LT_1010_数组与哈希_总持续时间可被_60_整除的歌曲.md
// 手算样例 1（参数列表 → 参考结果）  [[30,20,150,100,40]] → 3
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #978
// https://leetcode.cn/problems/pairs-of-songs-with-total-durations-divisible-by-60/
// 数学 + 计数、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1010.Pairs%20of%20Songs%20With%20Total%20Durations%20Divisible%20by%2060/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1010.%20Pairs%20of%20Songs%20With%20Total%20Durations%20Divisible%20by%2060
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学 + 计数
// 枚举所有无序对判断时长之和是否整除 $60$，在 $n≤ 6× 10^4$ 时为平方级。配对只依赖对 $60$ 取模后的余数。 若 $x=a\bmod 60$，则与之匹配的余数是 $y=(60-x)\bmod 60$。对每个已出现的 $y$ 计数，即可在读入当前歌时累加合法对数。 用长度为 $60$ 的计数表边遍历边查询再更新，避免把同一首歌与自己配对，时间和余数域均为线性。 如果一个数对 $(a, b)$ 之和能被 $60$ 整除，即 $(a + b) \bmod 60 = 0$，那么 $(a \bmod 60 + b \bmod 60) \bmod 60 = 0$，不妨记 $x=a \bmod 60$, $y = b \bmod 60$，那么有 $(x + y) \bmod 60 = 0$，即 $y=(60 - x) \bmod 60$。 因此，我们可以遍历歌曲列表，用一个长度为 $60$ 的数组 $cnt$ 记录每个余数 $x$ 出现的次数。
// 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 是歌曲列表的长度；而 C 是余数的可能取值，这里 C=60。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1010.Pairs%20of%20Songs%20With%20Total%20Durations%20Divisible%20by%2060/README.md
namespace method1 {
class Solution {
public:
    int numPairsDivisibleBy60(vector<int>& time) {
        int cnt[60]{};
        int ans = 0;
        for (int x : time) {
            x %= 60;
            int y = (60 - x) % 60;
            // 本轮对 ans 的贡献是 cnt[y]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cnt[y];
            ++cnt[x];
        }
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 固定长度窗口或固定模数，遍历 O(n)，额外状态数固定，辅助 O(1)。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1010.%20Pairs%20of%20Songs%20With%20Total%20Durations%20Divisible%20by%2060
namespace method2 {
class Solution {
 public:
  int numPairsDivisibleBy60(vector<int>& time) {
    int ans = 0;
    vector<int> count(60);

    for (int t : time) {
      t %= 60;
      ans += count[(60 - t) % 60];
      // count 以 t 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      ++count[t];
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
