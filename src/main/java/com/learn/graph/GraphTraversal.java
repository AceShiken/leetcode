package com.learn.graph;

import java.util.*;

public class GraphTraversal<T> {
    public List<T> dfs(GraphNode<T> graph, T root) {
        Set<T> visited = new HashSet<>();
        List<T> result = new ArrayList<>();

        Stack<T> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            T currNode = stack.pop();
            if(visited.contains(currNode)) {
                continue;
            }
            graph.adjacencyList.get(currNode).forEach(stack::push);
            result.add(currNode);
            visited.add(currNode);
        }
        return result;
    }

    public List<T> bfs(GraphNode<T> graph, T root) {
        Set<T> visited = new HashSet<>();
        List<T> result = new ArrayList<>();

        Queue<T> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            T currNode = queue.poll();
            if(visited.contains(currNode)) {
                continue;
            }
            queue.addAll(graph.adjacencyList.get(currNode));
            result.add(currNode);
            visited.add(currNode);
        }
        return result;
    }

    public boolean hasPathDfs(GraphNode<T> graph, T source, T destination, Set<T> visited) {
        if(visited.contains(source)) {
            return false;
        }
        if(source.equals(destination)) {
            return true;
        }
        visited.add(source);
        for(T t : graph.adjacencyList.get(source)) {
            if(hasPathDfs(graph, t, destination, visited)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasPathBfs(GraphNode<T> graph, T source, T destination) {
        Set<T> visited = new HashSet<>();
        Queue<T> queue = new LinkedList<>();
        queue.add(source);
        while (!queue.isEmpty()) {
            T currNode = queue.poll();
            if(visited.contains(currNode)) {
                continue;
            }
            if(currNode.equals(destination)) {
                return true;
            }
            queue.addAll(graph.adjacencyList.get(currNode));
            visited.add(currNode);
        }
        return false;
    }
}
