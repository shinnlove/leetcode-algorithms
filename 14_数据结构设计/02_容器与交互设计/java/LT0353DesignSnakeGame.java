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
 * LeetCode 353 · 贪吃蛇 / Design Snake Game · Medium
 * 配套笔记  ../LT_0353_数据结构设计_贪吃蛇.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #970
 * https://leetcode.cn/problems/design-snake-game/
 * 双端队列模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0353.Design%20Snake%20Game/README.md
 */
public class LT0353DesignSnakeGame {
    /**
     * 解法 1 · 双端队列模拟
     * 模拟贪吃蛇：越界或咬身结束，吃到食物变长。身体是队列，头尾变动频繁。 双端队列存身体（头在队首），集合判碰撞。先算新头：出界则 $-1$；吃到则加分且不丢尾，否则弹出尾并移出集合。再判新头是否在身上，最后入队。尾先移除才能正确处理「紧随旧尾」的格子。 我们可以使用双端队列来模拟蛇的移动。 定义一个双端队列 $q$，其中保存蛇的身体坐标，队头为蛇头，队尾为蛇尾。同时使用一个集合 $vis$ 来保存蛇的身体坐标，用于快速判断蛇头是否与蛇身相撞。 定义一个变量 $score$ 来保存蛇的得分，初始值为 $0$；定义一个变量 $idx$ 来保存当前食物的索引，初始值为 $0$。 每次移动时，首先判断蛇头是否与边界相撞，如果相撞则游戏结束，返回 $-1$；否则，判断蛇头是否与食物重合，如果重合则蛇的得分加 $1$，同时食物索引 $idx$ 加 $1$；否则，蛇的身体长度不变，需要将蛇尾从队尾弹出，并从集合 $vis$ 中删除对应的坐标。
     * 时间复杂度 O(k)，空间复杂度 O(k)。其中 k 为移动的次数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0353.Design%20Snake%20Game/README.md
     */
    public static class Method1 {
        public static class SnakeGame {
            private int m;
            private int n;
            private int[][] food;
            private int score;
            private int idx;
            private Deque<Integer> q = new ArrayDeque<>();
            private Set<Integer> vis = new HashSet<>();

            public SnakeGame(int width, int height, int[][] food) {
                m = height;
                n = width;
                this.food = food;
                q.offer(0);
                vis.add(0);
            }

            public int move(String direction) {
                // 模拟贪吃蛇：越界或咬身结束，吃到食物变长。身体是队列，头尾变动频繁。 双端队列存身体（头在队首），集合判碰撞。先算新头：出界则 -1；吃到则加分且不丢尾，否则弹出尾并移出集合。再判新头是否在身上，最后入队。尾先移除才能正确处理「紧随旧尾」的格子。
                int p = q.peekFirst();
                int i = p / n, j = p % n;
                int x = i, y = j;
                if ("U".equals(direction)) {
                    --x;
                } else if ("D".equals(direction)) {
                    ++x;
                } else if ("L".equals(direction)) {
                    --y;
                } else {
                    ++y;
                }
                if (x < 0 || x >= m || y < 0 || y >= n) {
                    return -1;
                }
                if (idx < food.length && x == food[idx][0] && y == food[idx][1]) {
                    ++score;
                    ++idx;
                } else {
                    int t = q.pollLast();
                    // 样例 1 中，观察本行执行后 vis 的变化（节选）  [] → [] → [5]。
                    vis.remove(t);
                }
                int cur = f(x, y);
                if (vis.contains(cur)) {
                    return -1;
                }
                q.offerFirst(cur);
                vis.add(cur);
                return score;
            }

            private int f(int i, int j) {
                return i * n + j;
            }
        }
    }


    /**
     * 解法 2 · Queue and 哈希集合
     * The snake game requires tracking the snake's body as it moves and grows. A deque (double-ended queue) is perfect because we add to the front (new head position) and remove from the back (tail moves forward). To quickly check whether the snake bites itself, we also maintain a hash set of all occupied cells. When the snake eats food, the tail stays in place so the snake grows. The score equals the number of food items eaten, …
     * 时间: 空间: O(W × H + N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-snake-game.md
     */
    public static class Method2 {
        public static class SnakeGame {

            HashMap<Pair<Integer, Integer>, Boolean> snakeMap;
            Deque<Pair<Integer, Integer>> snake;
            int[][] food;
            int foodIndex;
            int width;
            int height;


            public SnakeGame(int width, int height, int[][] food) {
                this.width = width;
                this.height = height;
                this.food = food;
                this.snakeMap = new HashMap<Pair<Integer, Integer>, Boolean>();
                this.snakeMap.put(new Pair<Integer, Integer>(0,0), true); // intially at [0][0]
                this.snake = new LinkedList<Pair<Integer, Integer>>();
                this.snake.offerLast(new Pair<Integer, Integer>(0,0));
            }


            public int move(String direction) {

                Pair<Integer, Integer> snakeCell = this.snake.peekFirst();
                // 样例 1 中，观察本行执行后 newHeadRow 的变化（节选）  0 → 0 → 1 → 1。
                int newHeadRow = snakeCell.getKey();
                int newHeadColumn = snakeCell.getValue();

                switch (direction) {
                case "U":
                    newHeadRow--;
                    break;
                case "D":
                    newHeadRow++;
                    break;
                case "L":
                    newHeadColumn--;
                    break;
                case "R":
                    newHeadColumn++;
                    break;
                }

                Pair<Integer, Integer> newHead = new Pair<Integer, Integer>(newHeadRow, newHeadColumn);
                Pair<Integer, Integer> currentTail = this.snake.peekLast();

                // Boundary conditions.
                boolean crossesBoundary1 = newHeadRow < 0 || newHeadRow >= this.height;
                boolean crossesBoundary2 = newHeadColumn < 0 || newHeadColumn >= this.width;

                // Checking if the snake bites itself.
                boolean bitesItself = this.snakeMap.containsKey(newHead) && !(newHead.getKey() == currentTail.getKey() && newHead.getValue() == currentTail.getValue());

                // If any of the terminal conditions are satisfied, then we exit with rcode -1.
                if (crossesBoundary1 || crossesBoundary2 || bitesItself) {
                    return -1;
                }

                // If there's an available food item and it is on the cell occupied by the snake after the move,
                // eat it.
                if ((this.foodIndex < this.food.length)
                    && (this.food[this.foodIndex][0] == newHeadRow)
                    && (this.food[this.foodIndex][1] == newHeadColumn)) {
                    this.foodIndex++;
                } else {
                    this.snake.pollLast();
                    this.snakeMap.remove(currentTail);
                }

                // A new head always gets added
                this.snake.addFirst(newHead);

                // Also add the head to the set
                this.snakeMap.put(newHead, true);

                return this.snake.size() - 1;
            }

        }
    }

    /**
     * 解法 3 · 广度优先搜索、哈希集合
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/353.%20Design%20Snake%20Game
     */
    public static class Method3 {
        public static class SnakeGame {
          /**
           * Initialize your data structure here.
           *
           * @param width  - screen width
           * @param height - screen height
           * @param food   - A list of food positions E.g food = [[1,1], [1,0]] means the
           *               first food is positioned at [1,1], the second is at [1,0].
           */
          public SnakeGame(int width, int height, int[][] food) {
            this.width = width;
            this.height = height;
            this.food = food;
            lookup.add(getId(0, 0));
            body.offerLast(getId(0, 0));
          }

          /**
           * Moves the snake.
           *
           * @param direction - 'U' = Up, 'L' = Left, 'R' = Right, 'D' = Down
           * @return The game's score after the move. Return -1 if game over. Game over
           *         when snake crosses the screen boundary or bites its body.
           */
          public int move(String direction) {
            // the old head's position
            int i = body.peekFirst() / width;
            int j = body.peekFirst() % width;

            // Update the head's position and check if it's out-of-bounds.
            if (direction.equals("U") && --i < 0)
              return -1;
            if (direction.equals("L") && --j < 0)
              return -1;
            if (direction.equals("R") && ++j == width)
              return -1;
            if (direction.equals("D") && ++i == height)
              return -1;

            final int newHead = getId(i, j);

            // 1. Eat food and increase the size by 1.
            if (k < food.length && i == food[k][0] && j == food[k][1]) {
              lookup.add(newHead);
              body.offerFirst(newHead);
              ++k;
              return ++score;
            }

            // 2. new head != old tail and eat body!
            if (newHead != body.peekLast() && lookup.contains(newHead))
              return -1;

            // 3. normal case
            // Remove the old tail first, then add new head because new head may be in
            // old tail's position.
            lookup.remove(body.peekLast());
            // 样例 1 中，观察本行执行后 lookup 的变化（节选）  [1] → [4] → [2,5]。
            lookup.add(newHead);
            body.pollLast();
            body.offerFirst(newHead);
            return score;
          }

          private int width;
          private int height;
          private int score = 0;
          private int k = 0; // food's index
          private int[][] food;
          private Set<Integer> lookup = new HashSet<>();
          private Deque<Integer> body = new ArrayDeque<>(); // snake's body

          private int getId(int i, int j) {
            return i * width + j;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(353, new Class<?>[]{Method1.SnakeGame.class, Method2.SnakeGame.class, Method3.SnakeGame.class}, CASES);
    }

    private static final String CASES = "{\"id\":353,\"name\":\"move\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"SnakeGame\",\"move\",\"move\",\"move\",\"move\",\"move\",\"move\"],[[3,2,[[1,2],[0,1]]],[\"R\"],[\"D\"],[\"R\"],[\"U\"],[\"L\"],[\"U\"]]],\"expected\":[null,0,0,1,1,2,-1]}]}";
}
