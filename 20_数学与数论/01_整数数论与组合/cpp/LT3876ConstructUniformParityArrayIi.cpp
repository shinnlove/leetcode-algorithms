// LeetCode 3876 · 构造奇偶一致的数组 II / Construct Uniform Parity Array II · Medium
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1368
// https://leetcode.cn/problems/construct-uniform-parity-array-ii/
// 脑筋急转弯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3876.Construct%20Uniform%20Parity%20Array%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 脑筋急转弯
// 与 I 类似，但差必须为正。全同奇偶仍可直接复制。 若要得到全奇，须用更大的相反奇偶元去减。最小奇数若小于某个偶数，则该偶数无法变成正的奇数差，也不能保持偶数而使全体变奇。 因此当存在偶数小于最小奇数时失败，否则可构造。 无奇数则已全偶，直接成功。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums1 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3876.Construct%20Uniform%20Parity%20Array%20II/README.md
namespace method1 {
class Solution {
public:
    bool uniformArray(vector<int>& nums1) {
        int mn = INT_MAX;
        for (int x : nums1) {
            if (x % 2 == 1) {
                mn = min(mn, x);
            }
        }
        for (int x : nums1) {
            if (x % 2 == 0 && mn != INT_MAX && x < mn) {
                return false;
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;
