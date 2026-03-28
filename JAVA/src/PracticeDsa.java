
import java.util.*;

//2-12-2024

//practiced directed all operation and algorithms
class GraphD_S {
	int V;
	ArrayList<LinkedList<Edge>> adjList;

	class Edge {
		int source;
		int destination;
		int weight;

		Edge(int destination, int weight) {

			this.destination = destination;
			this.weight = weight;
		}
	}

	GraphD_S(int ex) {
		this.V = ex;
		this.adjList = new ArrayList<>();
		for (int i = 0; i < V; i++) {
			adjList.add(new LinkedList<>());
		}
	}

	void addEdge(int u, int v, int w) {
		adjList.get(u).add(new Edge(v, w));
		adjList.get(v).add(new Edge(u, w));
	}

	void display() {
		for (int i = 0; i < V; i++) {
			System.out.print("vertex " + i + " ->");
			for (Edge neighbor : adjList.get(i)) {
				System.out.print("[" + neighbor.destination + "," + neighbor.weight + "]");
			}
			System.out.println();
		}
	}

	// Bfs uses queue
	void Bfs(int src) {
		System.out.println("Breadth First Traversal");
		boolean visit[] = new boolean[V + 1];
		Queue<Integer> q = new LinkedList<Integer>();
		visit[src] = true;
		q.add(src);
		while (!q.isEmpty()) {
			int u = q.poll();
			System.out.print(u + " ");
			// to sort destinations in descending order
//			List<Edge> edges=adjList.get(u);
//			edges.sort(Comparator.comparingInt(a->a.destination));
			for (Edge v : adjList.get(u)) {
				if (!visit[v.destination]) {
					visit[v.destination] = true;
					q.add(v.destination);
				}
			}
		}
		System.out.println();
	}

	void Dfs(int src) { // use stack (or) recursion approach
		System.out.println("Depth First Traversal");
		ArrayDeque<Integer> stack = new ArrayDeque<Integer>();
		boolean[] visit = new boolean[V];
		visit[src] = true;
		stack.push(src);
		while (!stack.isEmpty()) {
			int u = stack.pop();
			System.out.print(u + " ");
			for (Edge v : adjList.get(u)) {
				if (!visit[v.destination]) {
					visit[v.destination] = true;
					stack.push(v.destination);
				}
			}
		}
		System.out.println();
	}

	// Cycle Detection
	boolean hasCycle() {
		int[] visit = new int[V];
		int[] pathVisited = new int[V];
		for (int i = 0; i < V; i++) {
			if (visit[i] == 0) {
				if (hasCycleDfs(i, visit, pathVisited)) {
					return true;
				}
			}
		}
		return false;
	}

	boolean hasCycleDfs(int v, int[] visit, int[] pathvisited) {

		visit[v] = 1;
		pathvisited[v] = 1;
		for (Edge neighbor : adjList.get(v)) {
			if (visit[neighbor.destination] == 0) {
				if (hasCycleDfs(neighbor.destination, visit, pathvisited)) {
					return true;
				}
			} else if (pathvisited[neighbor.destination] == 1) {
				return true;
			}
		}

		pathvisited[v] = 0;
		return false;
	}

	// topological sort

	void topoSort() {
		System.out.println("Toposort using DFS approach");
		int[] topo = new int[V];
		boolean[] visit = new boolean[V];
		boolean[] inStack = new boolean[V];
		boolean isCycleDetected = false;
		ArrayDeque<Integer> stack = new ArrayDeque<Integer>();
		for (int i = 0; i < V; i++) {
			if (!visit[i]) {
				if (topoSortDfs(i, visit, stack, inStack)) {
					isCycleDetected = true;
					break;
				}
			}
		}

//		if (isCycleDetected) {
//			System.out.println("Graph has cycle, toposort is aplicable for directed Acyclic graphs only");
//		} else {
//			int j = 0;
//			while (!stack.isEmpty()) {
//				topo[j++] = stack.pop();
//			}
//
//			for (int i = 0; i < topo.length; i++) {
//				System.out.print(topo[i] + " ");
//			}
//		}

		// if c==v has no cycle
		int j = 0;
		int c = 0;
		while (!stack.isEmpty()) {
			topo[j++] = stack.pop();
			c++;
		}

		if (c != V) {
			System.out.println("Graph has cycle, toposort is aplicable for directed Acyclic graphs only");
			return;
		}

		for (int i = 0; i < topo.length; i++) {
			System.out.print(topo[i] + " ");
		}

		System.out.println();
	}

	boolean topoSortDfs(int v, boolean[] visit, ArrayDeque<Integer> stack, boolean[] inStack) {
		visit[v] = true;
		inStack[v] = true;
		for (Edge neighbor : adjList.get(v)) {
			if (inStack[neighbor.destination]) {
				return true;
			}
			if (!visit[neighbor.destination]) {
				if (topoSortDfs(neighbor.destination, visit, stack, inStack)) {
					return true;
				}
			}
		}
		inStack[v] = false;
		stack.push(v);

		return false;
	}

	// Khan's algorithm (TopoSort in BFS approach)
	void topoSortBfs() {
		int[] topo = new int[V];
		int[] inDegree = new int[V];
		System.out.println("Toposort using Khan's Algorithm");
		Queue<Integer> q = new LinkedList<Integer>();
		for (int i = 0; i < V; i++) {
			for (Edge edge : adjList.get(i)) {
				inDegree[edge.destination]++;
			}
		}
		int j = 0;
		for (int i = 0; i < V; i++) {
			if (inDegree[i] == 0) {
				q.add(i);
			}
		}
		int c = 0;
		while (!q.isEmpty()) {
			int u = q.poll();
			topo[j++] = u;
			c++;
			for (Edge edge : adjList.get(u)) {
				inDegree[edge.destination]--;
				if (inDegree[edge.destination] == 0) {
					q.add(edge.destination);
				}
			}

		}

		if (c != V) {
			System.out.println("Graph has cycle, toposort is aplicable for directed Acyclic graphs only");
			return;
		}
		for (int i = 0; i < topo.length; i++) {
			System.out.print(topo[i] + " ");
		}

		System.out.println();
	}

//	void topoSort_S_P(int u, boolean[] visit, ArrayDeque<Integer> stack) {
//		visit[u] = true;
//		for (Edge edge : adjList.get(u)) {
//			if (!visit[edge.destination]) {
//				topoSort_S_P(edge.destination, visit, stack);
//			}
//		}
//		stack.push(u);
//	}

//	void shortestPath(int src) {
//		boolean[] visited = new boolean[V];
//		int[] dist = new int[V];
//		ArrayDeque<Integer> stack = new ArrayDeque<Integer>();
//		for (int i = 0; i < V; i++) {
//			if (!visited[i]) {
//				topoSort_S_P(i, visited, stack);
//			}
//		}
//
//		Arrays.fill(dist, Integer.MAX_VALUE);
//		dist[src] = 0;
//		while (!stack.isEmpty()) {
//			int u = stack.pop();
//			if (dist[u] == Integer.MAX_VALUE) {
//				continue;
//			}
//			for (Edge edge : adjList.get(u)) {
//				int v = edge.destination;
//				int weight = edge.weight;
//				if (dist[u] != Integer.MAX_VALUE && dist[u] + weight <= dist[v]) {
//					dist[v] = dist[u] + weight;
//				}
//			}
//
//		}
//		System.out.println("Shortest path from source " + src);
//
//		for (int i = 0; i < dist.length; i++) {
//			if (dist[i] == Integer.MAX_VALUE) {
//				System.out.println("vertex "+i+" is unreachable");
//			}
//			else {				
//				System.out.println("vertex "+i+" "+dist[i]);
//			}
//		}
//	}

	// shortest path using topo-sort
	void topoSort_S_P(int u, boolean[] visit, ArrayDeque<Integer> stack) {
		visit[u] = true;
		for (Edge neighbor : adjList.get(u)) {
			if (!visit[neighbor.destination]) {
				topoSort_S_P(neighbor.destination, visit, stack);
			}
		}
		stack.push(u);
	}

	void shortestPath(int src) {
		boolean[] visit = new boolean[V];
		int[] dist = new int[V];
		ArrayDeque<Integer> stack = new ArrayDeque<Integer>();
		Arrays.fill(dist, Integer.MAX_VALUE);
		for (int i = 0; i < V; i++) {
			if (!visit[i]) {
				topoSort_S_P(i, visit, stack);
			}
		}
		dist[src] = 0;
		while (!stack.isEmpty()) {
			int u = stack.pop();
			if (dist[u] == Integer.MAX_VALUE) {
				continue;
			}

			for (Edge edge : adjList.get(u)) {
				int v = edge.destination;
				int w = edge.weight;
				if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
					dist[v] = dist[u] + w;
				}
			}
		}

		System.out.println("Shortest Path from " + src);
		for (int i = 0; i < dist.length; i++) {
			if (dist[i] == Integer.MAX_VALUE) {
				System.out.println("to vertex " + i + " is INF");
			} else {
				System.out.println("to vertex " + i + " reach at " + dist[i]);
			}
		}
	}

	// Dijk-stra's algorithm
//	void shortestPathUSingDijkStraAlgo(int src) {
//		PriorityQueue<Edge> pq = new PriorityQueue<Edge>(Comparator.comparingInt(a -> a.weight));
//		int[] dist = new int[V];
//		Arrays.fill(dist, Integer.MAX_VALUE);
//		dist[src] = 0;
//		pq.add(new Edge(src, 0));
//		while (!pq.isEmpty()) {
//			Edge edge = pq.poll();
//			int u = edge.destination;
//			int currentWeight = edge.weight;
//			if (currentWeight > dist[u]) {
//				continue;
//			}
//			for (Edge neighbor : adjList.get(u)) {
//				int v = neighbor.destination;
//				int w = neighbor.weight;
//				if (dist[u] + w < dist[v]) {
//					dist[v] = dist[u] + w;
//					pq.offer(new Edge(v, dist[v]));
//				}
//			}
//		}
//
//		System.out.println("Shortest Path Dijk-stra's algorithm from " + src);
//		for (int i = 0; i < dist.length; i++) {
//			if (dist[i] == Integer.MAX_VALUE) {
//				System.out.println("to vertex " + i + " is INF");
//			} else {
//				System.out.println("to vertex " + i + " reach at " + dist[i]);
//			}
//		}
//	}

	// Bellman-Ford Algorithm(relax edges (V-1) times& (V) times to check the
	// negative cycles i.e.,having the distance less than zero)
	void shortestPathUSingBellManFordAlgo(int src) {
		int dist[] = new int[V];
		Arrays.fill(dist, Integer.MAX_VALUE);
		dist[src] = 0;
		for (int i = 0; i < V - 1; i++) {
			for (int u = 0; u < V; u++) {
				for (Edge edge : adjList.get(u)) {
					int v = edge.destination;
					int w = edge.weight;
					if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
						dist[v] = dist[u] + w;
					}
				}
			}
		}

		for (int i = 0; i < V - 1; i++) {
			for (int u = 0; u < V; u++) {
				for (Edge edge : adjList.get(u)) {
					int v = edge.destination;
					int w = edge.weight;
					if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
						System.out.println("Have negative cycles");
						return;
					}
				}
			}
		}

		System.out.println("Shortest Path Bellman-Ford algorithm from " + src);
		for (int i = 0; i < dist.length; i++) {
			if (dist[i] == Integer.MAX_VALUE) {
				System.out.println("to vertex " + i + " is INF");
			} else {
				System.out.println("to vertex " + i + " reach at " + dist[i]);
			}
		}
	}

	// Floyed warshell Algorithm
	void shortestPathFloyedWarshellAlgo() {
		int[][] dist = new int[V][V];
		final int INF = Integer.MAX_VALUE;
		for (int i = 0; i < dist.length; i++) {
			for (int j = 0; j < dist[i].length; j++) {
				if (i == j) {
					dist[i][j] = 0;
				} else {
					dist[i][j] = INF;
				}
			}
		}
		for (int u = 0; u < V; u++) {
			for (Edge edge : adjList.get(u)) {
				dist[u][edge.destination] = edge.weight;
			}
		}
		for (int k = 0; k < V; k++) {
			for (int i = 0; i < dist.length; i++) {
				for (int j = 0; j < dist[i].length; j++) {
					if (dist[i][k] != INF && dist[k][j] != INF && dist[i][j] > dist[i][k] + dist[k][j]) {
						dist[i][j] = dist[i][k] + dist[k][j];
					}
				}
			}
		}

		for (int i = 0; i < V; i++) {
			if (dist[i][i] < 0) {
				System.out.println("Have negative cycle");
				return;
			}
		}

		// Print the resulting shortest path distance matrix
		System.out.println("Shortest distances between every pair of vertices:");
		for (int i = 0; i < V; i++) {
			System.out.print("vertex :" + i + " -> ");
			for (int j = 0; j < V; j++) {
				if (dist[i][j] == INF) {
					System.out.print("INF ");
				} else {
					System.out.print(dist[i][j] + " ");
				}
			}
			System.out.println();
		}
	}

	// prim's algorithm
	void primsAlogorithm(int src) {
		boolean[] visit = new boolean[V];
		int minWeight = 0;
		PriorityQueue<GraphD_S.Edge> pq = new PriorityQueue<Edge>(Comparator.comparingInt(a -> a.weight));
		for (Edge edge : adjList.get(src)) {
			pq.add(edge);
		}
		visit[src] = true;
		while (!pq.isEmpty()) {
			Edge edge = pq.poll();
			int v = edge.destination;
			int w = edge.weight;

			if (visit[v]) {
				continue;
			}
			System.out.println("Edge weight" + edge.weight);
			minWeight += w;
			visit[v] = true;
			for (Edge nextEdge : adjList.get(v)) {
				if (!visit[nextEdge.destination]) {
					pq.add(nextEdge);
				}
			}
		}
		System.out.println("Total weight" + minWeight);
	}
}

public class PracticeDsa {

	public static void main(String[] args) {
		System.out.println("Hello");
//		GraphD_S g = new GraphD_S(6);
//		g.addEdge(3, 2, 6);
//		g.addEdge(5, 3, 1);
//		g.addEdge(0, 1, 5);
//		g.addEdge(1, 5, -3);
//		g.addEdge(1, 2, -2);
//		g.addEdge(3, 4, -2);
//		g.addEdge(2, 4, 3);

//		GraphD_S g = new GraphD_S(3);//cycle detection
//		g.addEdge(0, 1, -1);
//		g.addEdge(1, 2, -2);
//		g.addEdge(2,0,2);

//		g.display();

//		
//		g.Bfs(0);
//		
//		g.Dfs(0);
//		System.out.println("has cycle "+g.hasCycle());
//		
//		g.topoSort();
//		
//		g.topoSortBfs();
//
		GraphD_S g = new GraphD_S(7);// prim's algorithm minWeight 17
		g.addEdge(1, 4, 1);
		g.addEdge(1, 5, 4);
		g.addEdge(1, 2, 2);
		g.addEdge(2, 3, 3);
		g.addEdge(2, 6, 7);
		g.addEdge(2, 4, 3);
		g.addEdge(3, 6, 8);
		g.addEdge(3, 4, 5);
//
		g.display();
		g.shortestPath(0);
//		g.shortestPathUSingDijkStraAlgo(0);

		g.shortestPathUSingBellManFordAlgo(0);

		g.shortestPathFloyedWarshellAlgo();

		g.primsAlogorithm(1);

	}

}

/*
 * 
 * //un-weighted graph
 * 
 * class GraphD_S { static int V; ArrayList<LinkedList<Integer>> adjList;
 * 
 * GraphD_S(int V) { this.V = V; adjList = new ArrayList<>(); for (int i = 0; i
 * < V; i++) { adjList.add(new LinkedList<Integer>()); } }
 * 
 * void addEdge(int u, int v) { adjList.get(u).add(v); // adjList.get(v).add(u);
 * }
 * 
 * void display() { for (int i = 0; i < V; i++) { System.out.print(i + " -> ");
 * for (Integer neighbor : adjList.get(i)) { System.out.print(neighbor + " "); }
 * System.out.println(); } }
 * 
 * void Bfs(int src) { System.out.println("BFS TRAVERSAL"); Queue<Integer> q =
 * new LinkedList<>(); boolean[] visit = new boolean[V]; visit[src] = true;
 * q.add(src); while (!q.isEmpty()) { int u = q.poll(); System.out.print(u +
 * " "); for (Integer neighbor : adjList.get(u)) { if (!visit[neighbor]) {
 * visit[neighbor] = true; q.add(neighbor); } } } System.out.println(); }
 * 
 * void Dfs(int src) { System.out.println("DFS TRAVERSAL"); ArrayDeque<Integer>
 * stack = new ArrayDeque<>(); boolean[] visit = new boolean[V]; visit[src] =
 * true; stack.push(src); while (!stack.isEmpty()) { int u = stack.pop();
 * System.out.print(u + " "); for (Integer v : adjList.get(u)) { if (!visit[v])
 * { visit[v] = true; stack.push(v); } } } System.out.println(); }
 * 
 * boolean hasCycleDfs() { boolean[] visit=new boolean[V];
 * 
 * for(int i=0;i<V;i++) { if(!visit[i]) { if(chechDfs(i,-1,visit)) { return
 * true; } } } return false; }
 * 
 * boolean chechDfs(int v,int parent,boolean[] visit) { visit[v]=true;
 * for(Integer neighbor:adjList.get(v)) { if(!visit[neighbor]) {
 * if(chechDfs(neighbor, v, visit)) { return true; } } else if(parent!=neighbor)
 * { return true; } } return false; }
 * 
 * boolean hasCycleBfs(int src) { Queue<Integer> q=new LinkedList<Integer>();
 * boolean[] visit = new boolean[V]; int[] parent = new int[V];
 * Arrays.fill(parent, -1); visit[src]=true; q.add(src); while(!q.isEmpty()) {
 * int u=q.poll(); for(Integer v:adjList.get(u)) { if(!visit[v]) {
 * visit[v]=true; parent[v]=u; q.add(v); } else if(parent[u]!=v) { return true;
 * } } } return false; }
 * 
 * boolean hasCycleDirected() { int[] visit=new int[V]; int[] pathVisited=new
 * int[V]; for(int i=0;i<V;i++) { if(visit[i]==0) {
 * if(dfsHasCycleDIrected(i,visit,pathVisited)) { return true; } } } return
 * false; }
 * 
 * boolean dfsHasCycleDIrected(int u,int[] visit,int[] pathVisited) {
 * visit[u]=1; pathVisited[u]=1; for(Integer v:adjList.get(u)) { if(visit[v]==0)
 * { if(dfsHasCycleDIrected(v,visit,pathVisited)) { return true; } } else
 * if(pathVisited[v]==1) { return true; }
 * 
 * } pathVisited[u]=2; return false; } }
 * 
 * public class PracticeDsa { public static void main(String[] args) { GraphD_S
 * g = new GraphD_S(8); g.addEdge(1, 2); g.addEdge(2, 3); g.addEdge(3, 4);
 * g.addEdge(4, 5); g.addEdge(5, 6); g.addEdge(6, 7); g.addEdge(1,
 * 6);//undirected // g.addEdge(6, 1);//directed
 * 
 * 
 * 
 * // GraphD_S g = new GraphD_S(8); // g.addEdge(0, 1); // g.addEdge(1, 2); //
 * g.addEdge(3, 7);
 * 
 * 
 * g.display();
 * 
 * g.Bfs(1); g.Dfs(1); boolean[] visit = new boolean[GraphD_S.V]; //to get all
 * divided components // for(int i=0;i<GraphD_S.V;i++) { // if(!visit[i]) { //
 * g.Dfs(i,visit); // } // }
 * 
 * 
 * System.out.println("Has cycle "+g.hasCycleDfs());
 * System.out.println("Has cycle "+g.hasCycleBfs(1));
 * System.out.println("Has cycle "+g.hasCycleDirected()); } }
 * 
 */

//import java.util.ArrayList;
//import java.util.LinkedList;
//
//class GraphD_S{
//	ArrayList<LinkedList<Integer>> adjList;
//	int V;
//	
//	GraphD_S(int V){
//		this.V=V;
//		this.adjList=new ArrayList<>(V);
//		
//		for(int i=0;i<V;i++) {
//			adjList.add(new LinkedList<>());
//		}
//	}
//}