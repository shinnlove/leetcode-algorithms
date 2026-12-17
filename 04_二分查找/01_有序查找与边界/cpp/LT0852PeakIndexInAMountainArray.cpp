// LeetCode 852 · 山脉数组的峰顶索引 / Peak Index in a Mountain Array · Medium
// 配套笔记  ../LT_0852_二分查找_山脉数组的峰顶索引.md
// 山脉单峰，判断上升下降即可。
// 手算样例 1（参数列表 → 参考结果）  [[0,1,0]] → 1
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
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
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (left + right) >> 1;
            if (arr[mid] > arr[mid + 1])
                // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid;
            else
                // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1;
        }
        return left;
    }
};
}

using Solution = method1::Solution;
