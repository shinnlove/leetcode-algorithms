// LeetCode 2284 · 最多单词数的发件人 / Sender With Largest Word Count · Medium
// 配套笔记  ../LT_2284_数组与哈希_最多单词数的发件人.md
// 手算样例 2（参数列表 → 参考结果）  [["How is leetcode for everyone","Leetcode is useful for practice"],["Bob","Charlie"]] → "Charlie"
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1925
// https://leetcode.cn/problems/sender-with-largest-word-count/
// 哈希表 + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2284.Sender%20With%20Largest%20Word%20Count/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 枚举
// 统计每人发出的单词总数，取最大者；并列时取字典序更大的名字。消息数 $10^4$，按空格切分即可，不必建复杂结构。 单词数等于空格数加一。哈希表累加后遍历，同时用当前最优名字做并列比较。
// 时间复杂度 O(n + L)，空间复杂度 O(n)。其中 n 是消息的数量，而 L 是所有消息的总长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2284.Sender%20With%20Largest%20Word%20Count/README.md
namespace method1 {
class Solution {
public:
    string largestWordCount(vector<string>& messages, vector<string>& senders) {
        unordered_map<string, int> cnt;
        for (int i = 0; i < messages.size(); ++i) {
            int v = count(messages[i].begin(), messages[i].end(), ' ') + 1;
            cnt[senders[i]] += v;
        }
        string ans = senders[0];
        for (auto& [k, v] : cnt) {
            if (cnt[ans] < v || (cnt[ans] == v && ans < k)) {
                ans = k;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
