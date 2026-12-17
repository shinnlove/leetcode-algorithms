// LeetCode 381 · O(1) 时间插入、删除和获取随机元素 - 允许重复 / Insert Delete GetRandom O(1) - Duplicates allowed · Hard
// 配套笔记  ../LT_0381_数据结构设计_O(1)_时间插入、删除和获取随机元素_-_允许重复.md
// 允许重复值时索引映射改为索引集合。
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #491
// https://leetcode.cn/problems/insert-delete-getrandom-o1-duplicates-allowed/
// 哈希计数
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/381.%20Insert%20Delete%20GetRandom%20O%281%29%20-%20Duplicates%20allowed
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希计数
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
