// LeetCode 1087 · 花括号展开 / Brace Expansion · Medium
// 配套笔记  ../LT_1087_回溯_花括号展开.md
// 手算样例 1（参数列表 → 参考结果）  ["{a,b}c{d,e}f"] → ["acdf","acef","bcdf","bcef"]
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1786
// https://leetcode.cn/problems/brace-expansion/
// 递归、Iteration、回溯
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/brace-expansion.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// The string consists of segments that are either single characters or groups of options inside braces. We process the string from left to right, extracting the options for each position. For the first position, we get all possible characters (sorted if from braces), then recursively generate all words from the remaining string. Each option at the current position is combined with each word from the recursive result.
// 时间: O(N · 3^{N/7}) 空间: O(N · 3^{N/7})
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/brace-expansion.md
namespace method1 {
class Solution {
public:
    int storeFirstOptions(string& s, int startPos, vector<char>& firstOptions) {
        // If the first character is not '{', it means a single character
        if (s[startPos] != '{') {
            firstOptions.push_back(s[startPos]);
        } else {
            // Store all the characters between '{' and '}'
            while (s[startPos] != '}') {
                 if (s[startPos] >= 'a' && s[startPos] <= 'z') {
                     firstOptions.push_back(s[startPos]);
                 }
                startPos++;
            }

            // Sort the list
            // 直接重排 firstOptions 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            sort(firstOptions.begin(), firstOptions.end());
        }

        // Increment it to point to the next character to be considered
        return startPos + 1;
    }

    vector<string> findAllWords(string& s, int startPos) {
        // Return empty string list if the string is empty
        if (startPos == s.size()) {
            return {""};
        }

        vector<char> firstOptions;

        // Store the characters for the first index as string in firstOptions
        int remStringStartPos = storeFirstOptions(s, startPos, firstOptions);
        vector<string> wordsWithRemString = findAllWords(s, remStringStartPos);

        vector<string> expandedWords;

        // Create new words by adding the character at the beginning
        for (char c : firstOptions) {
            for (string word : wordsWithRemString) {
                expandedWords.push_back(c + word);
            }
        }

        return expandedWords;
    }

    vector<string> expand(string s) {
        return findAllWords(s, 0);
    }
};
}

// 解法 2 · 排序
// Instead of using recursion, we can build the words iteratively. Starting with an empty string, we process each segment of the input. For each segment, we take all current words and extend each one with every option from that segment. This is similar to a Cartesian product, building up the result position by position.
// 时间: O(N · 3^{N/7}) 空间: O(N · 3^{N/7})
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/brace-expansion.md
namespace method2 {
class Solution {
public:
    int storeFirstOptions(string& s, int startPos, vector<string>& firstOptions) {
        // If the first character is not '{', it means a single character
        if (s[startPos] != '{') {
            firstOptions.push_back(string(1, s[startPos]));
        } else {
            // Store all the characters between '{' and '}'
            while (s[startPos] != '}') {
                 if (s[startPos] >= 'a' && s[startPos] <= 'z') {
                     firstOptions.push_back(string(1, s[startPos]));
                 }
                startPos++;
            }

            // Sort the list
            // 直接重排 firstOptions 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            sort(firstOptions.begin(), firstOptions.end());
        }

        // Increment it to point to the next character to be considered
        return startPos + 1;
    }

    vector<string> expand(string s) {
        vector<string> expandedWords = {""};

        int startPos = 0;
        while (startPos < s.size()) {
            vector<string> firstOptions;
            // Store the characters for the first index as string in firstOptions
            int remStringStartPos = storeFirstOptions(s, startPos, firstOptions);

            vector<string> currWords;
            // Append the string in the list firstOptions to string in expandedWords
            for (string word : expandedWords) {
                for (string c : firstOptions) {
                    currWords.push_back(word + c);
                }
            }

            // Update the list expandedWords to have all the words
            expandedWords = currWords;
            // Pointing to the next character to be considered
            startPos = remStringStartPos;
        }
        return expandedWords;
    }
};
}

// 解法 3 · 回溯
// Backtracking is a natural fit for generating all combinations. First, we parse the input string to extract all options for each position. Then we build words character by character: at each position, we try each available option, add it to the current word, recurse to the next position, and then remove it (backtrack) to try the next option.
// 时间: O(N · 3^{N/7}) 空间: O(N)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/brace-expansion.md
namespace method3 {
class Solution {
public:
    vector<vector<char>> allOptions;

    void storeAllOptions(string& s) {
        for (int pos = 0; pos < s.size(); pos++) {
            vector<char> currOptions;

            // If the first character is not '{', it means a single character
            if (s[pos] != '{') {
                currOptions.push_back(s[pos]);
            } else {
                // Store all the characters between '{' and '}'
                while (s[pos] != '}') {
                    if (s[pos] >= 'a' && s[pos] <= 'z') {
                        currOptions.push_back(s[pos]);
                    }
                    pos++;
                }
                // Sort the list
                // 直接重排 currOptions 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                sort(currOptions.begin(), currOptions.end());
            }
            allOptions.push_back(currOptions);
        }
    }

    void generateWords(string currString, vector<string>& expandedWords) {
        // If the currString is complete, we can store and return
        if (currString.size() == allOptions.size()) {
            expandedWords.push_back(currString);
            return;
        }

        // Fetch the options for the current index
        vector<char> currOptions = allOptions[currString.size()];

        // Add the character and go into recursion
        for (char c : currOptions) {
            currString += c;
            generateWords(currString, expandedWords);
            // Backtrack to previous state
            currString.pop_back();
        }
    }

    vector<string> expand(string s) {
        // Store the character options for different indices
        storeAllOptions(s);

        vector<string> expandedWords;
        generateWords("", expandedWords);
        return expandedWords;
    }
};
}

using Solution = method1::Solution;
