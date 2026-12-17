// LeetCode 414 · 第三大的数 / Third Maximum Number · Easy
// 配套笔记  ../LT_0414_排序与分治_第三大的数.md
// 维护三个不同的最大值，小心哨兵与 int 下界。
// 手算样例 1（参数列表 → 参考结果）  [[3,2,1]] → 1
// 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
// 21_排序与分治 / 03_排序应用与分治构造 · 全局 #469
// https://leetcode.cn/problems/third-maximum-number/
// 一次遍历、$O(n)$
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0414.Third%20Maximum%20Number/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/414.%20Third%20Maximum%20Number
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 求第三大且需去重。排序后去重再取下标可行，但题目希望线性时间、常数空间。 维护三个变量 $m_1>m_2>m_3$，遇到已记录的值跳过，插入时整体右移。遍历结束若 $m_3$ 仍为哨兵，说明不足三个不同值，返回最大值。 相等必须跳过，否则同一数字会占满三个槽位。 我们可以使用三个变量 $m_1$, $m_2$, $m_3$ 分别表示数组中的第一大、第二大和第三大的数。初始时，我们将这三个变量都赋值为负无穷大。 然后，我们遍历数组中的每个数，对于每个数，我们将其与 $m_1$, $m_2$, $m_3$ 进行比较，根据比较的结果更新这三个变量。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0414.Third%20Maximum%20Number/README.md
namespace method1 {
class Solution {
public:
    int thirdMax(vector<int>& nums) {
        long m1 = LONG_MIN, m2 = LONG_MIN, m3 = LONG_MIN;
        for (int num : nums) {
            if (num == m1 || num == m2 || num == m3) continue;
            // 边界自测  令 num 恰好等于 m1，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (num > m1) {
                m3 = m2;
                m2 = m1;
                m1 = num;
            } else if (num > m2) {
                m3 = m2;
                m2 = num;
            } else if (num > m3) {
                m3 = num;
            }
        }
        return (int) (m3 != LONG_MIN ? m3 : m1);
    }
};
}

// 解法 2 · $O(n)$
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/414.%20Third%20Maximum%20Number
namespace method2 {
class Solution {
 public:
  int thirdMax(vector<int>& nums) {
    // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
    priority_queue<int, vector<int>, greater<>> minHeap;
    unordered_set<int> seen;

    for (const int num : nums)
      if (!seen.contains(num)) {
        seen.insert(num);
        minHeap.push(num);
        if (minHeap.size() > 3)
          minHeap.pop();
      }

    if (minHeap.size() == 2)
      minHeap.pop();

    return minHeap.top();
  }
};
}

// 解法 3 · 使用set
// 用set去算，set的时间复杂度是O(n)。set的remove()方法可以去除某个值，不过每次只能去除一个。
// 用set去算，set的时间复杂度是O(n)。set的remove()方法可以去除某个值，不过每次只能去除一个。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/400-499/414.%20Third%20Maximum%20Number%20%E7%AC%AC%E4%B8%89%E5%A4%A7%E7%9A%84%E6%95%B0.md
namespace method3 {
class Solution {
public:
    int thirdMax(vector<int>& nums) {
        set<int> s;
        for (int num : nums) {
            s.insert(num);
        }
        if (s.size() < 3) {
            return maxset(s);
        }
        s.erase(maxset(s));
        s.erase(maxset(s));
        return maxset(s);
    }
private:
    int maxset(set<int> &s) {
        // 1. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int res = INT_MIN;
        for (int c : s) {
            // 2. res 是滚动维护的历史最大值。新候选 c 不能改进时保留原值。
            res = max(res, c);
        }
        return res;
    }
};
}

using Solution = method1::Solution;
