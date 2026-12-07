package com.shinnlove.springall.algorithm.leetcode.support;

public class QuadNode {
    public boolean val, isLeaf;
    public QuadNode topLeft, topRight, bottomLeft, bottomRight;
    public QuadNode() {}
    public QuadNode(boolean val, boolean isLeaf) { this.val=val; this.isLeaf=isLeaf; }
    public QuadNode(boolean val, boolean isLeaf, QuadNode tl, QuadNode tr, QuadNode bl, QuadNode br) {
        this.val=val; this.isLeaf=isLeaf; topLeft=tl; topRight=tr; bottomLeft=bl; bottomRight=br;
    }
}
