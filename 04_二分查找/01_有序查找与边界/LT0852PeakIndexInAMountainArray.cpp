// LeetCode 852 · 山脉数组的峰顶索引 / Peak Index in a Mountain Array · Medium
// 04_二分查找 / 01_有序查找与边界 · 全局 #357
// https://leetcode.cn/problems/peak-index-in-a-mountain-array/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0852.Peak%20Index%20in%20a%20Mountain%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 按斜率二分峰顶
// 数组保证先严格上升再严格下降，求峰下标。线性扫描可行，但 $n≤ 10^5$ 且题目暗示对数时间。峰左侧 $arr[i]<arr[i+1]$，右侧相反。 在 $[1,n-2]$ 上二分：若 $arr[mid]>arr[mid+1]$ 则峰在左半（含 $mid$），否则在右半。收缩后左端点即峰。
// 时间 O(log n)，辅助 O(1)。每次排除一半候选下标。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0852.Peak%20Index%20in%20a%20Mountain%20Array/README.md
namespace method1 {
class Solution {
public:
    int peakIndexInMountainArray(vector<int>& arr) {
        int left = 1, right = arr.size() - 2;
        while (left < right) {
            int mid = (left + right) >> 1;
            if (arr[mid] > arr[mid + 1])
                right = mid;
            else
                left = mid + 1;
        }
        return left;
    }
};
}

using Solution = method1::Solution;
