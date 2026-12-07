import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String S = br.readLine();
        String P = br.readLine();
        
        Set<String> combi = new HashSet<>();
        for(int i = 0; i <= S.length(); i++){
            for(int j = i + 1; j <= S.length(); j++){
                combi.add(S.substring(i, j));    
            }
        }
        
        int answer = 0;
        int left = 0;
        int right = 1;
        
        while(left < P.length()){
            while(right <= P.length() && combi.contains(P.substring(left, right))){
                right++;    
            }
            
            answer++;
            left = right - 1;
        }
        
        System.out.println(answer);
    }
}