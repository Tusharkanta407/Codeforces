import java.util.HashMap;
import java.util.Scanner;

public class twoGram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        String s=sc.nextLine();
            String temp=""; int maxfreq=Integer.MIN_VALUE;
         HashMap<String,Integer> mp=new HashMap<>();
          String ans="";
         for(int i=0;i<=n-2;i++){
            temp=s.substring(i, i+2);
            if(mp.containsKey(temp)){
                mp.put(temp, mp.get(temp)+1);
                if(maxfreq<mp.get(temp)){
                    ans=temp;
                }
                maxfreq=Math.max(maxfreq, mp.get(temp));
                
            }
            else{
                mp.put(temp, 1);
                maxfreq=Math.max(maxfreq, mp.get(temp));
                if(ans.length()==0){
                    ans=temp;
                }
            }
         }
         System.out.println(ans);

    }
    
}
