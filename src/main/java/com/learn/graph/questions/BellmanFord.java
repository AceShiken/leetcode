package com.learn.graph.questions;

import com.learn.graph.WeightedNode;

import java.util.stream.Stream;

public class BellmanFord {
    /*
    Use for graph with negative weights

    here all edges are relaxed n-1 times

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

    private static void calculateMinimumPath(WeightedNode node) {
        for (int i = 0; i < 6; i++) {
            WeightedNode curr = node;
            for (WeightedNode adjNode : curr.getAdjacentNodes().keySet()) {
                evaluateDistanceAndPath(adjNode, curr.getAdjacentNodes().get(node), curr);
            }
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
