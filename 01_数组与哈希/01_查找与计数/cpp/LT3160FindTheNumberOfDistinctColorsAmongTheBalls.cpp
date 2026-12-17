// LeetCode 3160 · 所有球里面不同颜色的数目 / Find the Number of Distinct Colors Among the Balls · Medium
// 01_数组与哈希 / 01_查找与计数 · 全局 #1611
// https://leetcode.cn/problems/find-the-number-of-distinct-colors-among-the-balls/
// 双哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3160.Find%20the%20Number%20of%20Distinct%20Colors%20Among%20the%20Balls/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双哈希表
// 每次给一个球涂色，查询当前不同颜色数。 $limit$ 可达 $10^9$，不能开数组；若每次重扫全部球则过慢。 真正变化的只有被涂的那个球：新颜色计数加一，旧颜色计数减一并在归零时删除。不同颜色数即计数表大小。 用 $g$ 记球到颜色， $cnt$ 记颜色到个数。按询问更新后把 $len(cnt)$ 追加到答案。
// 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 为数组 queries 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3160.Find%20the%20Number%20of%20Distinct%20Colors%20Among%20the%20Balls/README.md
namespace method1 {
class Solution {
public:
    vector<int> queryResults(int limit, vector<vector<int>>& queries) {
        unordered_map<int, int> g;
        unordered_map<int, int> cnt;
        vector<int> ans;
        for (auto& q : queries) {
            int x = q[0], y = q[1];
            cnt[y]++;
            if (g.contains(x) && --cnt[g[x]] == 0) {
                cnt.erase(g[x]);
            }
            g[x] = y;
            ans.push_back(cnt.size());
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
