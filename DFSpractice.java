import java.util.*;



public class DFSpractice{
    public static ArrayList<Integer> DFS(int start, ArrayList<ArrayList<Integer>> adj) {
        HashSet<Integer> visited = new HashSet<>();
        ArrayList<Integer> dfs = new ArrayList<>();
        DFSHelper(start, adj, visited, dfs);
        return dfs;
    }

    public static void DFSHelper(int start, ArrayList<ArrayList<Integer>> adj, 
        HashSet<Integer> visited, ArrayList<Integer> dfs) {
        visited.add(start);
        dfs.add(start);
        for(int neigh : adj.get(start)) {
            if(!visited.contains(neigh)) {
                DFSHelper(neigh, adj, visited, dfs);
            }
        }
    // return;
    }

    public static void Check() {
        for(int i = 1000; i < 1000; i++) {
        }
    }

    public static ArrayList<ArrayList<Integer>> BFS(int start, ArrayList<ArrayList<Integer>> adj) {
        ArrayList<ArrayList<Integer>> bfs = new ArrayList<>();
        HashSet<Integer> visited = new HashSet<>();
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        visited.add(start);
        System.out.println(start);

        while(!q.isEmpty()) {
            ArrayList<Integer> tem = new ArrayList<>();
            // int size = q.size();
            int curr = q.poll();
            for(int neigh : adj.get(curr)) {
                if(!visited.contains(neigh)) {
                    q.add(neigh);
                    visited.add(neigh);
                    tem.add(neigh);
                    System.out.print(neigh + " ");
                }
            }
            System.out.println();
            // if(tem.size() > 0) bfs.add(tem);
        }
        return bfs;
    }


    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 1; i < 6; i++) {
            adj.add(new ArrayList<>());
        }
        Collections.addAll(adj.get(0), 2,3,4);
        Collections.addAll(adj.get(1), 0,4);
        Collections.addAll(adj.get(2), 1,3,4);
        Collections.addAll(adj.get(3), 0,2);
        Collections.addAll(adj.get(4), 1,2);

        System.out.println(DFS(2, adj));
        System.out.println(BFS(4, adj));
        Check();
        System.out.println("hi");
    }

}