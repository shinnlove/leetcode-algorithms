// LeetCode 2048 · 下一个更大的数值平衡数 / Next Greater Numerically Balanced Number · Medium
// 配套笔记  ../LT_2048_回溯_下一个更大的数值平衡数.md
// 手算样例 1（参数列表 → 参考结果）  [1] → 22
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1239
// https://leetcode.cn/problems/next-greater-numerically-balanced-number/
// 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2048.Next%20Greater%20Numerically%20Balanced%20Number/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// $n ≤ 10^6$，下一个平衡数不超过 $1224444$，从 $n+1$ 逐个检验可行。平衡指数字 $d$ 若出现则恰出现 $d$ 次。 对每个 $x$ 统计十进制各位频次，检查非零频次是否等于该数字本身。`count` 递增直到命中。
// 时间复杂度 O(M - n)，空间复杂度 O(1)。其中 M = 1224444。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2048.Next%20Greater%20Numerically%20Balanced%20Number/README.md
namespace method1 {
class Solution {
public:
    int nextBeautifulNumber(int n) {
        for (int x = n + 1;; ++x) {
            int cnt[10]{};
            for (int y = x; y > 0; y /= 10) {
                ++cnt[y % 10];
            }
            bool ok = true;
            for (int y = x; y > 0; y /= 10) {
                if (y % 10 != cnt[y % 10]) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                return x;
            }
        }
    }
};
}

// 解法 2 · 二分查找、排序、哈希集合
// 时间 O(logc) = O(1)，空间 O(c) = O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/next-greater-numerically-balanced-number.cpp
namespace method2 {
// Time:  O(logc) = O(1)
// Space: O(c) = O(1)

class Solution {
public:
    int nextBeautifulNumber(int n) {
        // precomputed by generating all balanced's permutations in solution2
        static const vector<int> candidates =  {
                 1,     22,    122,    212,    221,    333  , 1333,   3133,   3313,   3331,
              4444,  14444,  22333,  23233,  23323,  23332,  32233,  32323,  32332,  33223,
             33232,  33322,  41444,  44144,  44414,  44441,  55555, 122333, 123233, 123323,
            123332, 132233, 132323, 132332, 133223, 133232, 133322, 155555, 212333, 213233,
            213323, 213332, 221333, 223133, 223313, 223331, 224444, 231233, 231323, 231332,
            232133, 232313, 232331, 233123, 233132, 233213, 233231, 233312, 233321, 242444,
            244244, 244424, 244442, 312233, 312323, 312332, 313223, 313232, 313322, 321233,
            321323, 321332, 322133, 322313, 322331, 323123, 323132, 323213, 323231, 323312,
            323321, 331223, 331232, 331322, 332123, 332132, 332213, 332231, 332312, 332321,
            333122, 333212, 333221, 422444, 424244, 424424, 424442, 442244, 442424, 442442,
            444224, 444242, 444422, 515555, 551555, 555155, 555515, 555551, 666666, 1224444
        };
        // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        return *upper_bound(cbegin(candidates), cend(candidates), n);
    }   
};
}

// 解法 3 · 双指针
// 时间 O(l * c) = O(1), c is the count of all balanced's permutations, l is the max length of permutations，空间 O(l * b) = O(1), b is the count of balanced
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/next-greater-numerically-balanced-number.cpp
namespace method3 {
class Solution {
public:
    int nextBeautifulNumber(int n) {
        // obtained by manually enumerating min number of permutations in each length
        static const vector<int> balanced = {
            1,
            22,
            122, 333,
            1333, 4444,
            14444, 22333, 55555,
            122333, 155555, 224444, 666666
        };
        const auto& s = to_string(n);
        int result = 1224444;
        for (const auto& i : balanced) {
            auto x = to_string(i);
            if (size(x) < size(s)) {
                continue;
            }
            if (size(x) > size(s)) {
                // result 是滚动维护的历史最小值。新候选 stoi(x) 不能改进时保留原值。
                result = min(result, stoi(x));
                continue;
            }
            while (true) {
                if (x > s) {
                    result = min(result, stoi(x));
                }
                if (!next_permutation(begin(x), end(x))) {
                    break;
                }
            }
        }
        return result;
    }   
};
}

using Solution = method1::Solution;
