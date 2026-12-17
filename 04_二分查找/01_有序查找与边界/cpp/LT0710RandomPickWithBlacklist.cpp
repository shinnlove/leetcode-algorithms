// LeetCode 710 · 黑名单中的随机数 / Random Pick with Blacklist · Hard
// 04_二分查找 / 01_有序查找与边界 · 全局 #1975
// https://leetcode.cn/problems/random-pick-with-blacklist/
// 哈希表、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0710.Random%20Pick%20with%20Blacklist/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/710.%20Random%20Pick%20with%20Blacklist
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 要从 $[0, n)$ 中等概率抽取不在黑名单中的整数， $n$ 很大而黑名单相对较短，每次现场扫描或拒绝采样都可能反复撞上黑名单。 合法整数恰好有 $k=n-|B|$ 个。若能把 $[0, k)$ 中「被拉黑」的位置一一映射到 $[k, n)$ 中的白名单，则只需在 $[0, k)$ 上均匀取数，再按映射替换即可。 预处理时把黑名单放入集合，从 $i=k$ 起跳过黑名单，将每个小于 $k$ 的黑名单值映到下一个可用的大号。 $pick$ 时取 $x\in[0,k)$，查表得 $d.get(x,x)$。
// B 个黑名单项。哈希重映射预处理期望 O(B)，pick 期望 O(1)，存储 O(B)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0710.Random%20Pick%20with%20Blacklist/README.md
namespace method1 {
class Solution {
public:
    unordered_map<int, int> d;
    int k;

    Solution(int n, vector<int>& blacklist) {
        k = n - blacklist.size();
        int i = k;
        unordered_set<int> black(blacklist.begin(), blacklist.end());
        for (int& b : blacklist) {
            if (b < k) {
                while (black.count(i)) ++i;
                d[b] = i++;
            }
        }
    }

    int pick() {
        int x = rand() % k;
        return d.count(x) ? d[x] : x;
    }
};

/**
 * Your Solution object will be instantiated and called as such:
 * Solution* obj = new Solution(n, blacklist);
 * int param_1 = obj->pick();
 */
}

// 解法 2 · 哈希计数
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 Constructor pick(): O(／blacklist／)，空间 O(／blacklist／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/710.%20Random%20Pick%20with%20Blacklist
namespace method2 {
class Solution {
 public:
  Solution(int n, vector<int>& blacklist) : validRange(n - blacklist.size()) {
    for (const int b : blacklist)
      map[b] = -1;

    int maxAvailable = n - 1;

    for (const int b : blacklist)
      if (b < validRange) {
        // Find the slot that haven't been used.
        while (map.contains(maxAvailable))
          --maxAvailable;
        map[b] = maxAvailable--;
      }
  }

  int pick() {
    const int num = rand() % validRange;
    const auto it = map.find(num);
    return it == map.cend() ? num : it->second;
  }

 private:
  const int validRange;
  unordered_map<int, int> map;
};
}

// 解法 3 · 二分查找、排序
// 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 ctor: O(blogb)，空间 O(b)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/random-pick-with-blacklist.cpp
namespace method3 {
class Solution {
public:
    Solution(int N, vector<int> blacklist) :
        n_(N - blacklist.size()),
        blacklist_(blacklist) {
		
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(blacklist_.begin(), blacklist_.end());
    }

    int pick() {
        int index = rand() % n_;
        int left = 0, right = blacklist_.size() - 1;
        while (left <= right) {
            auto mid = left + (right - left) / 2;
            if (index + mid < blacklist_[mid]) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return index + left;
    }

private:        
    int n_;
    vector<int> blacklist_;
};
}

using Solution = method1::Solution;
