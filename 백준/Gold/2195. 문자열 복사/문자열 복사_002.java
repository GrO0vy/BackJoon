import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String S = br.readLine();
        String P = br.readLine();
        
        int answer = 0;
        int start = 0;
        
        for(int end = 0; end < P.length(); end++){
            if(S.indexOf(P.substring(start, end + 1)) != -1) continue;
            
            start = end;
            answer++;
        }
        
        System.out.println(answer + 1);
    }
}