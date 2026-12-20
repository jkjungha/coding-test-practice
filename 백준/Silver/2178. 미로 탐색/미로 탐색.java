import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      int[] dx = {1,0,0,-1};
      int[] dy = {0,1,-1,0};
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      
      StringTokenizer st = new StringTokenizer(br.readLine());
      int N = Integer.parseInt(st.nextToken());
      int M = Integer.parseInt(st.nextToken());

      int[][] map = new int[N][M];
      boolean[][] visited = new boolean[N][M];
      
      for(int i=0;i<N;i++){
        String str = br.readLine();
        for(int j=0;j<M;j++){
          map[i][j] = str.charAt(j) - '0';
        }
      }

      Queue<int[]> queue = new ArrayDeque<>();
      queue.offer(new int[]{0,0,1});
      visited[0][0] = true;

      while(!queue.isEmpty()){
        int[] cur = queue.poll();
        int x = cur[0];
        int y = cur[1];
        int dist = cur[2];

        for(int i=0;i<4;i++){
          int rx = x + dx[i];
          int ry = y + dy[i];

          if(rx == N-1 && ry == M-1){
            System.out.println(dist+1);
            return;
          }
          if(rx < 0 || rx >= N || ry < 0 || ry >= M) continue;
          if(visited[rx][ry]) continue;
          if(map[rx][ry] == 0) continue;

          queue.offer(new int[]{rx,ry,dist+1});
          visited[rx][ry] = true;
        }

      }
    }
}