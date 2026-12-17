// LeetCode 771 · 宝石与石头 / Jewels and Stones · Easy
// 配套笔记  ../LT_0771_数组与哈希_宝石与石头.md
// 集合成员查询。
// 手算样例 1（参数列表 → 参考结果）  ["aA","aAAbbbb"] → 3
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #408
// https://leetcode.cn/problems/jewels-and-stones/
// 哈希表或数组
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0771.Jewels%20and%20Stones/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表或数组
// 先从 s[c] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
// 统计石头里有多少属于宝石。长度 $50$，把宝石放进集合后对每块石头查询。大小写视为不同。 我们可以先用一个哈希表或数组 $s$ 记录所有宝石的类型。然后遍历所有石头，如果当前石头是宝石，就将答案加一。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
// 时间复杂度 O(m+n)，空间复杂度 O(／\Sigma／)。其中 m 和 n 分别是字符串 jewels 和 stones 的长度，而 \Sigma 是字符集，本题中字符集为所有大小写英文字母的集合。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0771.Jewels%20and%20Stones/README.md
namespace method1 {
class Solution {
public:
    int numJewelsInStones(string jewels, string stones) {
        int s[128] = {0};
        for (char c : jewels) {
            s[c] = 1;
        }
        int ans = 0;
        for (char c : stones) {
            // 本轮对 ans 的贡献是 s[c]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += s[c];
        }
        return ans;
    }
};
}

// 解法 2 · 哈希集合
// 时间 O(／jewels／ + ／stones／)，空间 O(／jewels／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/771.%20Jewels%20and%20Stones
namespace method2 {
class Solution {
 public:
  int numJewelsInStones(string jewels, string stones) {
    int ans = 0;
    unordered_set<char> jewelsSet(jewels.begin(), jewels.end());

    for (const char stone : stones)
      if (jewelsSet.contains(stone))
        ++ans;

    return ans;
  }
};
}

using Solution = method1::Solution;
