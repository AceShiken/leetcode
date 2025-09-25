package com.learn.graph.questions;

import com.learn.graph.GraphNode;

import java.util.*;

public class CountConnectedComponents {
    public static int countConnectedComponents(List<List<Character>> edges) {
        GraphNode<Character> graphNode = new GraphNode<Character>().initialiseDirectedGraph(edges);
        int count = 0;
        Set<Character> visitedVertices = new HashSet<>();
        for(List<Character> edge : edges) {
            if(edge.get(0)!=null) visitedVertices.add(edge.get(0));
            if(edge.get(1)!=null) visitedVertices.add(edge.get(1));
        }

        Set<Character> visitedVerticesCpy = new HashSet<>(visitedVertices);

        for(Character vertex: visitedVerticesCpy) {
            if(visitedVertices.contains(vertex)) {
                count++;
                Stack<Character> stack = new Stack<>();
                stack.push(vertex);
                while (!stack.isEmpty()) {
                    Character curr = stack.pop();
                    visitedVertices.remove(curr);
                    if(graphNode.adjacencyList.get(curr)!=null) graphNode.adjacencyList.get(curr).forEach(stack::push);
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        List<List<Character>> edges = new ArrayList<>();
        edges.add(new ArrayList<>(Arrays.asList('a', 'b')));
        edges.add(new ArrayList<>(Arrays.asList('b', 'c')));
        edges.add(new ArrayList<>(Arrays.asList('d', 'e')));
        edges.add(new ArrayList<>(Arrays.asList('f', null)));
        System.out.println(countConnectedComponents(edges));
    }
}
