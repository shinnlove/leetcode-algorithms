// LeetCode 2974 · 最小数字游戏 / Minimum Number Game · Easy
// 配套笔记  ../LT_2974_堆与TopK_最小数字游戏.md
// 手算样例 1（参数列表 → 参考结果）  [[5,4,2,3]] → [3,2,5,4]
// 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
// 09_堆与TopK / 04_堆辅助贪心 · 全局 #1112
// https://leetcode.cn/problems/minimum-number-game/
// 模拟 + 优先队列（小根堆）、排序 + 交换
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2974.Minimum%20Number%20Game/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟 + 优先队列（小根堆）
// 每轮取出两个当前最小数，却按「先放较大、再放较小」写入答案。等价于反复弹出堆顶两个元素并交换顺序追加。 $n ≤ 100$ 且为偶数，堆模拟与题面过程一致。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2974.Minimum%20Number%20Game/README.md
namespace method1 {
class Solution {
public:
    vector<int> numberGame(vector<int>& nums) {
        // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<int, vector<int>, greater<int>> pq;
        for (int x : nums) {
            pq.push(x);
        }
        vector<int> ans;
        while (pq.size()) {
            int a = pq.top();
            pq.pop();
            int b = pq.top();
            pq.pop();
            ans.push_back(b);
            ans.push_back(a);
        }
        return ans;
    }
};
}

// 解法 2 · 排序 + 交换
// 方法一维护堆，但全局最小值序列在排序后即确定：相邻的 $(a_{2i},a_{2i+1})$ 正是每轮弹出的一对。交换这两位后写入，无需动态结构。时间仍由排序主导。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2974.Minimum%20Number%20Game/README.md
namespace method2 {
class Solution {
public:
    vector<int> numberGame(vector<int>& nums) {
        // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        int n = nums.size();
        for (int i = 0; i < n; i += 2) {
            swap(nums[i], nums[i + 1]);
        }
        return nums;
    }
};
}

using Solution = method1::Solution;
