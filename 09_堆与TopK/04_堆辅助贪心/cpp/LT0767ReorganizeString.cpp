// LeetCode 767 · 重构字符串 / Reorganize String · Medium
// 配套笔记  ../LT_0767_堆与TopK_重构字符串.md
// 当前最高频字符不能与上一个相同，用堆或隔位填充。
// 手算样例 1（参数列表 → 参考结果）  ["aab"] → "aba"
// 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
// 09_堆与TopK / 04_堆辅助贪心 · 全局 #371
// https://leetcode.cn/problems/reorganize-string/
// 哈希表、贪心 + 哈希表 + 优先队列（大根堆）、Frequency Count
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0767.Reorganize%20String/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reorganize-string.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 重排使相邻字符不同。若某字符超过 $⌈ n/2⌉$ 次则不可能。长度有限，先判断再隔位填充。 出现最多的字符先放在偶数下标，放满后从下标 $1$ 继续。这样最高频字符被尽量隔开。 按频次从大到小写入答案数组，越界则改到奇数位。 利用哈希表 cnt 统计字符串 s 中每个字符出现的次数。 若最大的出现次数 mx 大于 `(n + 1) / 2`，说明一定会存在两个相同字符相邻，直接返回 ''。 否则，按字符出现频率从大到小遍历，依次间隔 1 个位置填充字符。若位置大于等于 n，则重置为 1 继续填充。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
// 时间 O(n+Σ log Σ)，辅助空间 O(n+Σ)，含构造用字符数组；Σ=26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0767.Reorganize%20String/README.md
namespace method1 {
class Solution {
public:
    string reorganizeString(string s) {
        vector<int> cnt(26);
        // 1. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        for (char& c : s) ++cnt[c - 'a'];
        int mx = *max_element(cnt.begin(), cnt.end());
        int n = s.size();
        if (mx > (n + 1) / 2) return "";
        vector<vector<int>> m;
        for (int i = 0; i < 26; ++i) {
            if (cnt[i]) m.push_back({cnt[i], i});
        }
        // 2. 直接重排 m 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(m.begin(), m.end());
        reverse(m.begin(), m.end());
        string ans = s;
        int k = 0;
        for (auto& e : m) {
            int v = e[0], i = e[1];
            while (v--) {
                ans[k] = 'a' + i;
                k += 2;
                if (k >= n) k = 1;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 贪心 + 哈希表 + 优先队列（大根堆）
// 隔位填充依赖「最多隔一个」这一特解。写成与「间隔 $k$」相同的堆+冷却队列，可复用到 $k=2$。 每次取当前剩余最多的字符，用过后进入长度为 $k$ 的队列，出队后再回堆。拼不出全长则失败。 先用哈希表 `cnt` 统计每个字母出现的次数，然后构建一个大根堆 `pq`，其中每个元素是一个 `(v, c)` 的元组，其中 `c` 是字母，`v` 是字母出现的次数。 重排字符串时，我们每次从堆顶弹出一个元素 `(v, c)`，将 `c` 添加到结果字符串中，并将 `(v-1, c)` 放入队列 `q` 中。当队列 `q` 的长度达到 $k$ （本题中 $k$ 为 2）及以上时，弹出队首元素，若此时 `v` 大于 0，则将队首元素放入堆中。循环，直至堆为空。 最后判断结果字符串的长度，若与 `s` 长度相等，则返回结果字符串，否则返回空串。
// 时间复杂度 O(n log n)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0767.Reorganize%20String/README.md
namespace method2 {
class Solution {
public:
    string reorganizeString(string s) {
        return rearrangeString(s, 2);
    }

    string rearrangeString(string s, int k) {
        unordered_map<char, int> cnt;
        // 1. cnt 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        for (char c : s) ++cnt[c];
        priority_queue<pair<int, char>> pq;
        for (auto& [c, v] : cnt) pq.push({v, c});
        queue<pair<int, char>> q;
        string ans;
        while (!pq.empty()) {
            auto [v, c] = pq.top();
            pq.pop();
            // 2. 本轮对 ans 的贡献是 c。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += c;
            q.push({v - 1, c});
            if (q.size() >= k) {
                auto p = q.front();
                q.pop();
                if (p.first) {
                    pq.push(p);
                }
            }
        }
        return ans.size() == s.size() ? ans : "";
    }
};
}

// 解法 3 · Frequency Count
// To avoid adjacent duplicates, we should always place the most frequent remaining character, then the second most frequent. This greedy approach works because alternating between the two most common characters maximizes our ability to separate identical characters. If any character appears more than `(n + 1) / 2`, reorganization is impossible.
// 时间: O(n) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reorganize-string.md
namespace method3 {
class Solution {
public:
    string reorganizeString(string s) {
        vector<int> freq(26, 0);
        for (char c : s) {
            // 1. freq 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            freq[c - 'a']++;
        }

        int maxFreq = *max_element(freq.begin(), freq.end());
        if (maxFreq > (s.size() + 1) / 2) {
            return "";
        }

        string res;
        while (res.size() < s.size()) {
            int maxIdx = findMaxIndex(freq);
            char maxChar = 'a' + maxIdx;
            // 2. 本轮对 res 的贡献是 maxChar。手推时保留累加前后的两个值，检查是否多算了一次。
            res += maxChar;
            freq[maxIdx]--;

            if (freq[maxIdx] == 0) {
                continue;
            }

            int tmp = freq[maxIdx];
            freq[maxIdx] = INT_MIN;
            int nextMaxIdx = findMaxIndex(freq);
            char nextMaxChar = 'a' + nextMaxIdx;
            // 3. 本轮对 res 的贡献是 nextMaxChar。手推时保留累加前后的两个值，检查是否多算了一次。
            res += nextMaxChar;
            freq[maxIdx] = tmp;
            freq[nextMaxIdx]--;
        }

        return res;
    }

private:
    int findMaxIndex(const vector<int>& freq) {
        int maxIdx = 0;
        for (int i = 1; i < freq.size(); i++) {
            if (freq[i] > freq[maxIdx]) {
                maxIdx = i;
            }
        }
        return maxIdx;
    }
};
}

using Solution = method1::Solution;
