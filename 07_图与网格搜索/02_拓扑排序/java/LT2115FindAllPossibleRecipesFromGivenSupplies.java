package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;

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
 * LeetCode 2115 · 从给定原材料中找到所有可以做出的菜 / Find All Possible Recipes from Given Supplies · Medium
 * 配套笔记  ../LT_2115_图与网格搜索_从给定原材料中找到所有可以做出的菜.md
 * 手算样例 1（参数列表 → 参考结果）  [["bread"],[["yeast","flour"]],["yeast","flour","corn"]] → ["bread"]
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #626
 * https://leetcode.cn/problems/find-all-possible-recipes-from-given-supplies/
 * 拓扑排序、BFS、哈希计数、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2115.Find%20All%20Possible%20Recipes%20from%20Given%20Supplies/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2115.%20Find%20All%20Possible%20Recipes%20from%20Given%20Supplies
 */
public class LT2115FindAllPossibleRecipesFromGivenSupplies {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        return new Method1.Solution().findAllRecipes(recipes, ingredients, supplies);
    }

    public List<String> findAllRecipesV2(String[] recipes, List<List<String>> ingredients,
                                     String[] supplies) {
        return new Method2.Solution().findAllRecipes(recipes, ingredients, supplies);
    }

    /**
     * 解法 1 · 拓扑排序
     * 一道菜能否做成取决于其原料是否都能从初始供应或已做成的菜中获得，依赖关系构成有向图。若对每道菜反复检查原料，可能因相互等待而重复扫描，也难以处理链式解锁。 将原料指向依赖它的菜，入度为该菜所需原料种数。初始供应相当于入度为零的起点，拓扑序中入度降为零的菜即可做成，并可作为新的供应继续解锁。 为此建图后把 $supplies$ 当作队列做拓扑排序，入度归零的菜加入答案。
     * V 个配方及原料，E 个依赖。记录邻接表和入度，拓扑推进时间、辅助空间均 O(V+E)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2115.Find%20All%20Possible%20Recipes%20from%20Given%20Supplies/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> findAllRecipes(
                String[] recipes, List<List<String>> ingredients, String[] supplies) {
                Map<String, List<String>> g = new HashMap<>();
                Map<String, Integer> indeg = new HashMap<>();
                for (int i = 0; i < recipes.length; ++i) {
                    for (String v : ingredients.get(i)) {
                        // 1. 只有第一次遇到键 v 才创建并写入 g，后续操作都复用同一份值。
                        g.computeIfAbsent(v, k -> new ArrayList<>()).add(recipes[i]);
                    }
                    indeg.put(recipes[i], ingredients.get(i).size());
                }
                Deque<String> q = new ArrayDeque<>();
                for (String s : supplies) {
                    // 2. 样例 1 中，观察本行执行后 q 的变化（节选）  ["yeast"] → ["yeast","flour"] → ["yeast","flour","corn"]。
                    q.offer(s);
                }
                List<String> ans = new ArrayList<>();
                while (!q.isEmpty()) {
                    for (int n = q.size(); n > 0; --n) {
                        String i = q.pollFirst();
                        for (String j : g.getOrDefault(i, Collections.emptyList())) {
                            indeg.put(j, indeg.get(j) - 1);
                            if (indeg.get(j) == 0) {
                                ans.add(j);
                                q.offer(j);
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · BFS、哈希计数、哈希集合
     * 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2115.%20Find%20All%20Possible%20Recipes%20from%20Given%20Supplies
     */
    public static class Method2 {
        public static class Solution {
          public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients,
                                             String[] supplies) {
            List<String> ans = new ArrayList<>();
            Set<String> suppliesSet = new HashSet<>();
            for (final String supply : supplies)
              suppliesSet.add(supply);
            Map<String, List<String>> graph = new HashMap<>();
            Map<String, Integer> inDegrees = new HashMap<>();

            // Build the graph.
            for (int i = 0; i < recipes.length; ++i)
              for (final String ingredient : ingredients.get(i))
                if (!suppliesSet.contains(ingredient)) {
                  graph.putIfAbsent(ingredient, new ArrayList<>());
                  graph.get(ingredient).add(recipes[i]);
                  // 1. inDegrees 用 recipes[i] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                  inDegrees.merge(recipes[i], 1, Integer::sum);
                }

            // Perform topological sorting.
            Queue<String> q = Arrays.stream(recipes)
                                  // 2. 查 inDegrees 时，键 recipe 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                                  .filter(recipe -> inDegrees.getOrDefault(recipe, 0) == 0)
                                  .collect(Collectors.toCollection(ArrayDeque::new));

            while (!q.isEmpty()) {
              final String u = q.poll();
              ans.add(u);
              if (!graph.containsKey(u))
                continue;
              for (final String v : graph.get(u)) {
                inDegrees.merge(v, -1, Integer::sum);
                if (inDegrees.get(v) == 0)
                  q.offer(v);
              }
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2115, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2115,\"name\":\"findAllRecipes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"bread\"],[[\"yeast\",\"flour\"]],[\"yeast\",\"flour\",\"corn\"]],\"expected\":[\"bread\"]},{\"inputs\":[[\"bread\",\"sandwich\"],[[\"yeast\",\"flour\"],[\"bread\",\"meat\"]],[\"yeast\",\"flour\",\"meat\"]],\"expected\":[\"bread\",\"sandwich\"]},{\"inputs\":[[\"bread\",\"sandwich\",\"burger\"],[[\"yeast\",\"flour\"],[\"bread\",\"meat\"],[\"sandwich\",\"meat\",\"bread\"]],[\"yeast\",\"flour\",\"meat\"]],\"expected\":[\"bread\",\"sandwich\",\"burger\"]}]}";
}
