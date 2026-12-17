// LeetCode 1268 · 搜索推荐系统 / Search Suggestions System · Medium
// 配套笔记  ../LT_1268_Trie与字典检索_搜索推荐系统.md
// 每个前缀输出字典序最小三个候选。
// 手算样例 2（参数列表 → 参考结果）  [["havana"],"havana"] → [["havana"],["havana"],["havana"],["havana"],["havana"],["havana"]]
// 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
// 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #176
// https://leetcode.cn/problems/search-suggestions-system/
// 排序 + 前缀树、排序 + 二分查找、排序 + 二分查找 (Built-In Function)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1268.Search%20Suggestions%20System/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-suggestions-system.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 前缀树
// 每多输入一个字母，要给出当前前缀下字典序最小的三个商品。商品数 $1000$，可先排序再插入前缀树，使每个节点按插入顺序最多留下三个下标，它们即该前缀的前三名。 沿 $searchWord$ 走树，把途经节点上的下标表映射回商品名。排序保证插入顺序即字典序，前缀树保证按前缀定位。 题目要求在输入 $searchWord$ 的每一个字母后，推荐 `products` 数组中前缀与 $searchWord$ 相同的最多三个产品。如果前缀相同的可推荐产品超过三个，按字典序返回最小的三个。 找前缀相同的产品，可以使用前缀树；而要返回字典序最小的三个产品，我们可以先对 `products` 数组进行排序，然后将排序后的数组下标存入前缀树中。 前缀树的每个节点维护以下信息： - `children`：这是一个长度为 $26$ 的数组，用于存储当前节点的子节点，`children[i]` 表示当前节点的子节点中字符为 `i + 'a'` 的节点。
// 时间复杂度 O(L log n + m)，空间复杂度 O(L)。其中 L 是 products 数组所有字符串的长度之和，而 n 和 m 分别是 products 数组的长度和 searchWord 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1268.Search%20Suggestions%20System/README.md
namespace method1 {
class Trie {
public:
    void insert(string& w, int i) {
        Trie* node = this;
        for (int j = 0; j < w.size(); ++j) {
            int idx = w[j] - 'a';
            if (!node->children[idx]) {
                node->children[idx] = new Trie();
            }
            node = node->children[idx];
            if (node->v.size() < 3) {
                node->v.push_back(i);
            }
        }
    }

    vector<vector<int>> search(string& w) {
        Trie* node = this;
        int n = w.size();
        vector<vector<int>> ans(n);
        for (int i = 0; i < w.size(); ++i) {
            int idx = w[i] - 'a';
            if (!node->children[idx]) {
                break;
            }
            node = node->children[idx];
            ans[i] = move(node->v);
        }
        return ans;
    }

private:
    vector<Trie*> children = vector<Trie*>(26);
    vector<int> v;
};

class Solution {
public:
    vector<vector<string>> suggestedProducts(vector<string>& products, string searchWord) {
        // 直接重排 products 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(products.begin(), products.end());
        Trie* trie = new Trie();
        for (int i = 0; i < products.size(); ++i) {
            trie->insert(products[i], i);
        }
        vector<vector<string>> ans;
        for (auto& v : trie->search(searchWord)) {
            vector<string> t;
            for (int i : v) {
                t.push_back(products[i]);
            }
            ans.push_back(move(t));
        }
        return ans;
    }
};
}

// 解法 2 · 排序 + 二分查找
// Once products are sorted, all products sharing a prefix form a contiguous block. Instead of scanning all products for each prefix, we use binary search to find where this block starts. Since the prefix grows character by character, the start position can only move forward, so we keep track of it across iterations.
// 时间: O(n log n + m * w * log N) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-suggestions-system.md
namespace method2 {
class Solution {
public:
    vector<vector<string>> suggestedProducts(vector<string>& products, string searchWord) {
        vector<vector<string>> res;
        int m = searchWord.size();
        // 先使 products 有序，后面的二分才能根据中点判断整侧元素。
        sort(products.begin(), products.end());

        string prefix = "";
        int start = 0;

        for (int i = 0; i < m; i++) {
            prefix += searchWord[i];
            start = binarySearch(products, prefix, start);

            vector<string> cur;
            for (int j = start; j < min(start + 3, (int)products.size()); j++) {
                if (products[j].substr(0, prefix.size()) == prefix) {
                    cur.push_back(products[j]);
                } else {
                    break;
                }
            }

            res.push_back(cur);
        }

        return res;
    }

private:
    int binarySearch(vector<string>& products, string target, int start) {
        int l = start, r = products.size();
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (products[mid] >= target) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
};
}

// 解法 3 · 排序 + 二分查找 (Built-In Function)
// This approach is identical to the previous one, but uses built-in binary search functions provided by the language. Functions like `bisect_left` in Python or `lower_bound` in C++ handle the binary search logic, making the code cleaner and less error-prone.
// 时间: O(n log n + m * w * log N) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-suggestions-system.md
namespace method3 {
class Solution {
public:
    vector<vector<string>> suggestedProducts(vector<string>& products, string searchWord) {
        vector<vector<string>> res;
        int m = searchWord.size();
        // 先使 products 有序，后面的二分才能根据中点判断整侧元素。
        sort(products.begin(), products.end());

        string prefix = "";
        int start = 0;
        for (int i = 0; i < m; i++) {
            prefix += searchWord[i];
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            start = lower_bound(products.begin() + start, products.end(), prefix) - products.begin();

            vector<string> cur;
            for (int j = start; j < min(start + 3, (int)products.size()); j++) {
                if (products[j].find(prefix) == 0) {
                    cur.push_back(products[j]);
                } else {
                    break;
                }
            }

            res.push_back(cur);
        }

        return res;
    }
};
}

using Solution = method1::Solution;
