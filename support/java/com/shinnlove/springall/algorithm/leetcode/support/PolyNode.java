package com.shinnlove.springall.algorithm.leetcode.support;
public class PolyNode {public int coefficient,power;public PolyNode next;public PolyNode(){}public PolyNode(int c,int p){coefficient=c;power=p;}public PolyNode(int c,int p,PolyNode n){this(c,p);next=n;}}
