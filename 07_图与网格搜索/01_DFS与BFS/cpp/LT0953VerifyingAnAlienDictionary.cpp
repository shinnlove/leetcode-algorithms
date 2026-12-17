// LeetCode 953 · 验证外星语词典 / Verifying an Alien Dictionary · Easy
// 配套笔记  ../LT_0953_图与网格搜索_验证外星语词典.md
// 手算样例 1（参数列表 → 参考结果）  [["hello","leetcode"],"hlabcdefgijkmnopqrstuvwxyz"] → true
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #580
// https://leetcode.cn/problems/verifying-an-alien-dictionary/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0953.Verifying%20an%20Alien%20Dictionary/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 按外星字母顺序比较
// 按外星字母序判断单词是否非降。逐对比较相邻词当然可以，按位扫描也能一次判定：第 $i$ 位的外星序必须非降，且较短词在该位视为更小。若某一列所有相邻位都严格上升，则后续列不必再看。
// 设 L 为所有单词总长度。按自定义序比较相邻词 O(L)；若实际实现排序，保守上界 O(N log N·最大词长)。辅助最多 O(L+字母表大小)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0953.Verifying%20an%20Alien%20Dictionary/README.md
namespace method1 {
class Solution {
public:
    bool isAlienSorted(vector<string>& words, string order) {
        vector<int> m(26);
        for (int i = 0; i < 26; ++i) m[order[i] - 'a'] = i;
        for (int i = 0; i < 20; ++i) {
            int prev = -1;
            bool valid = true;
            for (auto& x : words) {
                int curr = i >= x.size() ? -1 : m[x[i] - 'a'];
                if (prev > curr) return false;
                if (prev == curr) valid = false;
                prev = curr;
            }
            if (valid) break;
        }
        return true;
    }
};
}

// 解法 2 · 排序
// If the words are sorted according to the alien dictionary order, they should remain in the same order after sorting. The key insight is that we can create a mapping from each character to its position in the alien alphabet, then use this mapping to define a custom comparator for sorting.
// 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/verifying-an-alien-dictionary.md
namespace method2 {
class Solution {
public:
    bool isAlienSorted(vector<string>& words, string order) {
        int orderIndex[26];
        for (int i = 0; i < order.size(); ++i)
            orderIndex[order[i] - 'a'] = i;

        auto compare = [&](const string &a, const string &b) {
            for (int i = 0; i < min(a.size(), b.size()); ++i) {
                if (a[i] != b[i])
                    return orderIndex[a[i] - 'a'] < orderIndex[b[i] - 'a'];
            }
            return a.size() < b.size();
        };

        return is_sorted(words.begin(), words.end(), compare);
    }
};
}

using Solution = method1::Solution;
