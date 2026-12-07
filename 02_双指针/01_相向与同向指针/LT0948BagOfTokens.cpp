// LeetCode 948 · 令牌放置 / Bag of Tokens · Medium
// 02_双指针 / 01_相向与同向指针 · 全局 #870
// https://leetcode.cn/problems/bag-of-tokens/
// 贪心 + 排序 + 双指针、BFS、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0948.Bag%20of%20Tokens/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/948.%20Bag%20of%20Tokens
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 排序 + 双指针
// 小令牌换分、大令牌换能量，求过程中分数最大值。应花最少能量换分、在必要时用分换回最多能量。排序后左指针买最便宜的，能量不够且仍有分时右指针卖掉最贵的，并持续记录分数峰值。 令牌的使用方法有两种，一种是消耗能量得到分数，一种是消耗分数得到能量。显然，我们应该消耗尽可能少的能量来得到尽可能多的分数。 因此，我们可以将令牌按照消耗能量的多少进行排序，然后使用双指针，一个指针从左向右遍历，一个指针从右向左遍历，每次遍历都尽可能地消耗能量得到分数，然后更新最大分数。如果当前能量不足以消耗当前令牌，那么我们就尝试使用分数来消耗当前令牌，如果分数不足以消耗当前令牌，那么我们就停止遍历。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是令牌的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0948.Bag%20of%20Tokens/README.md
namespace method1 {
class Solution {
public:
    int bagOfTokensScore(vector<int>& tokens, int power) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(tokens.begin(), tokens.end());
        int ans = 0, score = 0;
        for (int i = 0, j = tokens.size() - 1; i <= j;) {
            if (power >= tokens[i]) {
                power -= tokens[i++];
                ans = max(ans, ++score);
            } else if (score > 0) {
                power += tokens[j--];
                --score;
            } else {
                break;
            }
        }
        return ans;
    }
};
}

// 解法 2 · BFS、排序
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(sort)，空间 O(sort)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/948.%20Bag%20of%20Tokens
namespace method2 {
class Solution {
 public:
  int bagOfTokensScore(vector<int>& tokens, int power) {
    int ans = 0;
    int score = 0;
    int i = 0;                  // the index of the smallest token
    int j = tokens.size() - 1;  // the index of the largest token

    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    ranges::sort(tokens);

    while (i <= j && (power >= tokens[i] || score)) {
      while (i <= j && power >= tokens[i]) {
        // Play the smallest face up.
        power -= tokens[i++];
        ++score;
      }
      ans = max(ans, score);
      if (i <= j && score) {
        // Play the largest face down.
        power += tokens[j--];
        --score;
      }
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
