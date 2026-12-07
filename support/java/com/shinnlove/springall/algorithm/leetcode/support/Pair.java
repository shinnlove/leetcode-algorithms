package com.shinnlove.springall.algorithm.leetcode.support;

import java.util.Objects;
public class Pair<K,V> {
    private final K key; private final V value;
    public Pair(K key,V value) { this.key=key;this.value=value; }
    public K getKey() { return key; }
    public V getValue() { return value; }
    public boolean equals(Object o) { if (!(o instanceof Pair)) return false; Pair<?,?> p=(Pair<?,?>)o; return Objects.equals(key,p.key)&&Objects.equals(value,p.value); }
    public int hashCode() { return Objects.hash(key,value); }
}
