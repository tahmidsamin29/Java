package Problem4;

public class Problem4_String_1 {
    public static void main(String[] args) {
    StringBuilder s = new StringBuilder("hello");
    StringBuilder s1 = new StringBuilder(s);
    int mid=(s.length()-1)/2;
    boolean palindrome = true;
        
    int lCounter = 0;
    for(int i=0; i<=mid; i++){
        char temp = s.charAt(i);
        if(s.charAt(i)!=s.charAt(s.length()-1-i)) palindrome = false;
        s.setCharAt(i, s.charAt(s.length()-1-i));
        s.setCharAt(s.length()-1-i, temp);
    }

    for(int i = 0; i<s.length()-1; i++){
        if(s.charAt(i) == 'l') lCounter++;
    }

    if(palindrome) System.out.println(s1 + " is a palindrome!");
    else System.out.println(s1 + " is not a palindrome!");

    System.out.println(s);
    System.out.println(lCounter);

    }

}
