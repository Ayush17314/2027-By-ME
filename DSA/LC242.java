import java.util.Arrays;

public class LC242 {

    public  static boolean isAnagram(String s, String t){

        if(s.length()== t.length()){
            
            int arr1[]=new int[s.length()];
            int arr2[]=new int[t.length()];

            for(int i=0; i<s.length();i++){
                arr1[i]= (int)s.charAt(i);
                arr2[i]= (int)t.charAt(i);
            }

            Arrays.sort(arr1);
            Arrays.sort(arr2);

            for(int i=0; i<s.length();i++){
                if(arr1[i]!=arr2[i])
                    return false;
            }
            return true;

        }
        return false;
    }
    public static void main(String[] args) {
        // String s=  "anagram";
        // String t = "nagaram";

        String s = "rat";
        String t = "car";

        System.out.println(isAnagram(s, t));
    }
}
