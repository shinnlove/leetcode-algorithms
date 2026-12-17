// LeetCode 281 · 锯齿迭代器 / Zigzag Iterator · Medium
// 配套笔记  ../LT_0281_数据结构设计_锯齿迭代器.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2],[3,4,5,6]] → [1,3,2,4,5,6]
// 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
// 14_数据结构设计 / 02_容器与交互设计 · 全局 #1490
// https://leetcode.cn/problems/zigzag-iterator/
// Two-Pointers、Queue of Pointers
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/zigzag-iterator.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// To iterate through multiple vectors in zigzag order, we need to alternate between vectors while tracking our position in each. The key insight is to maintain two pointers: one for the current vector and one for the current element index. We cycle through vectors in round-robin fashion, and when we complete a full round across all vectors, we advance the element `index`. This ensures we visit elements in the correct zigzag o…
// 两个向量共 n 个元素。按指针轮流读，next/hasNext 对两路均为 O(1)，指针 O(1)。若构造时复制输入，则另占 O(n)。
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/zigzag-iterator.md
namespace method1 {
class ZigzagIterator {
private:
    vector<vector<int>> vectors;
    // pointer to vector, and pointer to element
    int pVec = 0, pElem = 0;
    int totalNum = 0, outputCount = 0;

public:
    ZigzagIterator(vector<int>& v1, vector<int>& v2) {
        vectors.push_back(v1);
        vectors.push_back(v2);

        for (const auto& vec : vectors) {
            totalNum += vec.size();
        }
    }

    int next() {
        int iterNum = 0;
        int ret = -1;
        bool found = false;

        // 边界自测  令 iterNum 恰好等于 vectors.size()，不会进入循环体。若改变比较符号，最小反例是什么？
        while (iterNum < vectors.size()) {
            vector<int>& currVec = vectors[pVec];

            if (pElem < currVec.size()) {
                ret = currVec[pElem];
                outputCount += 1;
                found = true;
            }

            iterNum += 1;
            pVec = (pVec + 1) % vectors.size();

            // increment the element pointer once iterating all vectors
            if (pVec == 0)
                pElem += 1;

            if (found)
                return ret;
        }

        // one should raise an exception here.
        return 0;
    }

    bool hasNext() {
        return outputCount < totalNum;
    }
};
}

// 解法 2 · Queue of Pointers
// Using a queue to manage pointers provides a cleaner and more efficient approach. Instead of scanning through all vectors on each call, we maintain a queue of (vector `index`, element `index`) pairs representing which elements are ready to be returned. After returning an element, we add the pointer for the next element in that vector (if any) to the back of the queue. This naturally handles vectors of different lengths and e…
// 时间: O(1) 空间: O(K)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/zigzag-iterator.md
namespace method2 {
class ZigzagIterator {
private:
    vector<vector<int>> vectors;
    queue<pair<int, int>> q;

public:
    ZigzagIterator(vector<int>& v1, vector<int>& v2) {
        vectors.push_back(v1);
        vectors.push_back(v2);

        for (int index = 0; index < vectors.size(); index++) {
            if (vectors[index].size() > 0) {
                // <index_to_vec, index_to_element_within_vec>
                q.push({index, 0});
            }
        }
    }

    int next() {
        // <index_to_vec, index_to_element_within_vec>
        pair<int, int> pointer = q.front();
        q.pop();

        int vecIndex = pointer.first;
        int elemIndex = pointer.second;
        int nextElemIndex = elemIndex + 1;

        // append the pointer for the next round
        // if there are some elements left.
        // 边界自测  令 nextElemIndex 恰好等于 vectors[vecIndex].size()，不会进入这一分支。若改变比较符号，最小反例是什么？
        if (nextElemIndex < vectors[vecIndex].size()) {
            q.push({vecIndex, nextElemIndex});
        }

        return vectors[vecIndex][elemIndex];
    }

    bool hasNext() {
        return q.size() > 0;
    }
};
}

using ZigzagIterator = method1::ZigzagIterator;
