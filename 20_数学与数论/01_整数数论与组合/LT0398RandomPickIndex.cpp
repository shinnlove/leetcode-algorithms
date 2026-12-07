// LeetCode 398 · 随机数索引 / Random Pick Index · Medium
// 20_数学与数论 / 01_整数数论与组合 · 全局 #691
// https://leetcode.cn/problems/random-pick-index/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0398.Random%20Pick%20Index/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 按目标出现位置取样
// 在数组中等概率返回 $target$ 的一个下标。预处理下标列表需 $O(n)$ 空间。水塘抽样按流式处理。 扫到第 $n$ 个匹配时以 $1/n$ 替换答案下标。不存全部位置。
// 若采用水塘抽样，每次查询 O(n)、一次扫描额外 O(1)；保存原始数组需要 O(n)。若预存下标，建表 O(n)，抽取期望 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0398.Random%20Pick%20Index/README.md
namespace method1 {
class Solution {
public:
    vector<int> nums;

    Solution(vector<int>& nums) {
        this->nums = nums;
    }

    int pick(int target) {
        int n = 0, ans = 0;
        for (int i = 0; i < nums.size(); ++i) {
            if (nums[i] == target) {
                ++n;
                int x = 1 + rand() % n;
                if (n == x) ans = i;
            }
        }
        return ans;
    }
};

/**
 * Your Solution object will be instantiated and called as such:
 * Solution* obj = new Solution(nums);
 * int param_1 = obj->pick(target);
 */
}

using Solution = method1::Solution;
