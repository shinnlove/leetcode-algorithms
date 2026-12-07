package com.shinnlove.springall.algorithm.leetcode.support;
public class GridMaster {
 private final int[][] grid;private int r,c,tr=-1,tc=-1; public GridMaster(int[][] g,int r,int c,int tr,int tc){grid=g;this.r=r;this.c=c;this.tr=tr;this.tc=tc;}private static final String DIR="URDL";private static final int[] DR={-1,0,1,0},DC={0,1,0,-1};
 public GridMaster(int[][] g){grid=g;for(int i=0;i<g.length;i++)for(int j=0;j<g[0].length;j++)if(g[i][j]==-1){r=i;c=j;}}
 public boolean canMove(char direction){int d=DIR.indexOf(direction);int nr=r+DR[d],nc=c+DC[d];return nr>=0&&nr<grid.length&&nc>=0&&nc<grid[0].length&&grid[nr][nc]!=0;}
 public int move(char direction){if(!canMove(direction))throw new AssertionError("Illegal GridMaster move");int d=DIR.indexOf(direction);r+=DR[d];c+=DC[d];return grid[r][c];}
 public boolean isTarget(){return tr<0?grid[r][c]==2:r==tr&&c==tc;}
}
