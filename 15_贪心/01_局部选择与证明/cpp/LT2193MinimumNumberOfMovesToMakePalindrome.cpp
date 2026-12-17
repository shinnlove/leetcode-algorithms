// LeetCode 2193 · 得到回文串的最少操作次数 / Minimum Number of Moves to Make Palindrome · Hard
// 15_贪心 / 01_局部选择与证明 · 全局 #1857
// https://leetcode.cn/problems/minimum-number-of-moves-to-make-palindrome/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2193.Minimum%20Number%20of%20Moves%20to%20Make%20Palindrome/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 相邻交换把串变成回文，保证有解。交换次数等于把配对字符移到对称位置的距离之和。搜索全部交换序列过长， $n≤ 2000$ 可用 $O(n^2)$ 贪心。 固定左端字符 $a$，在右侧找最近的 $a$ 并邻接交换到右端，去掉头尾后变成子问题。若左侧字符在右侧没有配对（奇数次字符），则把它换到正中，代价为到中点的距离。 每次对外层字母配对不劣于先处理内层，因而该贪心最优。
// 直接寻找配对字符并模拟移动最多 O(n²) 时间，可变字符数组 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2193.Minimum%20Number%20of%20Moves%20to%20Make%20Palindrome/README.md
namespace method1 {
class Solution {
public:
    int minMovesToMakePalindrome(string s) {
        int n = s.size();
        int ans = 0;
        for (int i = 0, j = n - 1; i < j; ++i) {
            bool even = false;
            for (int k = j; k != i; --k) {
                if (s[i] == s[k]) {
                    even = true;
                    for (; k < j; ++k) {
                        swap(s[k], s[k + 1]);
                        ++ans;
                    }
                    --j;
                    break;
                }
            }
            if (!even) ans += n / 2 - i;
        }
        return ans;
    }
};
}

// 解法 2 · 贪心, bit, fenwick 树
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-number-of-moves-to-make-palindrome.cpp
namespace method2 {
// Time:  O(nlogn)
// Space: O(n)

// greedy, bit, fenwick tree
class Solution {
public:
    int minMovesToMakePalindrome(string s) {
        vector<vector<int>> idxs(26);
        for (int i = 0; i < size(s); ++i) {
            idxs[s[i] - 'a'].emplace_back(i);
        }
        vector<pair<int, int>> pairs;
        vector<int> targets(size(s));
        for (const auto& idx : idxs) {
            for (int i = 0; i < size(idx) / 2; ++i) {
                pairs.emplace_back(idx[i], idx[(size(idx) - 1) - i]);
            }
            if (size(idx) % 2) {
                targets[idx[size(idx) / 2]] = size(s) / 2;
            }
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(begin(pairs), end(pairs));
        for (int i = 0; i < size(pairs); ++i) {
            targets[pairs[i].first] = i;
            targets[pairs[i].second] = (size(s) - 1) - i;
        }
        BIT bit(size(s));
        int result = 0;
        for (const auto& i : targets) {
            result += i - bit.query(i - 1);  // move from bit.query(i-1) to i
            bit.add(i, 1);
        }
        return result;
    }

private:
    class BIT {
    public:
        BIT(int n) : bit_(n + 1) {  // 0-indexed
        }
        
        void add(int i, int val) {
            ++i;
            for (; i < size(bit_); i += lower_bit(i)) {
                bit_[i] += val;
            }
        }

        int query(int i) const {
            ++i;
            int total = 0;
            for (; i > 0; i -= lower_bit(i)) {
                total += bit_[i];
            }
            return total;
        }
    
    private:
        int lower_bit(int i) const {
            return i & -i;
        }
        
        vector<int> bit_;
    };
};
}

using Solution = method1::Solution;
