// LeetCode 781 · 森林中的兔子 / Rabbits in Forest · Medium
// 配套笔记  ../LT_0781_贪心_森林中的兔子.md
// 手算样例 1（参数列表 → 参考结果）  [[1,1,2]] → 5
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #734
// https://leetcode.cn/problems/rabbits-in-forest/
// 贪心 + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0781.Rabbits%20in%20Forest/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 哈希表
// 回答 $x$ 表示该颜色共有 $x+1$ 只。不同回答不能同色；相同回答可以分到若干组，每组最多 $x+1$ 只。 要人数最少，同答 $x$ 的 $v$ 只兔子应尽量填满大小为 $x+1$ 的组，组数为 $⌈ v/(x+1)⌉$。 计数后对每种 $x$ 累加组数乘组大小。 根据题目描述，回答相同的兔子，可能属于同一种颜色，而回答不同的兔子，不可能属于同一种颜色。 因此，我们用一个哈希表 $cnt$ 记录每种回答出现的次数。对于每种回答 $x$ 及其出现次数 $v$，我们按照每种颜色有 $x + 1$ 只兔子的原则，计算出兔子的最少数量，并将其加入答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 answers 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0781.Rabbits%20in%20Forest/README.md
namespace method1 {
class Solution {
public:
    int numRabbits(vector<int>& answers) {
        unordered_map<int, int> cnt;
        for (int x : answers) {
            // cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[x];
        }
        int ans = 0;
        for (auto& [x, v] : cnt) {
            int group = x + 1;
            ans += (v + group - 1) / group * group;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
