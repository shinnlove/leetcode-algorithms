// LeetCode 1331 · 数组序号转换 / Rank Transform of an Array · Easy
// 配套笔记  ../LT_1331_数组与哈希_数组序号转换.md
// 离散化后输出排名。
// 手算样例 1（参数列表 → 参考结果）  [[40,10,20,30]] → [4,1,2,3]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #454
// https://leetcode.cn/problems/rank-transform-of-an-array/
// 离散化、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1331.Rank%20Transform%20of%20an%20Array/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1331.%20Rank%20Transform%20of%20an%20Array
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 离散化
// 把每个值换成从 $1$ 起的名次，相等则同名。直接对原数组两两比较是平方级， $n ≤ 10^5$。名次只取决于去重后的有序位置：排序去重得到 $t$，再对每个 $x$ 二分其在 $t$ 中的秩。 我们先复制一个数组 $t$，然后对其进行排序并去重，得到一个长度为 $m$ 且严格单调递增的数组。 然后我们遍历原数组 $arr$，对于其中的每个元素 $x$，我们利用二分查找得到 $x$ 在 $t$ 中的位置，那么该位置加一就是 $x$ 的排名。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1331.Rank%20Transform%20of%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    vector<int> arrayRankTransform(vector<int>& arr) {
        vector<int> t = arr;
        // 直接重排 t 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(t.begin(), t.end());
        t.erase(unique(t.begin(), t.end()), t.end());
        vector<int> ans;
        for (int x : arr) {
            // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            ans.push_back(upper_bound(t.begin(), t.end(), x) - t.begin());
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1331.%20Rank%20Transform%20of%20an%20Array
namespace method2 {
class Solution {
 public:
  vector<int> arrayRankTransform(vector<int>& arr) {
    vector<int> sortedArr(arr);
    unordered_map<int, int> rank;

    // 直接重排 sortedArr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    ranges::sort(sortedArr);

    for (const int a : sortedArr)
      if (!rank.contains(a))
        rank[a] = rank.size() + 1;

    for (int& a : arr)
      a = rank[a];

    return arr;
  }
};
}

// 解法 3 · 排序、哈希集合
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/rank-transform-of-an-array.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

class Solution {
public:
    vector<int> arrayRankTransform(vector<int>& arr) {
        set<int> lookup{arr.cbegin(), arr.cend()};
        unordered_map<int, int> rank;
        for (const auto& v : lookup) {
            rank[v] = rank.size() + 1;
        }
        vector<int> result;
        transform(arr.cbegin(), arr.cend(), back_inserter(result),
                  [&rank](const auto& v) {
                      return rank[v];
                  });
        return result;
    }
};
}

using Solution = method1::Solution;
