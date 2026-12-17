// LeetCode 3606 · 优惠券校验器 / Coupon Code Validator · Easy
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1679
// https://leetcode.cn/problems/coupon-code-validator/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3606.Coupon%20Code%20Validator/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// $n≤ 100$，直接按规则过滤即可，无需更复杂的索引结构。有效券须标识符非空且仅含字母、数字与下划线，业务属于给定四类，且处于激活状态。 先收集满足条件的下标，再按 $(businessLine,code)$ 排序，最后按下标取出标识符。排序键与题目的类别优先级、字典序要求一致。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是优惠券的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3606.Coupon%20Code%20Validator/README.md
namespace method1 {
class Solution {
public:
    vector<string> validateCoupons(vector<string>& code, vector<string>& businessLine, vector<bool>& isActive) {
        vector<int> idx;
        unordered_set<string> bs = {"electronics", "grocery", "pharmacy", "restaurant"};

        for (int i = 0; i < code.size(); ++i) {
            const string& c = code[i];
            const string& b = businessLine[i];
            bool a = isActive[i];
            if (a && bs.count(b) && check(c)) {
                idx.push_back(i);
            }
        }

        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(idx.begin(), idx.end(), [&](int i, int j) {
            if (businessLine[i] != businessLine[j]) return businessLine[i] < businessLine[j];
            return code[i] < code[j];
        });

        vector<string> ans;
        for (int i : idx) {
            ans.push_back(code[i]);
        }
        return ans;
    }

private:
    bool check(const string& s) {
        if (s.empty()) return false;
        for (char c : s) {
            if (!isalnum(c) && c != '_') {
                return false;
            }
        }
        return true;
    }
};
}

// 解法 2 · 排序
// 技巧： 1. 用一个哈希表保存类别到类别编号（$0,1,2,3$）的映射，方便把答案分组，顺带可以判断类别是否合法（是否在哈希表中）。 2. 创建四个列表，把相同类别的优惠码加到同一个列表中，这样我们只需对列表中的优惠码排序。
// 时间复杂度：O(Llog n)，其中 n 是 code 的长度，L 是 code[i] 的长度之和。瓶颈在排序上。 空间复杂度：O(n) 或 O(L)，取决于编程语言保存的是字符串的引用还是拷贝。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/457/a/README.md
namespace method2 {
unordered_map<string, int> BUSINESS_LINE_TO_CATEGORY = {
    {"electronics", 0},
    {"grocery", 1},
    {"pharmacy", 2},
    {"restaurant", 3},
};

class Solution {
    // 检查字符串是否非空，只包含字母、数字和下划线
    bool is_valid(const string& s) {
        for (char c : s) {
            if (c != '_' && !isalnum(c)) {
                return false;
            }
        }
        return !s.empty();
    }

public:
    vector<string> validateCoupons(vector<string>& code, vector<string>& businessLine, vector<bool>& isActive) {
        vector<string> groups[4];
        for (int i = 0; i < code.size(); i++) {
            string& s = code[i];
            auto it = BUSINESS_LINE_TO_CATEGORY.find(businessLine[i]);
            if (it != BUSINESS_LINE_TO_CATEGORY.end() && isActive[i] && is_valid(s)) {
                groups[it->second].push_back(s); // 相同类别的优惠码分到同一组
            }
        }

        vector<string> ans;
        for (auto& g : groups) {
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            ranges::sort(g); // 每一组内部排序
            ans.insert(ans.end(), g.begin(), g.end());
        }
        return ans;
    }
};
}

// 解法 3 · 哈希表, 排序
// 代码使用散列表。与首解相比，省去哈希集合、递归调用。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(l * nlogn)，空间 O(n * l)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/coupon-code-validator.cpp
namespace method3 {
// Time:  O(l * nlogn)
// Space: O(n * l)

// hash table, sort
class Solution {
public:
    vector<string> validateCoupons(vector<string>& code, vector<string>& businessLine, vector<bool>& isActive) {
        static const unordered_map<string, int> LOOKUP = {{"electronics", 0}, {"grocery", 1}, {"pharmacy", 2}, {"restaurant", 3}};

        vector<pair<int, string>> sorted_codes;
        for (int i = 0; i < size(code); ++i) {
            if (isActive[i] && !empty(code[i]) && LOOKUP.count(businessLine[i]) && all_of(cbegin(code[i]), cend(code[i]), [](const auto& x) {
                return isalnum(x) || x == '_';
            })) {
                sorted_codes.emplace_back(LOOKUP.at(businessLine[i]), code[i]);
            }
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(begin(sorted_codes), end(sorted_codes));
        vector<string> result;
        result.reserve(size(sorted_codes));
        for (const auto& [_, c] : sorted_codes) {
            result.emplace_back(c);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
