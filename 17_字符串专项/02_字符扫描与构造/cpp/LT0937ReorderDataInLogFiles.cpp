// LeetCode 937 · 重新排列日志文件 / Reorder Data in Log Files · Medium
// 配套笔记  ../LT_0937_字符串专项_重新排列日志文件.md
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1364
// https://leetcode.cn/problems/reorder-data-in-log-files/
// 自定义排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0937.Reorder%20Data%20in%20Log%20Files/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 自定义排序
// 字母日志按内容再按标识符排序，数字日志保持原相对顺序且整体在后。用稳定的自定义键：字母日志键为 $(0,content,id)$，数字日志键为 $(1,)$，一次排序即可。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是日志的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0937.Reorder%20Data%20in%20Log%20Files/README.md
namespace method1 {
class Solution {
public:
    vector<string> reorderLogFiles(vector<string>& logs) {
        stable_sort(logs.begin(), logs.end(), [](const string& log1, const string& log2) {
            int idx1 = log1.find(' ');
            int idx2 = log2.find(' ');
            string id1 = log1.substr(0, idx1);
            string id2 = log2.substr(0, idx2);
            string content1 = log1.substr(idx1 + 1);
            string content2 = log2.substr(idx2 + 1);

            bool isLetter1 = isalpha(content1[0]);
            bool isLetter2 = isalpha(content2[0]);

            if (isLetter1 && isLetter2) {
                if (content1 != content2) {
                    return content1 < content2;
                }
                return id1 < id2;
            }

            return isLetter1 > isLetter2;
        });

        return logs;
    }
};
}

// 解法 2 · 排序
// 时间 O(\Sigma ／digitLogs[i]／ + \Sigma ／letterLogs[i] ／log \Sigma ／letterLogs[i]／)，空间 O(\Sigma ／logs[i]／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/937.%20Reorder%20Data%20in%20Log%20Files
namespace method2 {
class Solution {
 public:
  vector<string> reorderLogFiles(vector<string>& logs) {
    vector<string> ans;
    vector<string> digitLogs;
    vector<pair<string, string>> letterLogs;

    for (const string& log : logs) {
      const int i = log.find_first_of(' ');
      if (isdigit(log[i + 1]))
        digitLogs.push_back(log);
      else
        letterLogs.emplace_back(log.substr(0, i), log.substr(i + 1));
    }

    ranges::sort(letterLogs, ranges::less{},
                 [](const pair<string, string>& letterLog) {
      const auto& [identifier, letters] = letterLog;
      return pair<string, string>{letters, identifier};
    });

    for (const auto& [identifier, letters] : letterLogs)
      ans.push_back(identifier + ' ' + letters);

    for (const string& digitLog : digitLogs)
      ans.push_back(digitLog);

    return ans;
  }
};
}

using Solution = method1::Solution;
