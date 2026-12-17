// LeetCode 2966 · 划分数组并满足最大差限制 / Divide Array Into Arrays With Max Difference · Medium
// 配套笔记  ../LT_2966_贪心_划分数组并满足最大差限制.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,4,8,7,9,3,5,1],2] → [[1,1,3],[3,4,5],[7,8,9]]
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #823
// https://leetcode.cn/problems/divide-array-into-arrays-with-max-difference/
// 排序、计数 Sort
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2966.Divide%20Array%20Into%20Arrays%20With%20Max%20Difference/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/divide-array-into-arrays-with-max-difference.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 把数组分成若干长为 $3$ 的组，组内最大差 $≤ k$，并按任意顺序返回。排序后相邻三元组是差最小的分法：跨更远的元素只会增大极差。 每三段检查 $t[2]-t[0]$，超限则无解。 $n$ 为 $3$ 的倍数且可达 $10^5$，排序后线性分组。 我们先对数组进行排序，然后每次取出三个元素，如果这三个元素的最大值和最小值的差大于 $k$，则无法满足条件，返回空数组。否则，我们将这三个元素组成的数组加入答案数组中。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2966.Divide%20Array%20Into%20Arrays%20With%20Max%20Difference/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> divideArray(vector<int>& nums, int k) {
        // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        vector<vector<int>> ans;
        int n = nums.size();
        for (int i = 0; i < n; i += 3) {
            vector<int> t = {nums[i], nums[i + 1], nums[i + 2]};
            if (t[2] - t[0] > k) {
                return {};
            }
            ans.emplace_back(t);
        }
        return ans;
    }
};
}

// 解法 2 · 计数 Sort
// When the range of values is bounded, counting sort can be faster than comparison-based sorting. We count occurrences of each number, then iterate through possible values in order, building groups of three. As we form each group, we verify that the difference between the smallest and largest element in the group does not exceed `k`.
// 时间: O(n + m) 空间: O(n + m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/divide-array-into-arrays-with-max-difference.md
namespace method2 {
class Solution {
public:
    vector<vector<int>> divideArray(vector<int>& nums, int k) {
        int maxNum = *max_element(nums.begin(), nums.end());
        vector<int> count(maxNum + 1, 0);

        for (int& num : nums) {
            // 1. count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[num]++;
        }

        vector<vector<int>> res;
        vector<int> group;

        for (int num = 0; num <= maxNum; num++) {
            while (count[num] > 0) {
                group.push_back(num);
                // 2. count 以 num 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                count[num]--;

                if (group.size() == 3) {
                    if (group[2] - group[0] > k) {
                        return {};
                    }
                    res.push_back(group);
                    group.clear();
                }
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;
