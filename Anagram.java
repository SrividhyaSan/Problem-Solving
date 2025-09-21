package StudyOpedia;

public class Anagram {
    public static void main(String[] args) {
//        String s ="anagram";
//        String t="nagaram";
        String s="ratC";
        String t=   "Cart";
        System.out.println(isAnagram(s,t));
//        System.out.println(isAnagram(sc.nextLine(),sc.nextLine()));
    }
    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int c[]=new int[52];
//        boolean seen[]=new boolean[52];
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>96)  c[s.charAt(i)-'a']+=1;
            else  c[s.charAt(i)-'A'+25]+=1;
            if(t.charAt(i)>96)    c[t.charAt(i)-'a']-=1;
            else  c[t.charAt(i)-'A'+25]-=1;
        }
        for(int n:c){
            if(n!=0) return false;
        }
        return true;
    }
}
