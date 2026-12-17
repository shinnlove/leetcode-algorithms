// LeetCode 1762 · 能看到海景的建筑物 / Buildings With an Ocean View · Medium
// 配套笔记  ../LT_1762_栈与队列_能看到海景的建筑物.md
// 手算样例 1（参数列表 → 参考结果）  [[4,2,3,1]] → [0,2,3]
// 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
// 06_栈与队列 / 02_单调栈与队列 · 全局 #575
// https://leetcode.cn/problems/buildings-with-an-ocean-view/
// 逆序遍历求右侧最大值、Monotonic 栈、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1762.Buildings%20With%20an%20Ocean%20View/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/buildings-with-an-ocean-view.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 逆序遍历求右侧最大值
// 能看到海的楼要求右侧（海侧）没有不低于它的楼。从右往左扫，维护右侧最大值即可。 若当前高度大于 $mx$，则该下标入答案并更新 $mx$。最后把收集到的下标反转为从左到右。 我们逆序遍历数组 $height$ 每个元素 $v$，判断 $v$ 与右侧最大元素 $mx$ 的大小关系，若 $mx \lt v$，说明右侧所有元素都比当前元素小，当前位置能看到海景，加入结果数组 $ans$。然后我们更新 $mx$ 为 $v$。 遍历结束后，逆序返回 $ans$ 即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1762.Buildings%20With%20an%20Ocean%20View/README.md
namespace method1 {
class Solution {
public:
    vector<int> findBuildings(vector<int>& heights) {
        vector<int> ans;
        int mx = 0;
        for (int i = heights.size() - 1; ~i; --i) {
            // 边界自测  令 heights[i] 恰好等于 mx，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (heights[i] > mx) {
                ans.push_back(i);
                mx = heights[i];
            }
        }
        reverse(ans.begin(), ans.end());
        return ans;
    }
};
}

// 解法 2 · Monotonic 栈
// We can use a monotonic decreasing stack to efficiently track buildings with ocean views. As we scan from left to right, whenever we encounter a building that is taller than or equal to the building at the top of the stack, the stack building loses its ocean view (because this new building blocks it). We pop such buildings and push the current one. The remaining buildings in the stack at the end all have ocean views.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/buildings-with-an-ocean-view.md
namespace method2 {
class Solution {
public:
    vector<int> findBuildings(vector<int>& heights) {
        vector<int> stack;

        for (int i = 0; i < heights.size(); i++) {
            while (!stack.empty() && heights[stack.back()] <= heights[i]) {
                stack.pop_back();
            }
            stack.push_back(i);
        }

        return stack;
    }
};
}

// 解法 3 · 枚举所有候选
// A building has an ocean view if no building to its right is taller or equal in height. The ocean is to the right of all buildings. The simplest approach is to check each building individually: for every building, scan all buildings to its right and see if any of them block the view.
// 时间: O(n ^ 2) 空间: O(n) for the output array.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/buildings-with-an-ocean-view.md
namespace method3 {
class Solution {
public:
    vector<int> findBuildings(vector<int>& heights) {
        int n = heights.size();
        vector<int> res;

        for (int i = 0; i < n; i++) {
            bool flag = true;
            // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < n; j++) {
                if (heights[i] <= heights[j]) {
                    flag = false;
                    break;
                }
            }
            if (flag) res.push_back(i);
        }

        return res;
    }
};
}

using Solution = method1::Solution;
