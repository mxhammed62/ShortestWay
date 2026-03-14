*ShortestWay - Pathfinding Algorithm*

The ShortestWay.java class implements a backtracking algorithm to solve the "Shortest Path" problem within a directed graph using a recursive depth-first approach.


**Adjacency Matrix:**
The graph is represented by a 2D integer array a.
A value of -1 indicates that no connection exists between two knots.
Values of 0 or 1 represent the weight or cost of the edge between knots.

**Node Mapping:** 
A string array names maps matrix indices to readable names, from "start" to "ziel".

**Recursive Search (Backtracking):**
The go(...) method recursively explores all possible paths from the starting knot to the FINISH_KNOT.
To prevent infinite loops, the algorithm checks if a knot is already part of the current path using !way.contains(names[nextKnot]).

**Optimization:**
Whenever the FINISH_KNOT is reached, the algorithm compares the sumWayCosts to the current minWayCosts and updates the cheapestWay variable if a better route is found.


*Technical Specifications*

**Algorithm:** Depth-First Search (DFS) with cost accumulation.

**Knot Management:** Uses COUNT_KNOTS to iterate through the adjacency matrix.

**Output:** 
The program prints every valid path found to the console and concludes with the cheapest Way and its associated costs.
