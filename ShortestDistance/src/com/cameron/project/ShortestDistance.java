//package com.cameron.project;

import java.util.*;
/*
 	*A class representing an undirected graph.
*/
class UndirectedGraph<T> {
	private Map<T, List<T>> adjacencyList;
	public UndirectedGraph() {
		adjacencyList = new HashMap<>();
	}
	public void addVertex(T vertex) {
		adjacencyList.putIfAbsent(vertex, new ArrayList<>());
	}
	public void addEdge(T vertex1, T vertex2) {
		adjacencyList.get(vertex1).add(vertex2);
		adjacencyList.get(vertex2).add(vertex1);
	}
	public boolean getShortestPath(T start, T end, StackInterface<T> path){
		Map<T, T> predecessors = new HashMap<>();
		if (!bfs(start, end, predecessors)) {
			return false; // No path exists
		}
		// Trace path from end to start
		T current = end;
		while (current != null) {
			path.push(current);
			current = predecessors.get(current);
		}
		return true;
	}
	private boolean bfs(T start, T end, Map<T, T> predecessors) {
		Set<T> visited = new HashSet<>();
		Queue<T> queue = new LinkedList<>();
		queue.add(start);
		visited.add(start);
		while (!queue.isEmpty()) {
			T current = queue.poll();
			for (T neighbor : adjacencyList.getOrDefault(current, new ArrayList<>())) {
				if (!visited.contains(neighbor)) {
					visited.add(neighbor);
					queue.add(neighbor);
					predecessors.put(neighbor, current);
					if (neighbor.equals(end)) {
						return true;
					}
				}
			}
		}
		return false;
	}
}

/**
 	* A simple stack interface.
*/
interface StackInterface<T> {
	void push(T element);
	T pop();
	boolean isEmpty();
}
/**
* A linked stack implementation.
*/
class LinkedStack<T> implements StackInterface<T> {
	private Node<T> topNode;
	public LinkedStack() {
		topNode = null;
	}
	@Override
	public void push(T element) {
		topNode = new Node<>(element, topNode);
	}
	@Override
	public T pop() {
		if (isEmpty()) {
			throw new EmptyStackException();
		}
		T data = topNode.data;
		topNode = topNode.next;
		return data;
	}
	@Override
	public boolean isEmpty() {
		return topNode == null;
	}
	private static class Node<T> {
		private T data;
		private Node<T> next;
		public Node(T data, Node<T> next) {
			this.data = data;
			this.next = next;
		}
	}
}

/**
A driver that finds the shortest path between two points in both
graphs.
*/
public class ShortestDistance {
	private static UndirectedGraph<String> UDGraph;
	private static StackInterface<String> path;
	public static void main(String[] args) {
		// TODO: declare String variables for each city on the map
		String provincetown = "Provincetown";
	    String truro        = "Truro";
	    String orleans      = "Orleans";
	    String chatham      = "Chatham";
	    String barnstable   = "Barnstable";
	    String sandwich     = "Sandwich";
	    String hyannis      = "Hyannis";
	    String falmouth     = "Falmouth";
		UDGraph = new UndirectedGraph<String>();
		path = new LinkedStack<String>();
		// TODO: Create the graph in Figure
		// TODO: add each vertex to UDGraph (UDGraph.addVertex)
		UDGraph.addVertex(provincetown);
        UDGraph.addVertex(truro);
        UDGraph.addVertex(orleans);
        UDGraph.addVertex(chatham);
        UDGraph.addVertex(barnstable);
        UDGraph.addVertex(sandwich);
        UDGraph.addVertex(hyannis);
        UDGraph.addVertex(falmouth);
		// TODO: add each edge to UDGraph (UDGraph.addEdge)
        UDGraph.addEdge(provincetown, truro);
        UDGraph.addEdge(truro, orleans);
        
        UDGraph.addEdge(barnstable, hyannis);
        UDGraph.addEdge(barnstable, sandwich);
        UDGraph.addEdge(barnstable, orleans);  
        
        UDGraph.addEdge(hyannis, falmouth);
        UDGraph.addEdge(hyannis, barnstable);
        UDGraph.addEdge(hyannis, chatham);
		// TODO: employ shortest path method for each city pair
        displayShortestPath(sandwich, falmouth);
        displayShortestPath(sandwich, chatham);
        displayShortestPath(falmouth, orleans);
	}
	private static void displayShortestPath(String start, String end) {
		path = new LinkedStack<>();
		if (UDGraph.getShortestPath(start, end, path)) {
			//TODO: Print message "For the graph in the figure..."
			System.out.println("For the graph in the Figure, the shortest path from " + start + " to " + end + " is");
			displayPath(path);
		} else {
			//TODO: Print message for "No path exists from xx to yy"
			System.out.println("No path exists from " + start + " to " + end);
		}
	}
	public static void displayPath(StackInterface<String> stack) {
		while (!stack.isEmpty()) {
			System.out.println(stack.pop());
		} // end while
		System.out.println();
	} // end displayPath
} // end Driver
