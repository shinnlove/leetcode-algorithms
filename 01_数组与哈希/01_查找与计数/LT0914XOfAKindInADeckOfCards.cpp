// LeetCode 914 · 卡牌分组 / X of a Kind in a Deck of Cards · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #1353
// https://leetcode.cn/problems/x-of-a-kind-in-a-deck-of-cards/
// 最大公约数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0914.X%20of%20a%20Kind%20in%20a%20Deck%20of%20Cards/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 最大公约数
// 要把牌分成若干组，每组张数相同且组内牌面相同，组大小 $X≥ 2$。 $X$ 必须整除每一种牌的张数，故 $X$ 是所有频次的公约数。求这些频次的 $\gcd$，判断是否不小于 $2$。
// 时间复杂度 O(n log M)，空间复杂度 O(n + log M)。其中 n 和 M 分别是数组 deck 的长度和数组 deck 中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0914.X%20of%20a%20Kind%20in%20a%20Deck%20of%20Cards/README.md
namespace method1 {
class Solution {
public:
    bool hasGroupsSizeX(vector<int>& deck) {
        unordered_map<int, int> cnt;
        for (int x : deck) {
            ++cnt[x];
        }
        int g = cnt[deck[0]];
        for (auto& [_, x] : cnt) {
            g = gcd(g, x);
        }
        return g >= 2;
    }
};
}

// 解法 2 · 哈希计数
// 代码使用递归调用。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n * (logn)^2)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/x-of-a-kind-in-a-deck-of-cards.cpp
namespace method2 {
// Time:  O(n * (logn)^2)
// Space: O(n)

class Solution {
public:
    bool hasGroupsSizeX(vector<int>& deck) {
        unordered_map<int, int> count;
        for (const auto& i : deck) {
            ++count[i];
        }
        int result = 0;
        for (const auto& kvp : count) {
            result = gcd(result, kvp.second);
        }
        return result > 1;
    }

private:
    int gcd(int a, int b) {
        while (b != 0) {
            int tmp = b;
            b = a % b;
            a = tmp;
        }
        return a;
    }
};
}

using Solution = method1::Solution;
