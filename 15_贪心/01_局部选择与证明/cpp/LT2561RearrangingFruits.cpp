// LeetCode 2561 · 重排水果 / Rearranging Fruits · Hard
// 配套笔记  ../LT_2561_贪心_重排水果.md
// 手算样例 1（参数列表 → 参考结果）  [[4,2,2,2],[1,4,1,2]] → 1
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #807
// https://leetcode.cn/problems/rearranging-fruits/
// 贪心 + 构造
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2561.Rearranging%20Fruits/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 构造
// 交换两篮中的水果使两边多重集相同，一次代价为二者较小值。先对每个取值做差：一侧多出的必须与另一侧多出的对换。差为奇数则无解。 需要换出的水果按值排序后，较小的一半应与较大的一半配对。直接交换代价是较小者本身；也可借全局最小水果 $mi$ 中转两次，代价 $2mi$。对较小一半取 $min(x,2mi)$ 之和。 我们可以先将两个数组中共有的元素去掉，对于剩下的每个数字，其出现的次数必须为偶数，否则无法构造出相同的数组。不妨记去除共有元素后，两数组分别为 $a$ 和 $b$。 接下来，我们考虑如何进行交换。 如果我们要交换 $a$ 中最小的数，那么我们要在 $b$ 中找到最大的数，与其进行交换；同理，如果我们要交换 $b$ 中最小的数，那么我们要在 $a$ 中找到最大的数，与其进行交换。可以通过排序来实现。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2561.Rearranging%20Fruits/README.md
namespace method1 {
class Solution {
public:
    long long minCost(vector<int>& basket1, vector<int>& basket2) {
        int n = basket1.size();
        unordered_map<int, int> cnt;
        for (int i = 0; i < n; ++i) {
            // 1. cnt 以 basket1[i] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[basket1[i]]++;
            cnt[basket2[i]]--;
        }
        int mi = 1 << 30;
        vector<int> nums;
        for (auto& [x, v] : cnt) {
            if (v % 2) {
                return -1;
            }
            for (int i = abs(v) / 2; i; --i) {
                nums.push_back(x);
            }
            // 2. mi 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
            mi = min(mi, x);
        }
        // 3. 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        ranges::sort(nums);
        int m = nums.size();
        long long ans = 0;
        for (int i = 0; i < m / 2; ++i) {
            ans += min(nums[i], mi * 2);
        }
        return ans;
    }
};
}

// 解法 2 · 排序、哈希计数
// 时间 Quickselect: O(n), Sort: O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2561.%20Rearranging%20Fruits
namespace method2 {
class Solution {
 public:
  long long minCost(vector<int>& basket1, vector<int>& basket2) {
    vector<int> swapped;
    unordered_map<int, int> count;

    for (const int b : basket1)
      // 1. count 以 b 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      ++count[b];

    for (const int b : basket2)
      // 2. count 以 b 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
      --count[b];

    for (const auto& [num, freq] : count) {
      if (freq % 2 != 0)
        return -1;
      for (int i = 0; i < abs(freq) / 2; ++i)
        swapped.push_back(num);
    }

    const int minNum = min(ranges::min(basket1), ranges::min(basket2));
    const auto midIt = swapped.begin() + swapped.size() / 2;
    nth_element(swapped.begin(), midIt, swapped.end());
    return accumulate(swapped.begin(), midIt, 0L, [minNum](long acc, int num) {
      return acc + min(2 * minNum, num);
    });
  }
};
}

using Solution = method1::Solution;
