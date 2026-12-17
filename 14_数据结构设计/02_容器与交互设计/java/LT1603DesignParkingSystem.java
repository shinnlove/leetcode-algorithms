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
 * LeetCode 1603 · 设计停车系统 / Design Parking System · Easy
 * 配套笔记  ../LT_1603_数据结构设计_设计停车系统.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #666
 * https://leetcode.cn/problems/design-parking-system/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1603.Design%20Parking%20System/README.md
 */
public class LT1603DesignParkingSystem {
    /**
     * 解法 1 · 模拟
     * 车型只有大、中、小三类，且 $addCar$ 至多调用 $1000$ 次，用三个计数器记录剩余车位即可在常数时间内判定。 每次到来一辆车，只需查看对应车型是否还有空位：若无则拒绝，否则减一并接受。 用长度为 $4$ 的数组 $cnt$ 按下标 $1,2,3$ 存放三类余量，避免分支上的重复逻辑。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1603.Design%20Parking%20System/README.md
     */
    public static class Method1 {
        public static class ParkingSystem {
            private int[] cnt;

            public ParkingSystem(int big, int medium, int small) {
                cnt = new int[] {0, big, medium, small};
            }

            public boolean addCar(int carType) {
                if (cnt[carType] == 0) {
                    return false;
                }
                --cnt[carType];
                return true;
            }
        }

        /**
         * Your ParkingSystem object will be instantiated and called as such:
         * ParkingSystem obj = new ParkingSystem(big, medium, small);
         * boolean param_1 = obj.addCar(carType);
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(1603, new Class<?>[]{Method1.ParkingSystem.class}, CASES);
    }

    private static final String CASES = "{\"id\":1603,\"name\":\"ParkingSystem\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"ParkingSystem\",\"addCar\",\"addCar\",\"addCar\",\"addCar\"],[[1,1,0],[1],[2],[3],[1]]],\"expected\":[null,true,true,false,false]}]}";
}
