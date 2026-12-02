import java.util.*;
import java.io.*;

public class Main{
    static final String SUCCESS = "YES";
    static final String FAIL = "NO";
    
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int L = Integer.parseInt(br.readLine());
      
        StringTokenizer st = new StringTokenizer(br.readLine());
        int range = Integer.parseInt(st.nextToken());
        int damage = Integer.parseInt(st.nextToken());
        int cntCammo = Integer.parseInt(br.readLine());
        
        int[] zombies = new int[L + 1];
        for(int i = 1; i <= L; i++) zombies[i] = Integer.parseInt(br.readLine());
        
        int[] cntUsedCammo = new int[L + 1];
        
        for(int i = 1; i <= L; i++){
            int start = Math.max(0, i - range);
            int end = i - 1;
            
            int maxDamage = 0;           
            if(i < range) maxDamage = damage * i;        
            else maxDamage = damage * range;
            
            maxDamage -= (cntUsedCammo[end] - cntUsedCammo[start]) * damage;
            cntUsedCammo[i] = cntUsedCammo[i - 1];
            
            if(zombies[i] > maxDamage){
                if(cntCammo <= 0){
                    System.out.println(FAIL);
                    return;
                }
                
                cntCammo--;
                cntUsedCammo[i] = cntUsedCammo[i - 1] + 1;
            }
        }
        
        System.out.println(SUCCESS);
    }
}