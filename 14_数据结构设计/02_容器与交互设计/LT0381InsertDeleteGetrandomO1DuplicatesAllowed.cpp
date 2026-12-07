// LeetCode 381 · O(1) 时间插入、删除和获取随机元素 - 允许重复 / Insert Delete GetRandom O(1) - Duplicates allowed · Hard
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #491
// https://leetcode.cn/problems/insert-delete-getrandom-o1-duplicates-allowed/
// 哈希计数
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/381.%20Insert%20Delete%20GetRandom%20O%281%29%20-%20Duplicates%20allowed
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希计数
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(1)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/381.%20Insert%20Delete%20GetRandom%20O%281%29%20-%20Duplicates%20allowed
namespace method1 {
struct Item {
  int val;
  int indexInMap;
};

class RandomizedCollection {
 public:
  bool insert(int val) {
    valToIndices[val].push_back(items.size());
    items.emplace_back(val, valToIndices[val].size() - 1);
    return valToIndices[val].size() == 1;
  }

  bool remove(int val) {
    if (!valToIndices.contains(val))
      return false;

    const int index = valToIndices[val].back();
    valToIndices[items.back().val][items.back().indexInMap] = index;
    valToIndices[val].pop_back();
    if (valToIndices[val].empty())
      valToIndices.erase(val);
    items[index] = items.back();
    items.pop_back();
    return true;
  }

  int getRandom() {
    const int index = rand() % items.size();
    return items[index].val;
  }

 private:
  unordered_map<int, vector<int>> valToIndices;
  vector<Item> items;
};
}

using RandomizedCollection = method1::RandomizedCollection;
