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
 * LeetCode 2353 · 设计食物评分系统 / Design a Food Rating System · Medium
 * 配套笔记  ../LT_2353_数据结构设计_设计食物评分系统.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1182
 * https://leetcode.cn/problems/design-a-food-rating-system/
 * 哈希表 + 有序集合、堆、Sorted Set
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2353.Design%20a%20Food%20Rating%20System/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-a-food-rating-system.md
 */
public class LT2353DesignAFoodRatingSystem {
    /**
     * 解法 1 · 哈希表 + 有序集合
     * 要按菜系查询评分最高、字典序最小的食物，并支持改分。调用达 $2 × 10^4$，每次线性扫描过慢。 每个菜系用有序集合存 $(-rating, food)$，另用哈希表记下食物的当前评分与菜系。改分时删除旧二元组、插入新二元组；查询取集合首元的食物名。
     * 时间复杂度方面，构造函数的时间复杂度为 O(n log n)，其中 n 是食物的数量。其余操作的时间复杂度为 O(log n)。空间复杂度为 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2353.Design%20a%20Food%20Rating%20System/README.md
     */
    public static class Method1 {
        public static class FoodRatings {
            private Map<String, TreeSet<Pair<Integer, String>>> d = new HashMap<>();
            private Map<String, Pair<Integer, String>> g = new HashMap<>();
            private final Comparator<Pair<Integer, String>> cmp = (a, b) -> {
                if (!a.getKey().equals(b.getKey())) {
                    return b.getKey().compareTo(a.getKey());
                }
                return a.getValue().compareTo(b.getValue());
            };

            public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
                for (int i = 0; i < foods.length; ++i) {
                    // 1. 样例 1 中，观察本行执行后 food 的变化（节选）  "kimchi" → "miso" → "sushi" → "moussaka"。
                    String food = foods[i], cuisine = cuisines[i];
                    int rating = ratings[i];
                    // 2. 只有第一次遇到键 cuisine 才创建并写入 d，后续操作都复用同一份值。
                    d.computeIfAbsent(cuisine, k -> new TreeSet<>(cmp)).add(new Pair<>(rating, food));
                    g.put(food, new Pair<>(rating, cuisine));
                }
            }

            public void changeRating(String food, int newRating) {
                Pair<Integer, String> old = g.get(food);
                int oldRating = old.getKey();
                String cuisine = old.getValue();
                g.put(food, new Pair<>(newRating, cuisine));
                d.get(cuisine).remove(new Pair<>(oldRating, food));
                d.get(cuisine).add(new Pair<>(newRating, food));
            }

            public String highestRated(String cuisine) {
                return d.get(cuisine).first().getValue();
            }
        }

        /**
         * Your FoodRatings object will be instantiated and called as such:
         * FoodRatings obj = new FoodRatings(foods, cuisines, ratings);
         * obj.changeRating(food,newRating);
         * String param_2 = obj.highestRated(cuisine);
         */
    }

    /**
     * 解法 2 · 堆
     * Using a max-heap (priority queue) for each cuisine allows us to quickly access the highest-rated food. The challenge is handling rating updates: removing an element from the middle of a heap is expensive. Instead, we use lazy deletion. When a rating changes, we push a new entry with the updated rating. When querying, we check if the top entry's rating matches the current rating in our hash map. If not, it is stale, and we p…
     * 时间: 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-a-food-rating-system.md
     */
    public static class Method2 {
        public static class FoodRatings {
            private Map<String, Integer> foodToRating;
            private Map<String, String> foodToCuisine;
            private Map<String, PriorityQueue<Food>> cuisineToHeap;

            private static class Food {
                int rating;
                String name;

                Food(int rating, String name) {
                    this.rating = rating;
                    this.name = name;
                }
            }

            public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
                foodToRating = new HashMap<>();
                foodToCuisine = new HashMap<>();
                cuisineToHeap = new HashMap<>();

                for (int i = 0; i < foods.length; i++) {
                    // 样例 1 中，观察本行执行后 foodToRating 的变化（节选）  {"kimchi":9} → {"kimchi":9,"miso":12} → {"kimchi":9,"sushi":8,"miso":12}。
                    foodToRating.put(foods[i], ratings[i]);
                    foodToCuisine.put(foods[i], cuisines[i]);
                    cuisineToHeap
                        .computeIfAbsent(cuisines[i], k -> new PriorityQueue<>(
                            (a, b) -> a.rating == b.rating ? a.name.compareTo(b.name) : b.rating - a.rating))
                        .offer(new Food(ratings[i], foods[i]));
                }
            }

            public void changeRating(String food, int newRating) {
                String cuisine = foodToCuisine.get(food);
                foodToRating.put(food, newRating);
                cuisineToHeap.get(cuisine).offer(new Food(newRating, food));
            }

            public String highestRated(String cuisine) {
                PriorityQueue<Food> heap = cuisineToHeap.get(cuisine);
                while (!heap.isEmpty()) {
                    Food top = heap.peek();
                    if (foodToRating.get(top.name) == top.rating) {
                        return top.name;
                    }
                    heap.poll();
                }
                return "";
            }
        }
    }

    /**
     * 解法 3 · Sorted Set
     * A sorted set (like `TreeSet` or `SortedSet`) maintains elements in sorted order and supports efficient insertion, deletion, and access to the minimum/maximum element. For each cuisine, we store `(negative rating, food name)` pairs so the smallest element corresponds to the highest rating. When updating a rating, we remove the old entry and insert the new one. Querying simply returns the first element of the set.
     * 时间: 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-a-food-rating-system.md
     */
    public static class Method3 {
        public static class FoodRatings {
            private Map<String, Integer> foodToRating;
            private Map<String, String> foodToCuisine;
            private Map<String, TreeSet<FoodPair>> cuisineToSortedSet;

            private static class FoodPair {
                int rating;
                String food;

                FoodPair(int rating, String food) {
                    this.rating = rating;
                    this.food = food;
                }
            }

            public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
                foodToRating = new HashMap<>();
                foodToCuisine = new HashMap<>();
                cuisineToSortedSet = new HashMap<>();

                for (int i = 0; i < foods.length; i++) {
                    // 样例 1 中，观察本行执行后 foodToRating 的变化（节选）  {"kimchi":9} → {"kimchi":9,"miso":12} → {"kimchi":9,"sushi":8,"miso":12}。
                    foodToRating.put(foods[i], ratings[i]);
                    foodToCuisine.put(foods[i], cuisines[i]);
                    cuisineToSortedSet.computeIfAbsent(cuisines[i], k -> new TreeSet<>((a, b) -> {
                        if (a.rating != b.rating) return b.rating - a.rating;
                        return a.food.compareTo(b.food);
                    })).add(new FoodPair(ratings[i], foods[i]));
                }
            }

            public void changeRating(String food, int newRating) {
                String cuisine = foodToCuisine.get(food);
                int oldRating = foodToRating.get(food);
                TreeSet<FoodPair> set = cuisineToSortedSet.get(cuisine);
                set.remove(new FoodPair(oldRating, food));
                foodToRating.put(food, newRating);
                set.add(new FoodPair(newRating, food));
            }

            public String highestRated(String cuisine) {
                return cuisineToSortedSet.get(cuisine).first().food;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2353, new Class<?>[]{Method1.FoodRatings.class, Method2.FoodRatings.class, Method3.FoodRatings.class}, CASES);
    }

    private static final String CASES = "{\"id\":2353,\"name\":\"FoodRatings\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"FoodRatings\",\"highestRated\",\"highestRated\",\"changeRating\",\"highestRated\",\"changeRating\",\"highestRated\"],[[[\"kimchi\",\"miso\",\"sushi\",\"moussaka\",\"ramen\",\"bulgogi\"],[\"korean\",\"japanese\",\"japanese\",\"greek\",\"japanese\",\"korean\"],[9,12,8,15,14,7]],[\"korean\"],[\"japanese\"],[\"sushi\",16],[\"japanese\"],[\"ramen\",16],[\"japanese\"]]],\"expected\":[null,\"kimchi\",\"ramen\",null,\"sushi\",null,\"ramen\"]}]}";
}
