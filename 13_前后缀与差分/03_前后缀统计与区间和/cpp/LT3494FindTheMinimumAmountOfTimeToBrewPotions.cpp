// LeetCode 3494 · 酿造药水需要的最少总时间 / Find the Minimum Amount of Time to Brew Potions · Medium
// 配套笔记  ../LT_3494_前后缀与差分_酿造药水需要的最少总时间.md
// 手算样例 1（参数列表 → 参考结果）  [[1,5,2,4],[5,1,4,2]] → 110
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #828
// https://leetcode.cn/problems/find-the-minimum-amount-of-time-to-brew-potions/
// 递推
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3494.Find%20the%20Minimum%20Amount%20of%20Time%20to%20Brew%20Potions/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递推
// 巫师流水线酿药水，药水必须连续传下去，下一名立刻开工。 $n,m≤ 5000$，状态是「上一瓶各巫师的完成时刻」。 当前瓶的开始时刻不能早于本人做完上一瓶，也不能早于上一名刚做完本瓶。正向扫一遍得到本瓶总完成时间。 由于中间不能等待，各巫师的完成时刻可由最后一名倒推： $f[i]=f[i+1]-skill[i+1]· x$。处理完所有瓶后 $f[n-1]$ 即答案。 我们定义 $f[i]$ 表示巫师 $i$ 完成上一瓶药水的时间。 对于当前的药水 $x$，我们需要计算每个巫师完成该药水的时间。定义 $tot$ 表示当前药水完成的时间，初始时 $tot = 0$。 对于每个巫师 $i$，他开始处理当前药水的时间为 $max(tot, f[i])$，处理该药水需要的时间为 $skill[i] × mana[x]$，因此他完成该药水的时间为 $max(tot, f[i]) + skill[i] × mana[x]$。我们更新 $tot$ 为该值。
// 时间复杂度 O(nm)，空间复杂度 O(n)。其中 n 和 m 分别为巫师和药水的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3494.Find%20the%20Minimum%20Amount%20of%20Time%20to%20Brew%20Potions/README.md
namespace method1 {
class Solution {
public:
    long long minTime(vector<int>& skill, vector<int>& mana) {
        int n = skill.size();
        vector<long long> f(n);
        for (int x : mana) {
            long long tot = 0;
            for (int i = 0; i < n; ++i) {
                tot = max(tot, f[i]) + 1LL * skill[i] * x;
            }
            f[n - 1] = tot;
            for (int i = n - 2; i >= 0; --i) {
                f[i] = f[i + 1] - 1LL * skill[i + 1] * x;
            }
        }
        return f[n - 1];
    }
};
}

// 解法 2 · 前缀和
// 时间 O(nm)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3494.%20Find%20the%20Minimum%20Amount%20of%20Time%20to%20Brew%20Potions
namespace method2 {
class Solution {
 public:
  long long minTime(vector<int>& skill, vector<int>& mana) {
    long sumSkill = accumulate(skill.begin(), skill.end(), 0L);
    long prevWizardDone = sumSkill * mana[0];

    for (int j = 1; j < mana.size(); ++j) {
      long prevPotionDone = prevWizardDone;
      for (int i = skill.size() - 2; i >= 0; --i) {
        // start time for wizard i brewing potion j
        // = max(end time for wizard i brewing potion j - 1,
        //       the earliest start time for wizard i + 1 brewing potion j
        //       (coming from previous iteration)
        //       - time for wizard i brewing potion j)
        prevPotionDone -= static_cast<long>(skill[i + 1]) * mana[j - 1];
        prevWizardDone =
            max(prevPotionDone,
                prevWizardDone - static_cast<long>(skill[i]) * mana[j]);
      }
      prevWizardDone += sumSkill * mana[j];
    }

    return prevWizardDone;
  }
};
}

using Solution = method1::Solution;
