// LeetCode 1013 · 将数组分成和相等的三个部分 / Partition Array Into Three Parts With Equal Sum · Easy
// 配套笔记  ../LT_1013_贪心_将数组分成和相等的三个部分.md
// 手算样例 1（参数列表 → 参考结果）  [[0,2,1,-6,6,-7,9,1,2,0,1]] → true
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1652
// https://leetcode.cn/problems/partition-array-into-three-parts-with-equal-sum/
// 遍历求和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1013.Partition%20Array%20Into%20Three%20Parts%20With%20Equal%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历求和
// 枚举两处切割点使三段和相等需要 $O(n^2)$，数组长度通常达 $10^4$ 量级，应当避免双重扫描。三段相等当且仅当总和能被 $3$ 整除，且存在至少三段各自累加到 $s=sum/3$。 从左到右累加，每达到一次 $s$ 就重置并计数。多出来的段可以并入最后一部分，因此计数不少于 $3$ 即可，而不必恰好切在两个固定下标。 先判断总和模 $3$，再用一次遍历维护当前段和与段数。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1013.Partition%20Array%20Into%20Three%20Parts%20With%20Equal%20Sum/README.md
namespace method1 {
class Solution {
public:
    bool canThreePartsEqualSum(vector<int>& arr) {
        int s = accumulate(arr.begin(), arr.end(), 0);
        if (s % 3) {
            return false;
        }
        s /= 3;
        int cnt = 0, t = 0;
        for (int x : arr) {
            t += x;
            if (t == s) {
                t = 0;
                cnt++;
            }
        }
        return cnt >= 3;
    }
};
}

using Solution = method1::Solution;
