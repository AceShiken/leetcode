package com.learn.graph.questions;

import com.learn.graph.GraphNode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ShortestPath {

    private static class NodeAndDistance {
        Character c;
        Integer distance;

        public NodeAndDistance(Character c, Integer distance) {
            this.c = c;
            this.distance = distance;
        }
    }

    public static int findShortestPath(List<List<Character>> edges, Character source, Character destination) {
        GraphNode<Character> graph = new GraphNode<Character>().initialiseDirectedGraph(edges);
        Queue<NodeAndDistance> queue = new LinkedList<>();
        queue.add(new NodeAndDistance(source, 0));
        while (!queue.isEmpty()) {
            NodeAndDistance curr = queue.poll();
            if(curr.c.equals(destination)) {
                return curr.distance;
            }
            for(Character neighbour : graph.adjacencyList.get(curr.c)) {
                queue.add(new NodeAndDistance(neighbour, curr.distance+1));
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        List<List<Character>> edges = new ArrayList<>();
        edges.add(List.of('a', 'b'));
        edges.add(List.of('b', 'c'));
        edges.add(List.of('c', 'd'));
        edges.add(List.of('a', 'z'));
        edges.add(List.of('z', 'd'));

        System.out.println(findShortestPath(edges, 'a', 'd'));
    }
}
