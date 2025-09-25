package com.learn.graph.questions;

import java.util.*;

public class TopologicalSorting {
    /*
    4
    [[1,0],[2,0],[3,1],[3,2]]
    ai depends upon bi to complete

    output order to complete task
    0, 1, 2, 3 is valid output
     */

    public static void main(String[] args) {
        int[][] prerequisites = {{1,0},{2,0},{3,1},{3,2}};
        Arrays.stream(new TopologicalSorting().findOrder(4, prerequisites)).forEach(x -> System.out.println("Result : "+x));
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
//        int n = prerequisites.length;
//        int[] topoOrder = new int[numCourses];
//        if(n==0) {
//            for(int i=0; i<numCourses; i++) {
//                topoOrder[i] = i;
//            }
//            return topoOrder;
//        }
//
//        GraphNode graph = new GraphNode(prerequisites);
//        Set<Integer> visited = new HashSet<>();
//        if(!hasPathDfs(graph, 0, numCourses-1, visited)) {
//            return new int[1];
//        }
//        int i=0;
//        while(!graph.inDegree.isEmpty()) {
//            List<Integer> zeroInDegreeVertices = new ArrayList<>();
//            for(int vertice :graph.inDegree.keySet()) {
//                if(graph.inDegree.get(vertice) == 0)
//                    zeroInDegreeVertices.add(vertice);
//            }
//
//            for(int vertice : zeroInDegreeVertices) {
//                topoOrder[i] = vertice;
//                i++;
//                graph.deleteNode(vertice);
//            }
//        }
//        return topoOrder;
        return null;

    }

    public boolean hasPathDfs(GraphNode graph, int source, Set<Integer> visited) {
        if(visited.contains(source)) {
            return false;
        }
        visited.add(source);
        for(int t : graph.adjacencyList.get(source)) {
            if(hasPathDfs(graph, t, visited)) {
                return true;
            }
        }
        return false;
    }

    public class GraphNode {
        public Map<Integer, List<Integer>> adjacencyList = new HashMap<>();
        public Map<Integer, Integer> inDegree = new HashMap<>();
        public GraphNode(int[][] edges) {
            for(int[] edge : edges) {
                int inDegreeForEdge = this.inDegree.getOrDefault(edge[0], 0);
                this.inDegree.put(edge[0], inDegreeForEdge+1);
                this.inDegree.putIfAbsent(edge[1], 0);
                List<Integer> children = this.adjacencyList.getOrDefault(edge[1], new ArrayList<>());
                children.add(edge[0]);
                this.adjacencyList.put(edge[1], children);
            }
        }

        public void deleteNode(int vertice) {
            List<Integer> children = this.adjacencyList.get(vertice);
            if(children !=null) {
                for (int child : children) {
                    this.inDegree.put(child, this.inDegree.get(child) - 1);
                }
            }
            this.adjacencyList.remove(vertice);
            this.inDegree.remove(vertice);
        }
    }

}
