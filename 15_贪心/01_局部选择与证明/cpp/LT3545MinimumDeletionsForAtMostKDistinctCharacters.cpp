// LeetCode 3545 · 不同字符数量最多为 K 时的最少删除数 / Minimum Deletions for At Most K Distinct Characters · Easy
// 配套笔记  ../LT_3545_贪心_不同字符数量最多为_K_时的最少删除数.md
// 手算样例 1（参数列表 → 参考结果）  ["abc",2] → 1
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1161
// https://leetcode.cn/problems/minimum-deletions-for-at-most-k-distinct-characters/
// 计数 + 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3545.Minimum%20Deletions%20for%20At%20Most%20K%20Distinct%20Characters/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数 + 贪心
// 至多保留 $k$ 种不同字符，删除次数等于丢掉的那些字符的出现次数之和。为使删除最少，应丢掉频次最小的若干种。 计数后将频次数组排序，累加除最大 $k$ 个以外的值。字符集大小为 $26$，排序可视为常数。
// 时间复杂度 O(／\Sigma／ log ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／ = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3545.Minimum%20Deletions%20for%20At%20Most%20K%20Distinct%20Characters/README.md
namespace method1 {
class Solution {
public:
    int minDeletion(string s, int k) {
        vector<int> cnt(26);
        for (char c : s) {
            // 1. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[c - 'a'];
        }
        // 2. 先确定 cnt 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        ranges::sort(cnt);
        int ans = 0;
        for (int i = 0; i + k < 26; ++i) {
            // 3. 本轮对 ans 的贡献是 cnt[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cnt[i];
        }
        return ans;
    }
};
}

// 解法 2 · 排序、哈希计数
// 时间 O(n)，空间 O(26) = O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3545.%20Minimum%20Deletions%20for%20At%20Most%20K%20Distinct%20Characters
namespace method2 {
class Solution {
 public:
  int minDeletion(string s, int k) {
    unordered_map<char, int> count;

    for (const char c : s)
      // 1. count 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      ++count[c];

    if (count.size() <= k)
      return 0;

    vector<int> freqs;

    for (const auto& [_, freq] : count)
      freqs.push_back(freq);

    // 2. 直接重排 freqs 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    ranges::sort(freqs);
    return accumulate(freqs.begin(), freqs.begin() + freqs.size() - k, 0);
  }
};
}

// 解法 3 · 频数表, 计数排序, 贪心
// 时间 O(n + 26)，空间 O(n + 26)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-deletions-for-at-most-k-distinct-characters.cpp
namespace method3 {
// Time:  O(n + 26)
// Space: O(n + 26)

// freq table, counting sort, greedy
class Solution {
public:
    int minDeletion(string s, int k) {
        vector<int> cnt(26);
        for (const auto& x : s) {
            // 1. cnt 以 x - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[x - 'a'];
        }
        vector<int> cnt2(ranges::max(cnt) + 1);
        for (const auto& x : cnt) {
            // 2. cnt2 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt2[x];
        }
        int result = 0;
        for (int i = 0, total = 26 - k; i < size(cnt2); ++i) {
            const int c = min(cnt2[i], total);
            result += i * c;
            total -= c;
            if (total == 0) {
                break;
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
