package com.learn.graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GraphNode<T> {
    public Map<T, List<T>> adjacencyList = new HashMap<>();

    public GraphNode<T> initialiseUndirectedGraph(List<List<T>> edges) {
        for (List<T> edge : edges) {
            List<T> neighbours0 = this.adjacencyList.getOrDefault(edge.get(0), new ArrayList<>());
            neighbours0.add(edge.get(1));
            this.adjacencyList.put(edge.get(0), neighbours0);
            List<T> neighbours1 = this.adjacencyList.getOrDefault(edge.get(1), new ArrayList<>());
            neighbours1.add(edge.get(0));
            this.adjacencyList.put(edge.get(1), neighbours1);
        }
        return this;
    }

    public GraphNode<T> initialiseDirectedGraph(List<List<T>> edges) {
        for (List<T> edge : edges) {
            List<T> neighbours0 = this.adjacencyList.getOrDefault(edge.get(0), new ArrayList<>());
            neighbours0.add(edge.get(1));
            this.adjacencyList.put(edge.get(0), neighbours0);
        }
        return this;
    }
}
