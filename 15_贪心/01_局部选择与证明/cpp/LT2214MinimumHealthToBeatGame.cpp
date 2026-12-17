// LeetCode 2214 · 通关游戏所需的最低生命值 / Minimum Health to Beat Game · Medium
// 15_贪心 / 01_局部选择与证明 · 全局 #1820
// https://leetcode.cn/problems/minimum-health-to-beat-game/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2214.Minimum%20Health%20to%20Beat%20Game/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 按顺序承受全部伤害，生命必须在每一回合后仍为正；护甲只能用在一回合，把该回合伤害变为 $max(0, d-armor)$。若枚举护甲用在哪一回合，需要 $O(n)$ 次前缀比较， $n$ 可以接受，但结论可以一次求出。 不使用护甲时，所需生命为全部伤害之和再加 $1$。护甲能减免的量不超过自身耐久，也不超过该回合伤害，因此减免上限是 $min(max(damage), armor)$。把它用在伤害最大的那一回合，即可少准备这么多生命。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 damage 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2214.Minimum%20Health%20to%20Beat%20Game/README.md
namespace method1 {
class Solution {
public:
    long long minimumHealth(vector<int>& damage, int armor) {
        long long s = 0;
        int mx = damage[0];
        for (int& v : damage) {
            s += v;
            mx = max(mx, v);
        }
        return s - min(mx, armor) + 1;
    }
};
}

// 解法 2 · 前缀和
// 完整实现位于本题的 C++ 文件。返回处 `return 1 + sum - min(maxDamage, armor)` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2214.%20Minimum%20Health%20to%20Beat%20Game
namespace method2 {
class Solution {
 public:
  long long minimumHealth(vector<int>& damage, int armor) {
    const long sum = accumulate(damage.begin(), damage.end(), 0L);
    const int maxDamage = ranges::max(damage);
    return 1 + sum - min(maxDamage, armor);
  }
};
}

using Solution = method1::Solution;
