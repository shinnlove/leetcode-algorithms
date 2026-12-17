package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 1236 · 网络爬虫 / Web Crawler · Medium
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1135
 * https://leetcode.cn/problems/web-crawler/
 * 题解实现、BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1236.Web%20Crawler/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1236.%20Web%20Crawler
 */
public class LT1236WebCrawler {
    public List<String> crawl(String startUrl, HtmlParser htmlParser) {
        return new Method1.Solution().crawl(startUrl, htmlParser);
    }

    public List<String> crawlV2(String startUrl, HtmlParser htmlParser) {
        return new Method2.Solution().crawl(startUrl, htmlParser);
    }

    /**
     * 解法 1 · DFS与哈希集合
     * 只能访问与起点同主机的 URL，页面数不超过 $1000$。从起点沿 $getUrls$ 展开是图遍历，同一 URL 不应重复抓取。 用集合记录已访问；DFS 进入未见过的地址后，只对主机名相同的出边继续。主机名取自 $http://$ 之后到下一斜杠的一段。集合去重，主机判断限制搜索范围。
     * 可达页面数 V，链接 E。爬取接口 V 次，哈希维护已访问集合，期望 O(V+E) 次页面或边访问，空间 O(V+E)，URL 字符处理另计。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1236.Web%20Crawler/README.md
     */
    public static class Method1 {
        /**
         * // This is the HtmlParser's API interface.
         * // You should not implement it, or speculate about its implementation
         * interface HtmlParser {
         *     public List<String> getUrls(String url) {}
         * }
         */

        public static class Solution {
            private Set<String> ans;

            public List<String> crawl(String startUrl, HtmlParser htmlParser) {
                ans = new HashSet<>();
                dfs(startUrl, htmlParser);
                return new ArrayList<>(ans);
            }

            private void dfs(String url, HtmlParser htmlParser) {
                if (ans.contains(url)) {
                    return;
                }
                ans.add(url);
                for (String next : htmlParser.getUrls(url)) {
                    if (host(next).equals(host(url))) {
                        dfs(next, htmlParser);
                    }
                }
            }

            private String host(String url) {
                url = url.substring(7);
                return url.split("/")[0];
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 用队列保存当前待处理的节点或状态，出队后再扩展下一批。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1236.%20Web%20Crawler
     */
    public static class Method2 {
        /**
         * // This is the HtmlParser's API interface.
         * // You should not implement it, or speculate about its implementation
         * interface HtmlParser {
         *   public List<String> getUrls(String url) {}
         * }
         */

        public static class Solution {
          public List<String> crawl(String startUrl, HtmlParser htmlParser) {
            Queue<String> q = new ArrayDeque<>(List.of(startUrl));
            Set<String> seen = new HashSet<>(Arrays.asList(startUrl));
            final String hostname = startUrl.split("/")[2];

            while (!q.isEmpty()) {
              // 从队首取出待扩展状态；新发现的状态从队尾加入。
              final String currUrl = q.poll();
              for (final String url : htmlParser.getUrls(currUrl)) {
                if (seen.contains(url))
                  continue;
                if (url.contains(hostname)) {
                  q.offer(url);
                  seen.add(url);
                }
              }
            }

            return new ArrayList<>(seen);
          }
        }
    }


    /**
     * 解法 3 · 哈希集合、排序、递归
     * 代码使用排序。 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1236.java
     */
    public static class Method3 {
        public static class Solution {
        /**
         * My original solution, a simple and elegant DFS!
         */
        public List<String> crawl(String startUrl, HtmlParser htmlParser) {
            String validHostname = getHostname(startUrl);
            List<String> ans = new ArrayList<>();
            Set<String> visited = new HashSet<>();
            dfs(validHostname, startUrl, htmlParser, visited, ans);
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Collections.sort(ans);
            return ans;
        }

        private String getHostname(String startUrl) {
            StringBuilder sb = new StringBuilder(startUrl.substring(0, 7));
            for (int i = 7; i < startUrl.length(); i++) {
                if (startUrl.charAt(i) != '/') {
                    sb.append(startUrl.charAt(i));
                } else {
                    return sb.toString();
                }
            }
            return sb.toString();
        }

        private void dfs(String validHostname, String startUrl, HtmlParser htmlParser, Set<String> visited, List<String> ans) {
            //base case
            if (visited.contains(startUrl)) {
                return;
            }
            visited.add(startUrl);
            if (startUrl.startsWith(validHostname)) {
                ans.add(startUrl);
            }
            List<String> urls = htmlParser.getUrls(startUrl);
            for (String url : urls) {
                if (url.startsWith(validHostname)) {
                    dfs(validHostname, url, htmlParser, visited, ans);
                }
            }
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1236, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1236,\"name\":\"crawl\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"http://news.yahoo.com\",\"http://news.yahoo.com/news\",\"http://news.yahoo.com/news/topics/\",\"http://news.google.com\",\"http://news.yahoo.com/us\"],[[2,0],[2,1],[3,2],[3,1],[0,4]],\"http://news.yahoo.com/news/topics/\"],\"expected\":[\"http://news.yahoo.com\",\"http://news.yahoo.com/news\",\"http://news.yahoo.com/news/topics/\",\"http://news.yahoo.com/us\"]},{\"inputs\":[[\"http://news.yahoo.com\",\"http://news.yahoo.com/news\",\"http://news.yahoo.com/news/topics/\",\"http://news.google.com\"],[[0,2],[2,1],[3,2],[3,1],[3,0]],\"http://news.google.com\"],\"expected\":[\"http://news.google.com\"]}]}";
}
