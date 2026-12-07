package com.shinnlove.springall.algorithm.leetcode.support;

import java.util.*;
public class Node {
    public int val;
    public Node next, random, left, right, parent, child, prev;
    public List<Node> neighbors = new ArrayList<>();
    public List<Node> children = new ArrayList<>();
    public Node() {}
    public Node(int val) { this.val = val; }
    public Node(int val, List<Node> links) { this.val=val; this.neighbors=links; this.children=links; }
    public Node(int val, Node left, Node right) { this.val=val; this.left=left; this.right=right; }
    public Node(int val, Node left, Node right, Node next) { this.val=val; this.left=left; this.right=right; this.next=next; }
}
