import java.util.HashMap;

public class FirstUniqueChar {

    public static int firstUniqueChar(String s){
        HashMap<Character,Integer> count = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            count.put(c, 1+ count.getOrDefault(c,0));
        }

        for(int i = 0; i< s.length();i++) {
            char c = s.charAt(i);
            if(count.get(c) == 1) {
                return i;
            }
        }


        return  -1;
    } 
    
    public static void main(String[] args) {
        String s = "leetcode";
        System.out.println(firstUniqueChar(s));
    }
}
