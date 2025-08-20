import java.util.ArrayList;
 
import java.util.List;

public class PhoneNumberCombination {
    public static void main(String[] args) {
        String digits="23";
        List <String> result=new ArrayList<>();
        backtrack(result,new StringBuilder(),digits,0);
        System.out.println(result.toString());
    }

public static String[] keypad = {
    "",    "",    "abc", "def",
    "ghi", "jkl", "mno", "pqrs",
    "tuv", "wxyz"
};

    private static void backtrack(List<String> result,StringBuilder sb,String digits,int index){
        if(index==digits.length()){
            result.add(sb.toString());
            return;
        }


         String letters=keypad[digits.charAt(index)-'0'];
    for(char c: letters.toCharArray()){
        sb.append(c);
        backtrack(result, sb, digits, index+1);
        sb.deleteCharAt(sb.length()-1);
    }
    }

   
}
