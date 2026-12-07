// LeetCode 1539 · 第 k 个缺失的正整数 / Kth Missing Positive Number · Easy
// 04_二分查找 / 01_有序查找与边界 · 全局 #225
// https://leetcode.cn/problems/kth-missing-positive-number/
// 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1539.Kth%20Missing%20Positive%20Number/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 有序正数组中求第 $k$ 个缺失正整数。线性扫描在 $n$ 与 $k$ 同阶时可行，但缺失个数 $arr[i]-i-1$ 随 $i$ 单调，适合二分。 若 $arr[0]>k$，答案就是 $k$。否则二分第一个「缺失数 $≥ k$」的位置 $left$，其左侧 $arr[left-1]$ 处已缺失 $arr[left-1]-(left-1)-1$ 个，再向后补 $k$ 与该值的差即可。 arr[i]-(i+1) 是到当前位置为止缺少的正整数数量。找该数量第一次达到 k 的位置，再由前一位置与剩余缺失数计算答案；也可化简为 left+k。
// 时间 O(log n)，辅助空间 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1539.Kth%20Missing%20Positive%20Number/README.md
namespace method1 {
class Solution {
public:
    int findKthPositive(vector<int>& arr, int k) {
        if (arr[0] > k) return k;
        int left = 0, right = arr.size();
        while (left < right) {
            int mid = (left + right) >> 1;
            if (arr[mid] - mid - 1 >= k)
                right = mid;
            else
                left = mid + 1;
        }
        return arr[left - 1] + k - (arr[left - 1] - (left - 1) - 1);
    }
};
}

using Solution = method1::Solution;
