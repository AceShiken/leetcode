package com.learn.graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WeightedNode implements Comparable<WeightedNode>{
    private String name;
    private Integer distance = Integer.MAX_VALUE;
    private Map<WeightedNode, Integer> adjacentNodes = new HashMap<>();
    private List<WeightedNode> shortestPath = new ArrayList<>();

    public WeightedNode(String name) {
        this.name = name;
    }

    public void addNode(WeightedNode node, int weight) {
        adjacentNodes.put(node, weight);
    }

    @Override
    public int compareTo(WeightedNode node) {
        return Integer.compare(this.distance, node.getDistance());
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getDistance() {
        return distance;
    }

    public void setDistance(Integer distance) {
        this.distance = distance;
    }

    public Map<WeightedNode, Integer> getAdjacentNodes() {
        return adjacentNodes;
    }

    public void setAdjacentNodes(Map<WeightedNode, Integer> adjacentNodes) {
        this.adjacentNodes = adjacentNodes;
    }

    public List<WeightedNode> getShortestPath() {
        return shortestPath;
    }

    public void setShortestPath(List<WeightedNode> shortestPath) {
        this.shortestPath = shortestPath;
    }
}
