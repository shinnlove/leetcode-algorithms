// LeetCode 31 · 下一个排列 / Next Permutation · Medium
// 02_双指针 / 01_相向与同向指针 · 全局 #128
// https://leetcode.cn/problems/next-permutation/
// 两次遍历、贪心、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0031.Next%20Permutation/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/next-permutation.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 两次遍历
// 若生成全部排列再取当前序列的后继，时间复杂度为 $O(n!)$。 $n ≤ 100$，无法通过，且题目要求原地修改、仅使用常数额外空间。 我们并不需要全集，只需字典序中紧邻的下一个。下一个排列必须严格大于当前序列，且改动应尽量靠右、幅度尽量小。 注意到，最长降序后缀已经是该段能排出的最大形态；它左侧的 $nums[i]$ 才是需要抬高的枢轴。后缀里刚好比 $nums[i]$ 大的数位于最右侧，交换后再将后缀翻成升序，改动便落在最右边。若整段均为降序，则不存在更大的排列，反转即回到最小排列。 我们先从后往前遍历数组 $nums$，找到第一个满足 $nums[i] \lt nums[i + 1]$ 的位置 $i$，那么 $nums[i]$ 就是我们需要交换的元素，而 $nums[i + 1]$ 到 $nums[n - 1]$ 的元素是一个降序序列。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0031.Next%20Permutation/README.md
namespace method1 {
class Solution {
public:
    void nextPermutation(vector<int>& nums) {
        int n = nums.size();
        int i = n - 2;
        while (~i && nums[i] >= nums[i + 1]) {
            --i;
        }
        if (~i) {
            for (int j = n - 1; j > i; --j) {
                if (nums[j] > nums[i]) {
                    swap(nums[i], nums[j]);
                    break;
                }
            }
        }
        reverse(nums.begin() + i + 1, nums.end());
    }
};
}

// 解法 2 · 贪心
// To find the next lexicographically greater permutation, we need to make the smallest possible change that increases the array's value. The key insight is to find the rightmost position where we can make an increase. Scan from right to left to find the first element that is smaller than its right neighbor. This element (call it `pivot`) can be swapped with something larger to get a bigger permutation. We then find the smalle…
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/next-permutation.md
namespace method2 {
class Solution {
public:
    void nextPermutation(vector<int>& nums) {
        int n = nums.size();
        int i = n - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }
        if (i >= 0) {
            int j = n - 1;
            while (nums[j] <= nums[i]) {
                j--;
            }
            swap(nums[i], nums[j]);
        }
        int l = i + 1, r = n - 1;
        while (l < r) {
            swap(nums[l++], nums[r--]);
        }
    }
};
}

// 解法 3 · 枚举所有候选
// The most straightforward approach generates all permutations of the array, sorts them in lexicographic order, finds the current permutation in that sorted list, and returns the next one. If we are at the last permutation, we wrap around to the first. This approach is extremely inefficient for large arrays since the number of permutations is n!, but it demonstrates the concept of what "next permutation" means.
// 时间: O(n! * n) 空间: O(n! * n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/next-permutation.md
namespace method3 {
class Solution {
public:
    void nextPermutation(vector<int>& nums) {
        auto perms = permute(nums);
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(perms.begin(), perms.end());
        for (int i = 0; i < perms.size(); i++) {
            if (perms[i] == nums) {
                auto& next = perms[(i + 1) % perms.size()];
                nums = next;
                return;
            }
        }
    }

private:
    vector<vector<int>> permute(vector<int> nums) {
        sort(nums.begin(), nums.end());
        vector<vector<int>> res;
        vector<int> path;
        vector<bool> used(nums.size(), false);
        function<void()> dfs = [&]() {
            if (path.size() == nums.size()) {
                res.push_back(path);
                return;
            }
            for (int i = 0; i < nums.size(); i++) {
                if (used[i]) continue;
                if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;
                used[i] = true;
                path.push_back(nums[i]);
                dfs();
                path.pop_back();
                used[i] = false;
            }
        };
        dfs();
        return res;
    }
};
}

using Solution = method1::Solution;
