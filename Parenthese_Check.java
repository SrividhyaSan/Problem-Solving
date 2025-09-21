import java.util.Stack;

public class Parenthese_Check
{
    public static void main(String agrs[]){
        String x,b,s="[{}()]"; //[{}()] ([{]})
        Stack<String> st =new Stack<>();
        boolean f=true;
        for(int i=0;i<s.length();i++){
            x=String.valueOf(s.charAt(i));
            if(x.equals("]")&& !st.isEmpty()){
                b=st.pop();
                if(!b.equals("[")){
                    f=false;
                    break;
                }
            }
            else if(x.equals("}")&& !st.isEmpty()){
                b=st.pop();
                System.out.println("b before: "+b);

                if(!b.equals("{")){
                    System.out.println("b afetr: "+b);

                    f=false;
                    break;
                }
            }
            else if(x.equals(")")&& !st.isEmpty()){
                b=st.pop();
                if(!b.equals("(")){
                    f=false;
                    break;
                }
            }
            else if(x.equals("[")||x.equals("{")||x.equals("("))
            {                    System.out.println("push: "+x);

                st.push(x);}
        }
        System.out.println("stack:"+st);
        if(f==true)
            System.out.println("parentheses is valid :"+f);
        else System.out.println("parentheses is invalid: "+f);
    }
}
