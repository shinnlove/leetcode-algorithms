// LeetCode 3948 · 字典序最大的 MEX 数组 / Lexicographically Maximum MEX Array · Hard
// 配套笔记  ../LT_3948_贪心_字典序最大的_MEX_数组.md
// 手算样例 1（参数列表 → 参考结果）  [[0,1,0]] → [2,1]
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1699
// https://leetcode.cn/problems/lexicographically-maximum-mex-array/
// 后缀 MEX 与最早切分、BFS
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-maximum-mex-array.cpp
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/504/d/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 后缀 MEX 与最早切分
// 后缀的 MEX 是首段可达到的最大值。取首次达到这个 MEX 的前缀，为下一段留下最多的元素。时间戳将每段的标记隔离。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-maximum-mex-array.cpp
namespace method1 {
// Time:  O(n)
// Space: O(n)

// hash table, prefix sum, greedy
class Solution {
public:
    vector<int> maximumMEX(vector<int>& nums) {
        int ver = -1;
        vector<int> lookup(size(nums), ver);
        vector<int> suffix(size(nums));
        ++ver;
        int mex = 0;
        for (int i = size(nums) - 1; i >= 0; --i) {
            if (nums[i] < size(lookup)) {
                lookup[nums[i]] = ver;
            }
            while (mex < size(lookup) && lookup[mex] == ver) {
                ++mex;
            }
            suffix[i] = mex;
        }
        vector<int> result;
        ++ver;
        mex = 0;
        int j = 0;
        for (int i = 0; i < size(nums); ++i) {
            if (!suffix[j]) {
                break;
            }
            if (nums[i] < size(lookup)) {
                lookup[nums[i]] = ver;
            }
            while (mex < size(lookup) && lookup[mex] == ver) {
                ++mex;
            }
            if (mex != suffix[j]) {
                continue;
            }
            result.emplace_back(mex);
            ++ver;
            mex = 0;
            j = i + 1;
        }
        result.resize(size(result) + (size(nums) - j));
        return result;
    }
};
}

// 解法 2 · BFS
// 适用场景：按照题目要求，数组会被分割成若干组，每一组的判断/处理逻辑是相同的。 核心思想： - 外层循环负责遍历组之前的准备工作（记录开始位置），和遍历组之后的统计工作（更新答案）。 - 内层循环负责遍历组，找出这一组最远在哪结束。 这个写法的好处是，各个逻辑块分工明确，也不需要特判最后一组（易错点）。以我的经验，这个写法是所有写法中最不容易出 bug 的，推荐大家记住。 --- 本题相当于把 $nums$ 分成若干段，每段计算一个 $mex$（不在段中的最小非负整数），得到一个 $mex$ 序列，要求最大化这个序列的字典序。 想一想，第一刀切在哪？ 子数组 $mex$ 的性质是，子数组越长，$mex$ 越大（或者不变）。当 $mex$ 无法再增大时，切一刀是最合适的，因为剩下的元素越多，下一个 $mex$ 的值就越大。 如何快速判断 $mex$ 不会变大了？ 先统计每个元素 $x$ 的所有下标，记在 $pos[x]$ 中。
// 时间复杂度：O(n)，其中 n 是 nums 的长度。注意 i 只会增大，不会减小或重置，以及 pos 至多有 n 个下标，所以三重循环的总循环次数为 O(n)。 空间复杂度：O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/504/d/README.md
namespace method2 {
class Solution {
public:
    vector<int> maximumMEX(vector<int>& nums) {
        int n = nums.size();
        // mex 最大是 n，>= n 的数无需考虑
        vector<queue<int>> pos(n + 1); // n 作为哨兵
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            // 边界自测  令 x 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (x < n) {
                pos[x].push(i);
            }
        }

        vector<int> ans;
        for (int i = 0; i < n; i++) {
            int start = i; // 这一段的起点
            // 枚举这一段的 mex，越大越好（字典序越大）
            int mex = 0;
            for (; ; mex++) {
                // 清理在 start 之前的下标
                auto& q = pos[mex];
                while (!q.empty() && q.front() < start) {
                    q.pop();
                }
                if (q.empty()) {
                    break;
                }
                // 这一段包含剩余元素中的最左边的 mex
                i = max(i, q.front());
            }
            ans.push_back(mex);
        }
        return ans;
    }
};
}

// 解法 3 · 位运算
// 把 $pos[x]$ 反转，就可以用列表（数组）代替队列了。 Go 语言由于删除切片的第一个元素是 $O(1)$ 的，不需要这样做。
// 时间复杂度：O(n)，其中 n 是 nums 的长度。注意 i 只会增大，不会减小或重置，以及 pos 至多有 n 个下标，所以三重循环的总循环次数为 O(n)。 空间复杂度：O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/504/d/README.md
namespace method3 {
class Solution {
public:
    vector<int> maximumMEX(vector<int>& nums) {
        int n = nums.size();
        // mex 最大是 n，>= n 的数无需考虑
        vector<vector<int>> pos(n + 1); // n 作为哨兵
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            // 边界自测  令 x 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (x < n) {
                pos[x].push_back(i);
            }
        }
        for (auto& p : pos) {
            ranges::reverse(p);
        }

        vector<int> ans;
        for (int i = 0; i < n; i++) {
            int start = i; // 这一段的起点
            int mex = 0;
            // 枚举这一段的 mex，越大越好（字典序越大）
            for (; ; mex++) {
                // 清理在 start 之前的下标
                auto& q = pos[mex];
                while (!q.empty() && q.back() < start) {
                    q.pop_back();
                }
                if (q.empty()) {
                    break;
                }
                // 这一段包含剩余元素中的最左边的 mex
                i = max(i, q.back());
            }
            ans.push_back(mex);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
