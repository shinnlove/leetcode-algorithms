package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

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
 * LeetCode 2751 · 机器人碰撞 / Robot Collisions · Hard
 * 配套笔记  ../LT_2751_栈与队列_机器人碰撞.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,4,3,2,1],[2,17,9,15,10],"RRRRR"] → [2,17,9,15,10]
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #1480
 * https://leetcode.cn/problems/robot-collisions/
 * 栈模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2751.Robot%20Collisions/README.md
 */
public class LT2751RobotCollisions {
    public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
        return new Method1.Solution().survivedRobotsHealths(positions, healths, directions);
    }

    /**
     * 解法 1 · 栈模拟
     * 同一直线上的机器人相向碰撞，健康度较小者消失、较大者减一，相同则同归于尽，求按原顺序剩下的健康度。按时间模拟碰撞需要处理多对相遇，坐标范围大。 按位置排序后，向右者入栈，向左者与栈顶连续对撞，直到自身消失或栈中不再有向右者。存活者按原下标筛出健康度仍为正的项。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是机器人的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2751.Robot%20Collisions/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
                int n = positions.length;
                Integer[] idx = new Integer[n];
                Arrays.setAll(idx, i -> i);
                Arrays.sort(idx, (a, b) -> positions[a] - positions[b]);

                Deque<Integer> stk = new ArrayDeque<>();

                for (int i : idx) {
                    if (directions.charAt(i) == 'R') {
                        // 1. 样例 1 中，观察本行执行后 stk 的变化（节选）  [4] → [3,4] → [2,3,4] → [1,2,3,4]。
                        stk.push(i);
                        continue;
                    }

                    while (!stk.isEmpty() && healths[i] > 0) {
                        int j = stk.peek();

                        if (healths[j] > healths[i]) {
                            healths[j]--;
                            healths[i] = 0;
                        } else if (healths[j] < healths[i]) {
                            healths[i]--;
                            healths[j] = 0;
                            stk.pop();
                        } else {
                            healths[i] = healths[j] = 0;
                            stk.pop();
                            break;
                        }
                    }
                }

                List<Integer> ans = new ArrayList<>();
                for (int h : healths) {
                    // 2. 边界自测  令 h 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (h > 0) {
                        ans.add(h);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序、栈
     * 与首解相比，省去双端队列。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2751.%20Robot%20Collisions
     */
    public static class Method2 {
        public static class Robot {
          public int index;
          public int position;
          public int health;
          public char direction;
          public Robot(int index, int position, int health, char direction) {
            this.index = index;
            this.position = position;
            this.health = health;
            this.direction = direction;
          }
        }

        public static class Solution {
          public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
            List<Integer> ans = new ArrayList<>();
            Robot[] robots = new Robot[positions.length];
            List<Robot> stack = new ArrayList<>(); // running robots

            for (int i = 0; i < positions.length; ++i)
              robots[i] = new Robot(i, positions[i], healths[i], directions.charAt(i));

            Arrays.sort(robots, Comparator.comparingInt((Robot robot) -> robot.position));

            for (Robot robot : robots) {
              if (robot.direction == 'R') {
                stack.add(robot);
                continue;
              }
              // Collide with robots going right if any.
              while (!stack.isEmpty() && stack.get(stack.size() - 1).direction == 'R' && robot.health > 0) {
                if (stack.get(stack.size() - 1).health == robot.health) {
                  stack.remove(stack.size() - 1);
                  robot.health = 0;
                } else if (stack.get(stack.size() - 1).health < robot.health) {
                  stack.remove(stack.size() - 1);
                  robot.health -= 1;
                } else { // stack[-1].health > robot.health
                  stack.get(stack.size() - 1).health -= 1;
                  robot.health = 0;
                }
              }
              if (robot.health > 0)
                stack.add(robot);
            }

            stack.sort(Comparator.comparingInt((Robot robot) -> robot.index));

            for (Robot robot : stack)
              ans.add(robot.health);

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 排序
     * 推荐先完成本题的简单版本：735. 行星碰撞，我的题解。 从左到右遍历这些机器人（需要先按照位置排序），向右的机器人会和向左的机器人碰撞。 遍历到一个向左的机器人时，我们需要找到左边最近的未移除的机器人。这可以用一个栈维护。 如果当前机器人向右，那么直接入栈，继续向后遍历。 如果当前机器人向左，设其健康度为 $h$，栈顶机器人的健康度为 $top$，分类讨论： - 如果 $top > h$，那么移除当前机器人，$top$ 减一。 - 如果 $top = h$，那么两个机器人都移除。 - 如果 $top < h$，那么移除栈顶机器人，$h$ 减一。 - 如此循环，直到当前机器人被移除，或者栈顶为空。 ⚠注意：比大小的这两个健康度都是正整数，所以减一的那个健康度一定大于 $1$。所以减一后，健康度大于 $0$。 代码实现时，直接在 $healths$ 上修改，移除机器人 $i$ 相当于把 $healths[i]$ 置为 $0$。
     * 时间复杂度：O(nlog n)，其中 n 是 positions 的长度。瓶颈在排序上。虽然我们写了个二重循环，但每个元素至多入栈出栈各一次，所以二重循环的总循环次数是 O(n) 的。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/351/d/README.md
     */
    public static class Method3 {
        public static class Solution {
            public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
                int n = positions.length;
                // 创建一个下标数组，对下标数组排序，这样不会打乱输入顺序
                Integer[] idx = new Integer[n];
                for (int i = 0; i < n; i++) {
                    idx[i] = i;
                }
                Arrays.sort(idx, (i, j) -> positions[i] - positions[j]);

                int[] st = new int[n];
                int top = -1;
                for (int i : idx) {
                    if (directions.charAt(i) == 'R') { // 机器人 i 向右
                        st[++top] = i;
                        continue;
                    }
                    while (top >= 0) { // 栈顶机器人向右
                        int j = st[top];
                        if (healths[j] > healths[i]) { // 栈顶机器人的健康度大
                            healths[i] = 0; // 移除机器人 i
                            healths[j]--;
                            break;
                        }
                        if (healths[j] == healths[i]) { // 健康度一样大，都移除
                            healths[i] = 0;
                            healths[j] = 0;
                            top--;
                            break;
                        }
                        // 机器人 i 的健康度大
                        healths[i]--;
                        healths[j] = 0; // 移除机器人 j
                        top--;
                    }
                }

                // 返回幸存机器人的健康度
                List<Integer> ans = new ArrayList<>();
                for (int h : healths) {
                    // 边界自测  令 h 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (h > 0) {
                        ans.add(h);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2751, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2751,\"name\":\"survivedRobotsHealths\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,4,3,2,1],[2,17,9,15,10],\"RRRRR\"],\"expected\":[2,17,9,15,10]},{\"inputs\":[[3,5,2,6],[10,10,15,12],\"RLRL\"],\"expected\":[14]},{\"inputs\":[[1,2,5,6],[10,10,11,11],\"RLRL\"],\"expected\":[]}]}";
}
