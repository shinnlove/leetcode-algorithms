// LeetCode 3507 · 移除最小数对使数组有序 I / Minimum Pair Removal to Sort Array I · Easy
// 配套笔记  ../LT_3507_矩阵与模拟_移除最小数对使数组有序_I.md
// 手算样例 1（参数列表 → 参考结果）  [[5,2,3,1]] → 2
// 自测  用最小尺寸测试上下左右的边界。若在原矩阵上回写，还要确认后续读取的是哪一版值。
// 16_矩阵与模拟 / 01_矩阵变换与模拟 · 全局 #539
// https://leetcode.cn/problems/minimum-pair-removal-to-sort-array-i/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3507.Minimum%20Pair%20Removal%20to%20Sort%20Array%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// $n ≤ 50$，每次将相邻和最小的一对合并，操作次数不超过 $n-1$。直接模拟：每轮扫描相邻和、替换并删除右侧元素，直到数组非递减。 无需维护更复杂的结构；平方级扫描已落在约束之内。 我们定义一个函数 $is\_non\_decreasing(a)$，用于判断数组 $a$ 是否为非递减数组。 我们使用一个循环，直到数组 $arr$ 为非递减数组为止。在每次循环中，我们找到数组 $arr$ 中相邻元素对的和的最小值，并记录该对的左边元素的下标 $k$。然后，我们将该对的和替换左边的元素，并删除右边的元素。最后，我们返回操作的次数。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3507.Minimum%20Pair%20Removal%20to%20Sort%20Array%20I/README.md
namespace method1 {
class Solution {
public:
    int minimumPairRemoval(vector<int>& nums) {
        vector<int> arr = nums;
        int ans = 0;

        while (!isNonDecreasing(arr)) {
            int k = 0;
            int s = arr[0] + arr[1];

            for (int i = 1; i < arr.size() - 1; ++i) {
                int t = arr[i] + arr[i + 1];
                // 边界自测  令 s 恰好等于 t，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (s > t) {
                    s = t;
                    k = i;
                }
            }

            arr[k] = s;
            arr.erase(arr.begin() + (k + 1));
            ++ans;
        }

        return ans;
    }

private:
    bool isNonDecreasing(const vector<int>& arr) {
        for (int i = 1; i < (int) arr.size(); ++i) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }
};
}

// 解法 2 · 模拟, doubly 链表, bst
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-pair-removal-to-sort-array-i.cpp
namespace method2 {
// Time:  O(nlogn)
// Space: O(n)

// simulation, doubly linked list, bst
class Solution {
public:
    int minimumPairRemoval(vector<int>& nums) {
        vector<int64_t> arr(cbegin(nums), cend(nums));
        vector<int> left(size(arr) + 1);
        iota(begin(left), end(left), -1);
        vector<int> right(size(arr));
        iota(begin(right), end(right), 1);
        int cnt = 0;
        set<pair<int64_t, int>> bst;
        const auto& add = [&](int i) {
            if (0 <= i && i < right[i] && right[i] < size(arr)) {
                bst.emplace(arr[i] + arr[right[i]], i);
                if (arr[i] > arr[right[i]]) {
                    ++cnt;
                }
            }
        };

        const auto& remove = [&](int i) {
            if (0 <= i && i < right[i] && right[i] < size(arr)) {
                bst.erase({arr[i] + arr[right[i]], i});
                if (arr[i] > arr[right[i]]) {
                    --cnt;
                }
            }
        };

        for (int i = 0; i + 1 < size(arr); ++i) {
            bst.emplace(arr[i] + arr[i + 1], i);
            if (arr[i] > arr[i + 1]) {
                ++cnt;
            }
        }
        int result = 0;
        for (; cnt; ++result) {
            const auto [_, i] = *cbegin(bst);
            remove(left[i]);
            remove(i);
            remove(right[i]);
            arr[i] += arr[right[i]];
            left[right[right[i]]] = i;
            right[i] = right[right[i]];
            add(left[i]);
            add(i);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
