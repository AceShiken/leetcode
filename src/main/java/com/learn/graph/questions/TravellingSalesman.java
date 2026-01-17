package com.learn.graph.questions;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class TravellingSalesman {

    /*
    A   B
    C   D

            A   B   C   D

     A   [[ 0, 16, 11,  6],
     B    [ 8,  0, 13, 16],
     C    [ 4,  7,  0,  9],
     D    [ 5, 12,  2,  0]]

     fn(source, set to travel) = min(weight(source, destination), fn(destination, set to travel - source))

     when set to travel is empty return weight from end destination to source

     f(A, {B, C, D}) = min(w(A,B)+ f(B, {C,D}),
                          (w(A,C)+ f(C, {B,D}),
                          (w(A,D)+ f(D, {B,C}))

     f(B, {C,D}) = min(w(B,C)+ f(C, {D}),
                       w(B,D)+ f(D, {C}))

     f(C, {D}) = w(C,D)+ f(D, null) = w(C,D) + w(D,A);
     */

    public static void main(String[] args) {
        int[][] grid = {{0,16,11,6},{8,0,13,16},{4,7,0,9},{5,12,2,0}};
        Set<Integer> nodesToVisit = new HashSet<>();
        nodesToVisit.add(1);
        nodesToVisit.add(2);
        nodesToVisit.add(3);
        System.out.println(minPathSum(grid, nodesToVisit, 0));
    }

    public static int minPathSum(int[][] grid, Set<Integer> nodesToVisit, int source) {
        int min = Integer.MAX_VALUE;
        if(nodesToVisit==null || nodesToVisit.isEmpty()) {
            return grid[source][0];
        }
        for(int nodeToVisit : nodesToVisit) {
            int weight = grid[source][nodeToVisit];
            min = Math.min(min, weight+minPathSum(grid,
                    nodesToVisit.stream().filter(x -> x != nodeToVisit).collect(Collectors.toSet()),
                    nodeToVisit));
        }
        return min;
    }
}
