package com.learn.graph.questions;



import com.learn.graph.WeightedNode;

import java.util.*;
import java.util.stream.Stream;

public class Djikstra {
    /*
    relaxing a node n = if(distance(n) > distance(prevN) + cost(prevN,n)) distance(n) = distance(prevN) + cost(prevN,n)
     */
    public static void main(String[] args) {
        WeightedNode nodeA = new WeightedNode("A");
        WeightedNode nodeB = new WeightedNode("B");
        WeightedNode nodeC = new WeightedNode("C");
        WeightedNode nodeD = new WeightedNode("D");
        WeightedNode nodeE = new WeightedNode("E");
        WeightedNode nodeF = new WeightedNode("F");

        nodeA.addNode(nodeB, 2);
        nodeA.addNode(nodeC, 4);

        nodeB.addNode(nodeC, 3);
        nodeB.addNode(nodeD, 1);
        nodeC.addNode(nodeE, 5);

        nodeC.addNode(nodeD,2);

        nodeD.addNode(nodeE, 1);
        nodeD.addNode(nodeF, 4);

        nodeE.addNode(nodeF, 2);

        calculateMinimumPath(nodeA);

        System.out.println(nodeF.getDistance());
    }

    private static void calculateMinimumPath(WeightedNode source) {
        source.setDistance(0);
        Set<WeightedNode> settledNodes = new HashSet<>();
        Queue<WeightedNode> unsettledNodes = new PriorityQueue<>(Collections.singleton(source));
        while (!unsettledNodes.isEmpty()) {
            WeightedNode curr = unsettledNodes.poll();
            for(WeightedNode node : curr.getAdjacentNodes().keySet()) {
                if(!settledNodes.contains(node)) {
                    evaluateDistanceAndPath(node, curr.getAdjacentNodes().get(node), curr);
                    unsettledNodes.add(node);
                }
            }
            settledNodes.add(curr);
        }

    }

    private static void evaluateDistanceAndPath(WeightedNode adjNode, Integer weight, WeightedNode curr) {
        Integer distance = curr.getDistance() + weight;
        if(distance < adjNode.getDistance()) {
            adjNode.setDistance(distance);
            adjNode.setShortestPath(Stream.concat(curr.getShortestPath().stream(), Stream.of(curr)).toList());
        }
    }
}
