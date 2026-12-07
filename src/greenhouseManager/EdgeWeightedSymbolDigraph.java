package greenhouseManager;

import edu.princeton.cs.algs4.DirectedEdge;
import edu.princeton.cs.algs4.EdgeWeightedDigraph;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.ST;

/**
 *  The {@code EdgeWeightedSymbolGraph} class represents an undirected edge-weighted graph, where the
 *  vertex names are arbitrary strings.
 *  
 *  This class is based on the algs4 SymbolDigraph class.
 *
 *  @author Robert Sedgewick
 *  @author Kevin Wayne
 *  @author Lydia Steinberg .. modifications to allow EdgeWeightedDigraph
 */
public class EdgeWeightedSymbolDigraph {
    private ST<String, Integer> st;  // string -> index
    private String[] keys;           // index  -> string
    private EdgeWeightedDigraph digraph;             // the underlying graph

    /**
     * Initializes a digraph from a file using the specified delimiter.
     * Each line in the file contains the two names of a vertex,
     * followed by the edge weight, separated by the delimiter.
     * @param filename the name of the file
     * @param delimiter the delimiter between fields
     */
    public EdgeWeightedSymbolDigraph(String filename, String delimiter) {
        st = new ST<String, Integer>();

        // First pass builds the index by reading strings to associate
        // distinct strings with an index
        In in = new In(filename);
        // while (in.hasNextLine()) {
        while (!in.isEmpty()) {
            String[] a = in.readLine().split(delimiter);
            for (int i = 0; i < 2; i++) {
                if (!st.contains(a[i]))
                    st.put(a[i], st.size());
            }
        }

        // inverted index to get string keys in an array
        keys = new String[st.size()];
        for (String name : st.keys()) {
            keys[st.get(name)] = name;
        }

        // second pass builds the graph by creating an Edge
        // based on the two vertices and the weight on each line
        digraph = new EdgeWeightedDigraph(st.size());
        in = new In(filename);
        while (in.hasNextLine()) {
            String[] a = in.readLine().split(delimiter);
            int v = st.get(a[0]);
            int w = st.get(a[1]);
            double weight = Double.parseDouble(a[2]);
            DirectedEdge edge = new DirectedEdge(v, w, weight);
            digraph.addEdge(edge);
        }
    }

    /**
     * Does the graph contain the vertex named {@code s}?
     * @param s the name of a vertex
     * @return {@code true} if {@code s} is the name of a vertex, and {@code false} otherwise
     */
    public boolean contains(String s) {
        return st.contains(s);
    }


    /**
     * Returns the integer associated with the vertex named {@code s}.
     * @param s the name of a vertex
     * @return the integer (between 0 and <em>V</em> - 1) associated with the vertex named {@code s}
     */
    public int indexOf(String s) {
        return st.get(s);
    }

    /**
     * Returns the name of the vertex associated with the integer {@code v}.
     * @param  v the integer corresponding to a vertex (between 0 and <em>V</em> - 1)
     * @throws IllegalArgumentException unless {@code 0 <= v < V}
     * @return the name of the vertex associated with the integer {@code v}
     */
    public String nameOf(int v) {
        validateVertex(v);
        return keys[v];
    }

    /**
     * Returns the digraph associated with the symbol digraph. It is the client's responsibility
     * not to mutate the graph.
     * @return the digraph associated with the symbol digraph
     */
    public EdgeWeightedDigraph digraph() {
        return digraph;
    }
    
    /**
     * Returns the single adjacent DirectedEdge for a given digraph.adj() iterable, if there is only one.
     * @return
     */
    public DirectedEdge singleAdj(int v) {
    	int iterations = 0;
    	DirectedEdge adj = null;
    	
    	for (DirectedEdge edge : digraph.adj(v)) {
    		adj = edge;
    		iterations++;
    	}
    	
    	if (iterations == 1) { // if there was a single iteration, and thus a single adjacent DirectedEdge
    		return adj;
    	}
    	else {
    		return null;
    	}
    }

    // throw an IllegalArgumentException unless {@code 0 <= v < V}
    private void validateVertex(int v) {
        int V = digraph.V();
        if (v < 0 || v >= V)
            throw new IllegalArgumentException("vertex " + v + " is not between 0 and " + (V-1));
    }
}

/******************************************************************************
 *  Copyright statement from class SymbolGraph:
 *  
 *  Copyright 2002-2025, Robert Sedgewick and Kevin Wayne.
 *
 *  This file is part of algs4.jar, which accompanies the textbook
 *
 *      Algorithms, 4th edition by Robert Sedgewick and Kevin Wayne,
 *      Addison-Wesley Professional, 2011, ISBN 0-321-57351-X.
 *      http://algs4.cs.princeton.edu
 *
 *
 *  algs4.jar is free software: you can redistribute it and/or modify
 *  it under the terms of the GNU General Public License as published by
 *  the Free Software Foundation, either version 3 of the License, or
 *  (at your option) any later version.
 *
 *  algs4.jar is distributed in the hope that it will be useful,
 *  but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *  GNU General Public License for more details.
 *
 *  You should have received a copy of the GNU General Public License
 *  along with algs4.jar.  If not, see http://www.gnu.org/licenses.
 ******************************************************************************/
