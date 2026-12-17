// LeetCode 581 · 最短无序连续子数组 / Shortest Unsorted Continuous Subarray · Medium
// 配套笔记  ../LT_0581_双指针_最短无序连续子数组.md
// 找必须排序的最小边界。
// 手算样例 1（参数列表 → 参考结果）  [[2,6,4,8,10,9,15]] → 5
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #304
// https://leetcode.cn/problems/shortest-unsorted-continuous-subarray/
// 排序、维护左侧最大值和右侧最小值
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0581.Shortest%20Unsorted%20Continuous%20Subarray/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 最短无序子数组排序后应使整个数组有序。把数组排序再与原数组比较，两端第一个不同的位置就是要排序的区间。 $n ≤ 10^4$，排序可以接受。若两端从未错位则数组已有序，长度为 $0$。 我们可以先对数组进行排序，然后比较排序后的数组和原数组，找到最左边和最右边不相等的位置，它们之间的长度就是我们要找的最短无序连续子数组的长度。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0581.Shortest%20Unsorted%20Continuous%20Subarray/README.md
namespace method1 {
class Solution {
public:
    int findUnsortedSubarray(vector<int>& nums) {
        vector<int> arr = nums;
        // 先把 arr 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(arr.begin(), arr.end());
        int l = 0, r = arr.size() - 1;
        while (l <= r && arr[l] == nums[l]) {
            l++;
        }
        while (l <= r && arr[r] == nums[r]) {
            r--;
        }
        return r - l + 1;
    }
};
}

// 解法 2 · 维护左侧最大值和右侧最小值
// 排序多花了对数因子。从左扫，一旦当前值小于左侧最大值，它就必须落入待排序区间，右端点持续更新；从右扫则用右侧最小值更新左端点。 两端初值为 $-1$，若右端从未更新则返回 $0$。线性两遍，空间常数。 我们可以从左到右遍历数组，维护一个最大值 $mx$，如果当前值小于 $mx$，说明当前值不在正确的位置上，我们更新右边界 $r$ 为当前位置。同理，我们可以从右到左遍历数组，维护一个最小值 $mi$，如果当前值大于 $mi$，说明当前值不在正确的位置上，我们更新左边界 $l$ 为当前位置。在初始化时，我们将 $l$ 和 $r$ 都初始化为 $-1$，如果 $l$ 和 $r$ 都没有被更新，说明数组已经有序，返回 $0$，否则返回 $r - l + 1$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0581.Shortest%20Unsorted%20Continuous%20Subarray/README.md
namespace method2 {
class Solution {
public:
    int findUnsortedSubarray(vector<int>& nums) {
        const int inf = 1e9;
        int n = nums.size();
        int l = -1, r = -1;
        int mi = inf, mx = -inf;
        for (int i = 0; i < n; ++i) {
            // 边界自测  令 mx 恰好等于 nums[i]，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (mx > nums[i]) {
                r = i;
            } else {
                mx = nums[i];
            }
            if (mi < nums[n - i - 1]) {
                l = n - i - 1;
            } else {
                mi = nums[n - i - 1];
            }
        }
        return r == -1 ? 0 : r - l + 1;
    }
};
}

using Solution = method1::Solution;
