// LeetCode 1460 · 通过翻转子数组使两个数组相等 / Make Two Arrays Equal by Reversing Subarrays · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #1900
// https://leetcode.cn/problems/make-two-arrays-equal-by-reversing-subarrays/
// 排序、计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1460.Make%20Two%20Arrays%20Equal%20by%20Reversing%20Subarrays/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 任意子数组翻转等价于可以任意重排。 $n≤ 1000$，两数组排序后相等当且仅当能互变。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1460.Make%20Two%20Arrays%20Equal%20by%20Reversing%20Subarrays/README.md
namespace method1 {
class Solution {
public:
    bool canBeEqual(vector<int>& target, vector<int>& arr) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(target.begin(), target.end());
        sort(arr.begin(), arr.end());
        return target == arr;
    }
};
}

// 解法 2 · 计数
// 方法一花费 $O(n log n)$。值域仅为 $1$～ $1000$，比较频次即可，线性判定。
// 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是数组 arr 的长度，而 M 是数组元素的范围，本题中 M = 1001。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1460.Make%20Two%20Arrays%20Equal%20by%20Reversing%20Subarrays/README.md
namespace method2 {
class Solution {
public:
    bool canBeEqual(vector<int>& target, vector<int>& arr) {
        vector<int> cnt1(1001);
        vector<int> cnt2(1001);
        for (int& v : target) {
            ++cnt1[v];
        }
        for (int& v : arr) {
            ++cnt2[v];
        }
        return cnt1 == cnt2;
    }
};
}

using Solution = method1::Solution;
