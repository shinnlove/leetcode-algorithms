// LeetCode 768 · 最多能完成排序的块 II / Max Chunks To Make Sorted II · Hard
// 配套笔记  ../LT_0768_栈与队列_最多能完成排序的块_II.md
// 手算样例 1（参数列表 → 参考结果）  [[5,4,3,2,1]] → 1
// 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
// 06_栈与队列 / 02_单调栈与队列 · 全局 #1262
// https://leetcode.cn/problems/max-chunks-to-make-sorted-ii/
// 单调栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0768.Max%20Chunks%20To%20Make%20Sorted%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 单调栈
// 数组可有重复，求最多切成多少块，使各块分别排序后整体有序。 $n≤ 2000$，枚举切点需快速判断「左侧都 $≤$ 右侧」。 从左到右，已形成的块的最大值应单调不降。新值若小于栈顶，说明它必须并入前面某几块，弹出直到栈顶不大于它，再把原先的块最大值压回。 栈里留下的每个最大值对应一块，栈长即答案。
// 时间复杂度 O(n)。其中 n 表示 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0768.Max%20Chunks%20To%20Make%20Sorted%20II/README.md
namespace method1 {
class Solution {
public:
    int maxChunksToSorted(vector<int>& arr) {
        // 1. 栈内保留尚有可能参与后续比较的项。观察压入的是下标还是数值，二者能恢复的信息不同。
        stack<int> stk;
        for (int& v : arr) {
            if (stk.empty() || stk.top() <= v)
                stk.push(v);
            else {
                int mx = stk.top();
                stk.pop();
                // 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                while (!stk.empty() && stk.top() > v) stk.pop();
                stk.push(mx);
            }
        }
        return stk.size();
    }
};
}

// 解法 2 · 前缀最大值 + 后缀最小值
// 单调栈没有显式表达切点条件。在 $i$ 切开当且仅当前缀最大 $≤$ 后缀最小。 预处理前缀最大，从右扫后缀最小，每处满足不等式则多一块。整段本身算一块，故初值 $1$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 表示 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0768.Max%20Chunks%20To%20Make%20Sorted%20II/README.md
namespace method2 {
class Solution {
public:
    int maxChunksToSorted(vector<int>& arr) {
        vector<int> prefixMaxs; // Max of each arr[:i + 1]. 0 <= i < arr.size().

        for (const auto& num : arr) {
            if (prefixMaxs.empty()) {
                prefixMaxs.push_back(num);
                continue;
            }

            prefixMaxs.push_back(max(prefixMaxs.back(), num));
        }

        int maxChunks = 1; // Base case.
        int suffixMin = arr.back(); // Min of arr[i:]. 0 <= i < arr.size().

        for (int idx = arr.size() - 1; idx >= 1; idx--) {
            // 边界自测  令 arr[idx] 恰好等于 suffixMin，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (arr[idx] < suffixMin)
                suffixMin = arr[idx];

            if (prefixMaxs[idx - 1] <= suffixMin)
                maxChunks++;
        }

        return maxChunks;
    }
};
}

// 解法 3 · 排序
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/max-chunks-to-make-sorted-ii.cpp
namespace method3 {
class Solution {
public:
    int maxChunksToSorted(vector<int>& arr) {
        vector<int> idxs(arr.size());
        iota(idxs.begin(), idxs.end(), 0);
        sort(idxs.begin(), idxs.end(),
             [&](int i1, int i2) {
                 return arr[i1] != arr[i2] ? arr[i1] < arr[i2] : i1 < i2;
             });

        int result = 0;
        for (auto i = 0, max_i = 0; i < idxs.size(); ++i) {
            // max_i 是滚动维护的历史最大值。新候选 idxs[i] 不能改进时保留原值。
            max_i = max(max_i, idxs[i]);
            if (max_i == i) ++result;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
