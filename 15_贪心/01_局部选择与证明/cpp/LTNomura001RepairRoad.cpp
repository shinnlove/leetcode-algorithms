// Nomura001 · 修补道路的最少次数 · Nomura 笔试复盘
// 配套笔记  ../LT_Nomura001_贪心_修补道路的最少次数.md
#include <algorithm>
#include <iostream>
#include <stdexcept>
#include <string>

using std::string;

// 方案一，只复制一次字符串，在副本上实际修路。时间 O(n)，额外空间 O(n)。
int solutionByPainting(const string& s) {
    string road = s;
    const int n = static_cast<int>(road.size());
    int patches = 0;
    for (int i = 0; i < n; ++i) {
        if (road[i] != 'X') {
            continue;
        }

        // 靠近路尾时把补丁左移，保证每次都覆盖路面内的三格。
        int start = std::min(i, n - 3);
        for (int j = start; j < start + 3; ++j) {
            road[j] = '.';
        }
        ++patches;
    }
    return patches;
}

// 方案二，直接跳过修好的路段。时间 O(n)，额外空间 O(1)。
int solution(const string& s) {
    const int n = static_cast<int>(s.size());
    int patches = 0;
    int i = 0;

    // 每轮开始时，i 左边没有未修的坑。
    while (i < n) {
        if (s[i] == '.') {
            // 好路向前走一格。
            ++i;
        } else {
            // 遇到坑就铺一块，尽可能向右多覆盖两格。
            ++patches;
            // 右边不足三格时实际补丁贴着路尾，跳过末尾即可退出。
            i += 3;
        }
    }
    return patches;
}

#ifndef TR_NO_MAIN
static void check(const string& road, int expected) {
    int painted = solutionByPainting(road);
    int actual = solution(road);
    if (painted != expected || actual != expected) {
        throw std::runtime_error("length " + std::to_string(road.size())
                + ", expected " + std::to_string(expected)
                + ", painting " + std::to_string(painted)
                + ", jump " + std::to_string(actual));
    }
}

int main() {
    check(".X..X", 2);
    check("X.XXXXX.X.", 3);
    check("XX.XXX..", 2);
    check("XXXX", 2);
    check("...", 0);
    check("..X", 1);
    check("X.X", 1);
    check("...XX", 1);
    check("XXX", 1);
    // 十万格全是坑，最后一块需要与前一块重叠。
    check(string(100000, 'X'), 33334);
    std::cout << "Nomura001 OK | .X..X -> painting " << solutionByPainting(".X..X")
              << ", jump " << solution(".X..X") << '\n';
    return 0;
}
#endif
