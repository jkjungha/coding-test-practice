import java.util.*;
import java.io.*;

public class Main {
    static TreeSet<Integer>[] graph; 
    static boolean[] visited;
    static StringBuilder sb;

    public static void main(String[] args) throws IOException {

      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st = new StringTokenizer(br.readLine());
      int N = Integer.parseInt(st.nextToken());
      int M = Integer.parseInt(st.nextToken());
      int V = Integer.parseInt(st.nextToken());

      graph = new TreeSet[N+1];
      visited = new boolean[N+1];
      for(int i=1;i<=N;i++){
        graph[i] = new TreeSet<>();
      }
      sb = new StringBuilder();

      for(int i=0;i<M;i++){
        st = new StringTokenizer(br.readLine());
        int node1 = Integer.parseInt(st.nextToken());
        int node2 = Integer.parseInt(st.nextToken());
        graph[node1].add(node2);
        graph[node2].add(node1);
      }
      
  
      dfs(V);
      sb.append("\n");
      visited = new boolean[N+1];
      bfs(V);
      System.out.println(sb);
    }

    static void dfs(int V){
      sb.append(V+" ");
      visited[V] = true;

      for(int node : graph[V]){
        if(!visited[node]){
          dfs(node);
        }
      }
    }

    static void bfs(int V){

      Queue<Integer> queue = new ArrayDeque<>();
      queue.offer(V);
      visited[V] = true;

      while(!queue.isEmpty()){
        int cur = queue.poll();
        sb.append(cur+" ");
        
        for(int node : graph[cur]){
          if(!visited[node]){
            queue.offer(node);
            visited[node] = true;
          }
        }
      }
    }
}