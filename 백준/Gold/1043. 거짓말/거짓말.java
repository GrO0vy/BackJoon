import java.util.*;
import java.io.*;

public class Main{
    static List<Set<Integer>> adjList;
    static boolean[] know;
    
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        
        know = new boolean[N + 1];
        
        st = new StringTokenizer(br.readLine());
        int cntKnow = Integer.parseInt(st.nextToken());
        
        int[] knowPersons = new int[cntKnow]; 
        for(int i = 0; i < cntKnow; i++) knowPersons[i] = Integer.parseInt(st.nextToken());
        
        adjList = new ArrayList<>();
        for(int i = 0; i <= N; i++) adjList.add(new HashSet<>());
        
        List<int[]> partyList = new ArrayList<>();
        
        for(int i = 0; i < M; i++){
            st = new StringTokenizer(br.readLine());
            
            int cntPerson = Integer.parseInt(st.nextToken());
            
            int[] participant = new int[cntPerson];
            for(int j = 0; j < cntPerson; j++) participant[j] = Integer.parseInt(st.nextToken());
            
            partyList.add(participant);
            
            for(int j = 0; j < cntPerson; j++){
                int p1 = participant[j];
                for(int k = j + 1; k < cntPerson; k++){
                    int p2 = participant[k];
                    
                    adjList.get(p1).add(p2);
                    adjList.get(p2).add(p1);
                }
            }
        }
        
        for(int knowPerson: knowPersons) search(knowPerson);
       
        int answer = 0;
        for(int[] party: partyList){
            boolean canLie = true;
            
            for(int person: party) {
                if(know[person]){
                    canLie = false;
                    break;
                }
            }
            
            if(canLie) answer++;
        }
        
        System.out.println(answer);
    }
    
    static void search(int person){
        know[person] = true;
        
        for(int next: adjList.get(person)){
            if(!know[next]) search(next);
        }
    }
}