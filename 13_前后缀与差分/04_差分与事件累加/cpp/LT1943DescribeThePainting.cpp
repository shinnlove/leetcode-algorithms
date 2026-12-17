// LeetCode 1943 · 描述绘画结果 / Describe the Painting · Medium
// 13_前后缀与差分 / 04_差分与事件累加 · 全局 #1569
// https://leetcode.cn/problems/describe-the-painting/
// 差分数组、有序集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1943.Describe%20the%20Painting/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1943.%20Describe%20the%20Painting
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 差分数组
// 重叠区间混色，输出每种颜色连续且非空的段。按段切分再扫描重叠为 $O(n^2)$。 端点处颜色增减可用差分：左端加色、右端减色。将端点排序后做前缀和，相邻端点之间若和不为零即为一段混色。 哈希记录差分，排序后线性扫一遍即可。
// 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1943.Describe%20the%20Painting/README.md
namespace method1 {
class Solution {
public:
    vector<vector<long long>> splitPainting(vector<vector<int>>& segments) {
        map<int, long long> d;
        for (auto& e : segments) {
            int l = e[0], r = e[1], c = e[2];
            d[l] += c;
            d[r] -= c;
        }
        vector<vector<long long>> ans;
        long long i, j, cur = 0;
        for (auto& it : d) {
            if (it == *d.begin())
                i = it.first;
            else {
                j = it.first;
                if (cur > 0) ans.push_back({i, j, cur});
                i = j;
            }
            cur += it.second;
        }
        return ans;
    }
};
}

// 解法 2 · 有序集合
// 完整实现位于本题的 C++ 文件。返回处 `return ans` 给出了这一版最终取值的位置。
// 时间 O(sort + nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1943.%20Describe%20the%20Painting
namespace method2 {
class Solution {
 public:
  vector<vector<long long>> splitPainting(vector<vector<int>>& segments) {
    vector<vector<long long>> ans;
    int prevIndex = 0;
    long runningMix = 0;
    map<int, long> line;

    for (const vector<int>& segment : segments) {
      const int start = segment[0];
      const int end = segment[1];
      const int color = segment[2];
      line[start] += color;
      line[end] -= color;
    }

    for (const auto& [i, mix] : line) {
      if (runningMix > 0)
        ans.push_back({prevIndex, i, runningMix});
      runningMix += mix;
      prevIndex = i;
    }

    return ans;
  }
};
}

// 解法 3 · 排序、哈希计数
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/describe-the-painting.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

class Solution {
public:
    vector<vector<long long>> splitPainting(vector<vector<int>>& segments) {
        unordered_map<int, int64_t> counts;
        for (const auto& s : segments) {
            counts[s[0]] += s[2];
            counts[s[1]] -= s[2];
        }
        vector<pair<int, int64_t>> points(cbegin(counts), cend(counts));
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(begin(points), end(points));

        vector<vector<long long>> result;
        int64_t overlap = 0, prev = 0;
        for (const auto& [curr, cnt] : points) {
            if (overlap) {
                result.push_back({prev, curr, overlap});
            }
            overlap += cnt;
            prev = curr;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
