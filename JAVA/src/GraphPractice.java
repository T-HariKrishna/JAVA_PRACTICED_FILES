



//undirected graph

import java.util.*;

class Graph1 {
	int V;
	ArrayList<LinkedList<Integer>> adjList;

	Graph1(int vertices) {
		this.V = vertices;
		this.adjList = new ArrayList<LinkedList<Integer>>();
		for (int i = 0; i < V; i++) {
			adjList.add(new LinkedList<Integer>());
		}
	}
	
	void addEdge(int u,int v) {
		adjList.get(u).add(v);
		adjList.get(v).add(u);
	}
	
	void display() {
		for (int i = 0; i < V; i++) {
			System.out.print("vertex"+i+"-> ");
			for(Integer neighbor:adjList.get(i)) {
				System.out.print(neighbor+" ");
			}
			System.out.println();
		}
	}
	
	void bfs(int start) {
		System.out.println("vertices in  bfs approach");
		boolean[] visit=new boolean[V];
		Queue<Integer> q=new LinkedList<>();
		q.add(start);
		visit[start]=true;
		while(!q.isEmpty()) {
			int vertex=q.poll();
			System.out.print(vertex+" ");
			for(Integer neighbor:adjList.get(vertex)) {
				if(!visit[neighbor]) {
					q.add(neighbor);
					visit[neighbor]=true;
				}
			}
		}
		System.out.println();
	}
	
	void dfs(int start) {
		System.out.println("vertices in  dfs approach");
		boolean[] visit=new boolean[V];
		visit[start]=true;
		Stack<Integer> stack=new Stack<Integer>();
		stack.push(start);
		while(!stack.isEmpty()) {
			int vertex=stack.pop();
			System.out.print(vertex+" ");
			for(Integer neighbor:adjList.get(vertex)) {
				if(!visit[neighbor]) {
					stack.push(neighbor);
					visit[neighbor]=true;
				}
			}
		}
		System.out.println();
	}
	
	boolean hasCycle() {	
	boolean[] visit=new boolean[V];
		for (int i = 0; i < V; i++) {
			if(!visit[i]) {
				if(dfsForHasCycle(i,-1,visit)) {
					return true;
				}
			}
			
		}
		return false;
	}
	
	
	boolean dfsForHasCycle(int vertex,int parent,boolean[] visit) {
		visit[vertex]=true;
		for(Integer neighbor:adjList.get(vertex)) {
			if(!visit[neighbor]) {
				if(dfsForHasCycle(neighbor, vertex, visit)) {
					return true;
				}
			}
			else if(neighbor!=parent) {
				return true;
			}
		}
		return false;
	}
	
	
	
	boolean hasCycleBfsMain(int start) {
		boolean[] visit=new boolean[V];
		Queue<Integer> q=new LinkedList<>();
		int[] parent=new int[V];
		Arrays.fill(parent, -1);
		visit[start]=true;
		q.add(start);
		while(!q.isEmpty()) {
			int vertex=q.poll();
			for(Integer neighbor:adjList.get(vertex)) {
				if(!visit[neighbor]) {
					visit[neighbor]=true;
					parent[neighbor]=vertex;
					q.add(neighbor);
				}
				else if(parent[vertex]!=neighbor) {
					return true;
				}
			}
		}
		return false;
	}
	
	boolean isBipartiteDfs() {
		int[] color=new int[V];
		Arrays.fill(color, -1);
		for (int i = 0; i < V; i++) {
			if(color[i]==-1) {
				if(!dfsIsBipartite(i,color)) {
					return false;
				}
			}
		}
		return true;
	}
	
	boolean dfsIsBipartite(int src,int[] color) {
//		if(color[src]==-1) {//optional
//			color[src]=0;
//		}
		for(Integer v:adjList.get(src)) {
			if(color[v]==-1) {
				color[v]=1-color[src];
				if(!dfsIsBipartite(v, color)) {
					return false;
				}
			}
			else if(color[v]==color[src]) {
				return false;
			}
		}
		return true;
	}

	 boolean isBipartiteBfs() {
		int[] color=new int[V];
		Arrays.fill(color, -1);
		for(int i=0;i<V;i++) {
			if(color[i]==-1) {
				if(!bfsIsBipartite(i,color)) {
					return false;
				}
			}
		}
		return true;
	}
	
	 boolean bfsIsBipartite(int src,int[] color) {
		 Queue<Integer> q=new LinkedList<Integer>();
		 q.add(src);
		 color[src]=0;
		 while(!q.isEmpty()) {
			 int u = q.poll();
			 for(int v:adjList.get(u)) {
				 if(color[v]==-1) {
					 color[v]=1-color[u];
					 q.add(v);
				 }
				 else if(color[v]==color[u]) {
					 return false;
				 }
			 }
		 }
		 return true;
	 }
	
	
	
}


class GraphPractice {
	public static void main(String[] args) {
		Graph1 g = new Graph1(5);
//		g.addEdge(0, 1);
//		g.addEdge(0, 2);
//		g.addEdge(1, 2);
//		g.addEdge(1, 3);
//		g.addEdge(3, 4);
		
		
		g.addEdge(0, 1);
		g.addEdge(1,2);
		g.addEdge(2, 3);
		g.addEdge(3, 4);
//		g.addEdge(4, 0);
		g.display();
		g.bfs(0);
		g.dfs(0);
		System.out.println("has cycle '"+g.hasCycle()+"'");
		System.out.println("has cycle '"+g.hasCycleBfsMain(0)+"'");
		System.out.println("Is bipartite '"+g.isBipartiteDfs()+"'");
		System.out.println("Is bipartite '"+g.isBipartiteBfs()+"'");
	}
}






/*



//11-11-2024
//directed and weighted graph
import java.util.*;

class Graph {
	int V;// no. of vertices
	ArrayList<LinkedList<Edge>> adjList;

	class Edge {//extra class
		int destination;
		int weight;

		Edge(int destination, int weight) {
			this.destination = destination;
			this.weight = weight;
		}
	}

	Graph(int vertices) {
		this.V = vertices;
		this.adjList = new ArrayList<>();
		for (int i = 0; i < V; i++) {
			adjList.add(new LinkedList<>());

		}
	}

	void addEdge(int u, int v, int weight) {
		adjList.get(u).add(new Edge(v, weight));
	}

	void displayGraph() {
		for (int i = 0; i < V; i++) {
			System.out.print("vertex: " + i + "->");
			for (Edge edge : adjList.get(i)) {
				{
					System.out.print("[" + edge.destination + "," + edge.weight + "]");
				}

			}
			System.out.println();
		}
	}

//	private void topologicalSortUtil(int u, boolean[] visited, Stack<Integer> stack) {
//		visited[u] = true;
//
//		// Visit all neighbors of the current vertex
//		for (Edge edge : adjList.get(u)) {
//			if (!visited[edge.destination]) {
//				topologicalSortUtil(edge.destination, visited, stack);
//			}
//		}
//
//		// Push the current vertex to stack which stores the result
//		stack.push(u);
//	}
//
//	// Method to find the shortest path in a DAG using topological sort
//	void shortestPath(int source) {
//		// Step 1: Get topological sort order
//		Stack<Integer> stack = new Stack<>();
//		boolean[] visited = new boolean[V];
//
//		// Perform DFS for all vertices that have not been visited
//		for (int i = 0; i < V; i++) {
//			if (!visited[i]) {
//				topologicalSortUtil(i, visited, stack);
//			}
//		}
//
//		// Step 2: Initialize distances to all vertices as infinity
//		int[] dist = new int[V];
//		Arrays.fill(dist, Integer.MAX_VALUE);
//		dist[source] = 0; // Distance to source is 0
//
//		// Step 3: Process vertices in topological order
//		while (!stack.isEmpty()) {
//			int u = stack.pop();
//
//			// If the current vertex has an infinite distance, skip it
//			if (dist[u] == Integer.MAX_VALUE){
//				continue;
//			}
//
//			// Update distances to all adjacent vertices of u
//			for (Edge edge : adjList.get(u)) {
//				int v = edge.destination;
//				int weight = edge.weight;
//
//				// Relax the edge if a shorter path is found
//				if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
//					dist[v] = dist[u] + weight;
//				}
//			}
//		}
//		System.out.println("Shortest distances from source vertex " + source + ":");
//        for (int i = 0; i < V; i++) {
//            if (dist[i] == Integer.MAX_VALUE) {
//                System.out.println("Vertex " + i + " is unreachable.");
//            } else {
//                System.out.println("Vertex " + i + " -> " + dist[i]);
//            }
//        }
//	}


	void dijkstra(int source) {
        // Distance array to store the shortest distance from the source to each vertex
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE); // Initialize all distances as infinity
        dist[source] = 0; // Distance to source is 0

        // Priority Queue (Min-Heap) to store nodes and their distances
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.weight));
        pq.offer(new Edge(source, 0)); // Start with the source node

        // Process the graph
        while (!pq.isEmpty()) {
            // Get the vertex with the minimum distance
            Edge current = pq.poll();
            int u = current.destination;
            int currentDist = current.weight;

            // If the current distance is already greater than the stored one, skip processing
            if (currentDist > dist[u]) {
                continue;
            }

            // Relax edges
            for (Edge edge : adjList.get(u)) {
                int v = edge.destination;
                int weight = edge.weight;

                // If a shorter path is found
                if (dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    pq.offer(new Edge(v, dist[v])); // Push updated distance to priority queue
                }
            }
        }

        // Print the shortest distances
        System.out.println("Shortest distances from node " + source + ":");
        for (int i = 0; i < V; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                System.out.println("Node " + i + " is unreachable.");
            } else {
                System.out.println("Node " + i + ": " + dist[i]);
            }
        }
    }


	void dijkstraPractice(int source) {
		int[] dist=new int[V];
		Arrays.fill(dist,Integer.MAX_VALUE);
		dist[source]=0;
		PriorityQueue<Edge> pq=new PriorityQueue<>(Comparator.comparingInt(a->a.weight));
		pq.offer(new Edge(source,0));

		while(!pq.isEmpty()) {
			Edge current=pq.poll();
			int u=current.destination;
			int curDistance=current.weight;
			if(curDistance>dist[u]) {
				continue;
			}

			for (Edge edge : adjList.get(u)) {
				int v=edge.destination;
				int weight=edge.weight;
				if(dist[u]+weight<dist[v]) {
					dist[v]=dist[u]+weight;
					pq.offer(new Edge(v,dist[v]));
				}
			}

		}
		System.out.println("Shortest distances from node " + source + ":");
		for (int i = 0; i < V; i++) {
			if (dist[i]==Integer.MAX_VALUE) {
				System.out.println("Node "+i+"->Unreachable distance");
			} else {
				System.out.println("Node "+i+"->"+dist[i]+" unit distance");
			}
		}
	}

	 void bellmanFord(int source) {
	        // Array to store the shortest distance from the source to each vertex
	        int[] dist = new int[V];
	        Arrays.fill(dist, Integer.MAX_VALUE); // Initialize all distances to infinity
	        dist[source] = 0; // Distance to source is 0

	        // Relax all edges V-1 times
	        for (int i = 1; i < V; i++) {
	            for (int u = 0; u < V; u++) {
	                for (Edge edge : adjList.get(u)) {
	                    int v = edge.destination;
	                    int weight = edge.weight;

	                    // Relax the edge if a shorter path is found
	                    if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
	                        dist[v] = dist[u] + weight;
	                    }
	                }
	            }
	        }

	        // Check for negative weight cycles
	        for (int u = 0; u < V; u++) {
	            for (Edge edge : adjList.get(u)) {
	                int v = edge.destination;
	                int weight = edge.weight;

	                // If we can still relax an edge, then there is a negative weight cycle
	                if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
	                    System.out.println("Graph contains negative weight cycle");
	                    return;
	                }
	            }
	        }

	        // Print the shortest distances from the source
	        System.out.println("Shortest distances from source vertex " + source + ":");
	        for (int i = 0; i < V; i++) {
	            if (dist[i] == Integer.MAX_VALUE) {
	                System.out.println("Vertex " + i + " is unreachable.");
	            } else {
	                System.out.println("Vertex " + i + ": " + dist[i]);
	            }
	        }
	    }


	 void primsAlgorithm1(int source) {
		 boolean[] visit=new boolean[V];
		 int minWeight=0;
		 PriorityQueue<Edge> pq=new PriorityQueue<Edge>(Comparator.comparingInt(a->a.weight));
		 for(Edge edge:adjList.get(source)) {
			 pq.add(edge);
		 }
		 visit[source]=true;
		 while(!pq.isEmpty()) {
			Edge edge=pq.poll();
			int u=edge.destination;
			if(visit[u]) {
				continue;
			}
			minWeight+=edge.weight;
			visit[u]=true;
			System.out.println("Edge weight "+edge.weight);
			for(Edge neighbor:adjList.get(u)) {
				int v=neighbor.destination;
				if(!visit[v]) {
					pq.add(neighbor);
				}
			}
		 }
		 System.out.println("Total weight "+minWeight);


	 }

	 //23-11-24
	 void primsAlgorithm() {
	        // To track which vertices are in the MST
	        boolean[] inMST = new boolean[V];

	        // Min-heap to get the minimum weight edge
	        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));

	        // Start from vertex 0
	        inMST[0] = true;

	        // Add all edges from vertex 0 to the priority queue
	        for (Edge edge : adjList.get(0)) {
	            pq.add(edge);
	        }

	        // To keep track of the MST edges
	        int mstWeight = 0;
	        System.out.println("Edges in the Minimum Spanning Tree:");

	        // Number of edges added to MST will be V - 1
	        while (!pq.isEmpty()) {
	            Edge edge = pq.poll();
	            int u = edge.destination;

	            // If the vertex is already in MST, ignore it
	            if (inMST[u]) continue;

	            // Include this edge in the MST
	            mstWeight += edge.weight;
	            inMST[u] = true;
	            System.out.println("Edge: " + edge.weight);

	            // Add all edges from this vertex to the priority queue
	            for (Edge nextEdge : adjList.get(u)) {
	                if (!inMST[nextEdge.destination]) {
	                    pq.add(nextEdge);
	                }
	            }
	        }

	        System.out.println("Total weight of MST: " + mstWeight);
	    }

	 //30-11-2024
	 void floydWarshall() {
	        // Create the distance matrix, initialized to infinity
	        int[][] dist = new int[V][V];
	        final int INF = Integer.MAX_VALUE / 2; // Use a large value to represent infinity

	        // Initialize the distance matrix
	        for (int i = 0; i < V; i++) {
	            for (int j = 0; j < V; j++) {
	                if (i == j) {
	                    dist[i][j] = 0; // The distance from a vertex to itself is 0
	                } else {
	                    dist[i][j] = INF; // Initially, set distances to "infinity"
	                }
	            }
	        }

	        // Populate the distance matrix with the edge weights
	        for (int u = 0; u < V; u++) {
	            for (Edge edge : adjList.get(u)) {
	                dist[u][edge.destination] = edge.weight; // Set the direct edge distances
	            }
	        }



	        // Floyd-Warshall core algorithm
	        for (int k = 0; k < V; k++) {//verticesf
	            for (int i = 0; i < V; i++) {
	                for (int j = 0; j < V; j++) {
	                    if (dist[i][k] != INF && dist[k][j] != INF && dist[i][j] > dist[i][k] + dist[k][j]) {
	                        dist[i][j] = dist[i][k] + dist[k][j];
	                    }
	                }
	            }
	        }


	        //for negative cycle
	        for(int i=0;i<V;i++) {
	        	if(dist[i][i]< 0) {
	        		System.out.println("Have negative cycle");
	        		return;
	        	}
	        }


	        // Print the resulting shortest path distance matrix
	        System.out.println("Shortest distances between every pair of vertices:");
	        for (int i = 0; i < V; i++) {
	        	System.out.print("vertex :"+i+" -> ");
	            for (int j = 0; j < V; j++) {
	                if (dist[i][j] == INF) {
	                    System.out.print("INF ");
	                } else {
	                    System.out.print(dist[i][j] + " ");
	                }
	            }
	            System.out.println();
	        }
//	        System.out.println("from vetext "+from+" to "+to+" is "+dist[from][to]+" unit");
	 }



}

class DSA {
	public static void main(String[] args) {
		Graph g = new Graph(6);

//		g.addEdge(0, 1, 5);
//        g.addEdge(0, 2, 3);
//        g.addEdge(1, 3, 6);
//        g.addEdge(1, 2, 2);
//        g.addEdge(2, 4, 4);
//        g.addEdge(2, 5, 2);
//        g.addEdge(2, 3, 7);
//        g.addEdge(3, 5, 1);
//        g.addEdge(3, 4, -1);
//        g.addEdge(4, 5, -2);

		//BellMan-Ford
		g.addEdge(3,2,6);
		g.addEdge(5,3,1);
		g.addEdge(0,1,5);
		g.addEdge(1,5,-3);
		g.addEdge(1,2,-2);
		g.addEdge(3,4,-2);
		g.addEdge(2,4,3);
		g.displayGraph();
//		Negative cycle
//		Graph g = new Graph(4);
//		g.addEdge(1, 2, -2);
//		g.addEdge(2, 3, -1);
//		g.addEdge(3, 1, 2);


//		g.bellmanFord(1);
//		g.primsAlgorithm();
		g.primsAlgorithm1(0);
//		g.floydWarshall();
//		g.floydWarshall(0,4);
	}
}




*/ 
