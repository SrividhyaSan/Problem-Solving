package StudyOpedia;

public class NumToWords {
    public static void main(String[] args) {
            int a=9900;
            String s=String.valueOf(a) ;

            StringBuilder ans =new StringBuilder();
            String wrd[]= {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
                    "ten", "eleven", "twel", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"},
                    wrd2[]={"twenty","thirty","fourty","fifty","sixty","seventy","eighty","ninety"} ;
//        System.out.println(s.charAt(0));
//        System.out.println(wrd[s.charAt(0)]);

        if(s.length()==1 ){
                System.out.println(wrd[a]);
            }
            else if(s.length()==2){
                System.out.println(twodigit(wrd,wrd2,a));
            }
            else if(s.length()==3){
                System.out.println(threedigit(wrd,wrd2,s,a));
            }
            else if(s.length()==4){
                System.out.println(fourdigit(wrd,wrd2,s,a));
        }
        }

    private static StringBuilder fourdigit(String[] wrd, String[] wrd2, String s,int a) {
        StringBuilder ans=new StringBuilder();
        int b=Integer.parseInt (s.charAt(1)+""+s.charAt(2)+s.charAt(3));
        int c=Integer.parseInt (s.charAt(0)+"");
        ans.append(wrd[c]+" "+"Thoushand ");
        if(a%1000!=0){
            if((String.valueOf(b).length()==3))
              ans.append(threedigit(wrd,wrd2,s,b));
            else
                ans.append(twodigit(wrd,wrd2,b));
        }
        return ans;
    }

    private static StringBuilder threedigit(String []wrd,String []wrd2,String s,int a) {
        StringBuilder ans=new StringBuilder();
        int b=Integer.parseInt (s.charAt(1)+""+s.charAt(2));
        int c=Integer.parseInt (s.charAt(0)+"");
        ans.append(wrd[c]+" Hundred");
        if(a%100!=0){
            ans.append(" and " + twodigit(wrd, wrd2, b));
        }
            return ans;
        }

        public static StringBuilder twodigit(String []wrd,String []wrd2,int a){
            StringBuilder ans=new StringBuilder();
            if(a<20){
                return ans.append (wrd[a]);
            }
            else {
                 ans.append(wrd2[a/10-2]);
                if( a%10!=0)
                    ans.append(wrd2[a/10-2]+" "+ wrd[a%10]);
                return ans;

            }
        }
    }
