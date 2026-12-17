// LeetCode 1311 · 获取你好友已观看的视频 / Get Watched Videos by Your Friends · Medium
// 配套笔记  ../LT_1311_图与网格搜索_获取你好友已观看的视频.md
// 手算样例 1（参数列表 → 参考结果）  [[["A","B"],["C"],["B","C"],["D"]],[[1,2],[0,3],[0,3],[1,2]],0,1] → ["B","C"]
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #1492
// https://leetcode.cn/problems/get-watched-videos-by-your-friends/
// BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1311.Get%20Watched%20Videos%20by%20Your%20Friends/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 需要恰好 $level$ 跳的好友所看视频，并按出现次数、名称排序。沿好友关系盲目深搜难以卡在精确层数，也容易重复访问。从 $id$ 做 $level$ 轮广度优先，第 $level$ 轮结束时队列里恰为该层好友。 再用计数表统计这些人所看视频，按 $(cnt[v], v)$ 排序后输出名称。访问集合避免同一人进入多层。
// 时间复杂度 O(n + m + v log v)，空间复杂度 O(n + v)。其中 n 和 m 分别是数组 watchedVideos 和 friends 的长度，而 v 是所有好友观看的视频数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1311.Get%20Watched%20Videos%20by%20Your%20Friends/README.md
namespace method1 {
class Solution {
public:
    vector<string> watchedVideosByFriends(vector<vector<string>>& watchedVideos, vector<vector<int>>& friends, int id, int level) {
        queue<int> q{{id}};
        int n = friends.size();
        vector<bool> vis(n);
        // 1. 记录已访问的位置 id。若其他路径也能到达这里，需要判断标记的有效期。
        vis[id] = true;
        while (level--) {
            // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for (int k = q.size(); k; --k) {
                int i = q.front();
                q.pop();
                for (int j : friends[i]) {
                    if (!vis[j]) {
                        // 3. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[j] = true;
                        q.push(j);
                    }
                }
            }
        }
        unordered_map<string, int> cnt;
        while (!q.empty()) {
            int i = q.front();
            q.pop();
            for (const auto& v : watchedVideos[i]) {
                cnt[v]++;
            }
        }
        vector<string> ans;
        for (const auto& [key, _] : cnt) {
            ans.push_back(key);
        }
        sort(ans.begin(), ans.end(), [&cnt](const string& a, const string& b) {
            return cnt[a] == cnt[b] ? a < b : cnt[a] < cnt[b];
        });
        return ans;
    }
};
}

// 解法 2 · 排序、哈希计数、哈希集合
// 时间 O(n + vlogv), v is the number of the level videos，空间 O(w)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/get-watched-videos-by-your-friends.cpp
namespace method2 {
// Time:  O(n + vlogv), v is the number of the level videos
// Space: O(w)

class Solution {
public:
    vector<string> watchedVideosByFriends(vector<vector<string>>& watchedVideos, vector<vector<int>>& friends, int id, int level) {
        vector<int> curr_level = {id};
        unordered_set<int> lookup = {id};
        for (int i = 0; i < level; ++i) {
            vector<int> new_level;
            for (const auto& i : curr_level) {
                for (const auto& j : friends[i]) {
                    if (lookup.count(j)) {
                        continue;
                    }
                    lookup.emplace(j);
                    new_level.emplace_back(j);
                }
            }
            curr_level = move(new_level);
        }

        unordered_map<string, int> count;
        for (const auto& i : curr_level) {
            for (const auto& v : watchedVideos[i]) {
                ++count[v];
            }
        }
        vector<string> result;
        transform(count.cbegin(), count.cend(), back_inserter(result),
                  [](const auto& x) {
                      return x.first;
                  });
        sort(result.begin(), result.end(),
             [&count](const auto& a, const auto& b) {
                 return make_pair(count[a], a) < make_pair(count[b], b);
             });
        return result;
    }
};
}

// 解法 3 · 广度优先搜索、排序、哈希计数
// 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1311.%20Get%20Watched%20Videos%20by%20Your%20Friends
namespace method3 {
class Solution {
 public:
  vector<string> watchedVideosByFriends(vector<vector<string>>& watchedVideos,
                                        vector<vector<int>>& friends, int id,
                                        int level) {
    vector<string> ans;
    queue<int> q{{id}};
    vector<bool> seen(friends.size());
    // 1. 记录已访问的位置 id。若其他路径也能到达这里，需要判断标记的有效期。
    seen[id] = true;
    unordered_map<string, int> count;
    set<pair<int, string>> freqAndVideo;

    for (int i = 0; i < level; ++i)
      for (int sz = q.size(); sz > 0; --sz) {
        for (const int friend_ : friends[q.front()])
          if (!seen[friend_]) {
            // 2. 记录已访问的位置 friend_。若其他路径也能到达这里，需要判断标记的有效期。
            seen[friend_] = true;
            q.push(friend_);
          }
        q.pop();
      }

    for (int i = q.size(); i > 0; --i) {
      for (const string& video : watchedVideos[q.front()])
        ++count[video];
      q.pop();
    }

    for (const auto& [video, freq] : count)
      freqAndVideo.insert({freq, video});

    for (const auto& [_, video] : freqAndVideo)
      ans.push_back(video);

    return ans;
  }
};
}

using Solution = method1::Solution;
