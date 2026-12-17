// LeetCode 1169 · 查询无效交易 / Invalid Transactions · Medium
// 配套笔记  ../LT_1169_数组与哈希_查询无效交易.md
// 手算样例 1（参数列表 → 参考结果）  [["alice,20,800,mtv","alice,50,100,beijing"]] → ["alice,20,800,mtv","alice,50,100,beijing"]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1451
// https://leetcode.cn/problems/invalid-transactions/
// 哈希表 + 模拟、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1169.Invalid%20Transactions/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1169.%20Invalid%20Transactions
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 模拟
// 一笔交易无效当且仅当金额超过 $1000$，或同名不同城且时间差不超过 $60$。按姓名分组记录 $(time,city,index)$，新交易与同组已有记录比较即可标出双方。金额条件单独判定。 $n$ 不大，组内两两检查可接受。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为交易列表的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1169.Invalid%20Transactions/README.md
namespace method1 {
class Solution {
public:
    vector<string> invalidTransactions(vector<string>& transactions) {
        unordered_map<string, vector<tuple<int, string, int>>> d;
        unordered_set<int> idx;
        for (int i = 0; i < transactions.size(); ++i) {
            vector<string> e = split(transactions[i], ',');
            string name = e[0];
            int time = stoi(e[1]);
            int amount = stoi(e[2]);
            string city = e[3];
            d[name].push_back({time, city, i});
            // 边界自测  令 amount 恰好等于 1000，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (amount > 1000) {
                idx.insert(i);
            }
            for (auto& [t, c, j] : d[name]) {
                if (c != city && abs(time - t) <= 60) {
                    idx.insert(i);
                    idx.insert(j);
                }
            }
        }
        vector<string> ans;
        for (int i : idx) {
            ans.emplace_back(transactions[i]);
        }
        return ans;
    }

    vector<string> split(string& s, char delim) {
        stringstream ss(s);
        string item;
        vector<string> res;
        while (getline(ss, item, delim)) {
            res.emplace_back(item);
        }
        return res;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n^2)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1169.%20Invalid%20Transactions
namespace method2 {
struct Transaction {
  string name;
  int time;
  int amount;
  string city;
};

class Solution {
 public:
  vector<string> invalidTransactions(vector<string>& transactions) {
    vector<string> ans;
    unordered_map<string, vector<Transaction>> nameToTransactions;

    for (const string& t : transactions) {
      const Transaction transaction = getTransaction(t);
      nameToTransactions[transaction.name].push_back(transaction);
    }

    for (const string& t : transactions) {
      const Transaction currTransaction = getTransaction(t);
      if (currTransaction.amount > 1000) {
        ans.push_back(t);
      } else if (const auto it = nameToTransactions.find(currTransaction.name);
                 it != nameToTransactions.cend()) {
        // Iterate through all the transactions with the same name, check if
        // they're within 60 minutes in a different city.
        for (Transaction transaction : it->second)
          if (abs(transaction.time - currTransaction.time) <= 60 &&
              transaction.city != currTransaction.city) {
            ans.push_back(t);
            break;
          }
      }
    }

    return ans;
  }

 private:
  Transaction getTransaction(const string& t) {
    istringstream iss(t);
    vector<string> s(4, "");
    for (int i = 0; getline(iss, s[i++], ',');)
      ;
    return {s[0], stoi(s[1]), stoi(s[2]), s[3]};  // [name, time, amount, city]
  }
};
}

// 解法 3 · 排序、哈希计数
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/invalid-transactions.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

class Solution {
public:
    vector<string> invalidTransactions(vector<string>& transactions) {
        static const int AMOUNT = 1000;
        static const int MINUTES = 60;
        vector<tuple<string, int, int, string>> trans;
        for (const auto& transaction : transactions) {
            const auto& t = split(transaction, ',');
            trans.emplace_back(t[0], stoi(t[1]), stoi(t[2]), t[3]);
        }
        sort(trans.begin(), trans.end(),
             [](const auto& a, const auto& b) {
                 return get<1>(a) < get<1>(b);
             });
        unordered_map<string, vector<int>> trans_indexes;
        for (int i = 0; i < trans.size(); ++i) {
            trans_indexes[get<0>(trans[i])].emplace_back(i);
        }
        vector<string> result;
        for (const auto& [name, indexes] : trans_indexes) {
            int left = 0, right = 0;
            for (int i = 0; i < indexes.size(); ++i) {
                const auto& t = trans[indexes[i]];
                if (get<2>(t) > AMOUNT) {
                    result.emplace_back(to_str(t));
                    continue;
                }
                while (left + 1 < indexes.size() &&
                       get<1>(trans[indexes[left]]) < get<1>(t) - MINUTES) {
                    ++left;
                }
                while (right + 1 < indexes.size() &&
                       get<1>(trans[indexes[right + 1]]) <= get<1>(t) + MINUTES) {
                    ++right;
                }
                for (int i = left; i <= right; ++i) {
                    if (get<3>(trans[indexes[i]]) != get<3>(t)) {
                        result.emplace_back(to_str(t));
                        break;
                    }
                }
            }
        }
        return result;
    }

private:
    vector<string> split(const string& s, const char delim) {
        vector<string> result;
        auto end = string::npos;
        do {
            const auto& start = end + 1;
            // 在 s 中查找 delim, start。用 find 查询可以避免下标访问在缺失时插入新键。
            end = s.find(delim, start);
            result.emplace_back(s.substr(start, end - start));
        } while (end != string::npos); 
        return result;
    }
    
    template<typename T>
    string to_str(const T& t) {
        stringstream ss;
        ss << get<0>(t) << "," << get<1>(t) << ","
           << get<2>(t) << "," << get<3>(t);
        return ss.str();
    }
};
}

using Solution = method1::Solution;
