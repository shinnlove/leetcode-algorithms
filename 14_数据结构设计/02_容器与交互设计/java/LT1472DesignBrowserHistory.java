package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 1472 · 设计浏览器历史记录 / Design Browser History · Medium
 * 配套笔记  ../LT_1472_数据结构设计_设计浏览器历史记录.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #763
 * https://leetcode.cn/problems/design-browser-history/
 * 双栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1472.Design%20Browser%20History/README.md
 */
public class LT1472DesignBrowserHistory {
    /**
     * 解法 1 · 双栈
     * $visit$ 会丢掉前进历史， $back$/$forward$ 在一条时间线上移动。用栈 $stk1$ 保存到当前页的路径， $stk2$ 保存前进页。访问新页时压入 $stk1$ 并清空 $stk2$；后退把页弹到 $stk2$，前进则反向弹回。 我们可以使用两个栈 $stk1$ 和 $stk2$ 分别存储浏览后退页面和前进页面。初始时 $stk1$ 包含 $homepage$，而 $stk2$ 为空。
     * 调用 visit(url) 时，我们将 url 加入 stk1，并清空 stk2。时间复杂度 O(1)。 调用 back(steps) 时，我们将 stk1 的栈顶元素弹出并加入 stk2，重复这一操作 steps 次，直到 stk1 的长度为 1 或者 steps 为 0。最后返回 stk1 的栈顶元素。时间复杂度 O(steps)。 调用 forward(steps) 时，我们将 stk2 的栈顶元素弹出并加入 stk1，重复这一操作 steps 次，直到 stk2 为空或者 steps 为 0。最后返回 stk1 的栈顶元素。时间复杂度 O(steps)。 空间复杂度 O(n)。其中 n 是浏览历史记录的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1472.Design%20Browser%20History/README.md
     */
    public static class Method1 {
        public static class BrowserHistory {
            private Deque<String> stk1 = new ArrayDeque<>();
            private Deque<String> stk2 = new ArrayDeque<>();

            public BrowserHistory(String homepage) {
                visit(homepage);
            }

            public void visit(String url) {
                // visit 会丢掉前进历史， back/forward 在一条时间线上移动。用栈 stk1 保存到当前页的路径， stk2 保存前进页。访问新页时压入 stk1 并清空 stk2；后退把页弹到 stk2，前进则反向弹回。
                stk1.push(url);
                stk2.clear();
            }

            public String back(int steps) {
                for (; steps > 0 && stk1.size() > 1; --steps) {
                    stk2.push(stk1.pop());
                }
                return stk1.peek();
            }

            public String forward(int steps) {
                for (; steps > 0 && !stk2.isEmpty(); --steps) {
                    stk1.push(stk2.pop());
                }
                return stk1.peek();
            }
        }
    }


    /**
     * 解法 2 · Dynamic Array (优化)
     * The previous approach truncates the array on each visit, which requires copying elements. We can avoid this by keeping track of the "logical" end of the array separately from its physical size. Instead of removing elements when visiting a new URL, we simply overwrite the element at the current position and update a variable that tracks how many elements are valid. This allows O(1) visit operations.
     * 时间: 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-browser-history.md
     */
    public static class Method2 {
        public static class BrowserHistory {
            private List<String> history;
            private int cur;
            private int n;

            public BrowserHistory(String homepage) {
                history = new ArrayList<>();
                history.add(homepage);
                cur = 0;
                n = 1;
            }

            public void visit(String url) {
                // 样例 1 中，观察本行执行后 cur 的变化（节选）  1 → 2 → 3 → 3。
                cur++;
                if (cur == history.size()) {
                    history.add(url);
                    n++;
                } else {
                    history.set(cur, url);
                    n = cur + 1;
                }
            }

            public String back(int steps) {
                cur = Math.max(0, cur - steps);
                return history.get(cur);
            }

            public String forward(int steps) {
                cur = Math.min(n - 1, cur + steps);
                return history.get(cur);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1472, new Class<?>[]{Method1.BrowserHistory.class, Method2.BrowserHistory.class}, CASES);
    }

    private static final String CASES = "{\"id\":1472,\"name\":\"BrowserHistory\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"BrowserHistory\",\"visit\",\"visit\",\"visit\",\"back\",\"back\",\"forward\",\"visit\",\"forward\",\"back\",\"back\"],[[\"leetcode.com\"],[\"google.com\"],[\"facebook.com\"],[\"youtube.com\"],[1],[1],[1],[\"linkedin.com\"],[2],[2],[7]]],\"expected\":[null,null,null,null,\"facebook.com\",\"google.com\",\"facebook.com\",null,\"linkedin.com\",\"google.com\",\"leetcode.com\"]}]}";
}
