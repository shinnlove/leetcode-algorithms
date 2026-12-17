// LeetCode 869 · 重新排序得到 2 的幂 / Reordered Power of 2 · Medium
// 配套笔记  ../LT_0869_数组与哈希_重新排序得到_2_的幂.md
// 手算样例 1（参数列表 → 参考结果）  [1] → true
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #788
// https://leetcode.cn/problems/reordered-power-of-2/
// 枚举、哈希计数、位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0869.Reordered%20Power%20of%202/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/869.%20Reordered%20Power%20of%202
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 判断 $n$ 的数位重排能否得到 $2$ 的幂。 $n≤ 10^9$，全排列最多 $10!$ 且有重复，而 $2^0\ldots 2^{30}$ 只有三十余个。 比较 $n$ 与每个不超过 $10^9$ 的 $2$ 的幂的数位计数是否相同。有一组相同即成功。 我们可以在 $[1, 10^9]$ 的范围内枚举所有的 $2$ 的幂，判断它们的数字组成是否与给定的数字相同。 定义一个函数 $f(x)$，表示数字 $x$ 的数字组成。我们可以将数字 $x$ 转换为一个长度为 $10$ 的数组，或者一个按数字大小排序的字符串。 首先，我们计算给定数字 $n$ 的数字组成 $target = f(n)$。然后，我们枚举 $i$ 从 1 开始，每次将 $i$ 左移一位（相当于乘以 $2$），直到 $i$ 超过 $10^9$。对于每个 $i$，我们计算它的数字组成，并与 $target$ 进行比较。
// 时间复杂度 O(log^2 M)，空间复杂度 O(log M)。其中 M 是本题的输入范围上限 {10}^9。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0869.Reordered%20Power%20of%202/README.md
namespace method1 {
class Solution {
public:
    bool reorderedPowerOf2(int n) {
        string target = f(n);
        for (int i = 1; i <= 1000000000; i <<= 1) {
            if (target == f(i)) {
                return true;
            }
        }
        return false;
    }

private:
    string f(int x) {
        char cnt[10] = {};
        while (x > 0) {
            // cnt 以 x % 10 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[x % 10]++;
            x /= 10;
        }
        return string(cnt, cnt + 10);
    }
};
}

// 解法 2 · 哈希计数、位运算
// 对最多 B 个二次幂比较数位频次，d 为每个数的位数，O(Bd) 时间、固定 10 个计数；保存签名表则为 O(Bd) 空间。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/869.%20Reordered%20Power%20of%202
namespace method2 {
class Solution {
 public:
  bool reorderedPowerOf2(int n) {
    int count = counter(n);

    for (int i = 0; i < 30; ++i)
      if (counter(1 << i) == count)
        return true;

    return false;
  }

 private:
  int counter(int n) {
    int count = 0;

    for (; n > 0; n /= 10)
      count += pow(10, n % 10);

    return count;
  }
};
}

// 解法 3 · 字典统计每位数字出现的次数
// 最初的想法是通过DFS的方式作组合，但是可能会超时。 想到N只有九位数字，那么在这个范围内的2的幂，应该不多。可以看N和这些2的幂是否拥有相同的数字就好了。使用Counter方法，判断N里的数字和2的幂数字是否相同。 python代码如下：
// 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/800-899/869.%20Reordered%20Power%20of%202%20%E9%87%8D%E6%96%B0%E6%8E%92%E5%BA%8F%E5%BE%97%E5%88%B0%202%20%E7%9A%84%E5%B9%82.md
namespace method3 {
class Solution {
public:
    bool reorderedPowerOf2(int N) {
        unordered_map<char, int> c = count(N);
        for (int i = 0; i < 32; ++i) {
            auto counti = count(1 << i);
            if (counti == c)
                return true;
        }
        return false;
    }
    unordered_map<char, int> count(int N) {
        unordered_map<char, int> c;
        while (N != 0) {
            // c 以 N % 10 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++c[N % 10];
            N /= 10;
        }
        return c;
    }
};
}

using Solution = method1::Solution;
