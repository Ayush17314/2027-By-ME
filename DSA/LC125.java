public class LC125 {
    public static boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            if (((int) s.charAt(i) >= 65 && (int) s.charAt(i) <= 90) || 
                ((int) s.charAt(i) >= 97 && (int) s.charAt(i) <= 122) ||
                ((int) s.charAt(i) >= 48 && (int) s.charAt(i) <= 57)) 
            {
                sb.append(Character.toLowerCase(s.charAt(i)));
            }
        }

        s= sb.toString();
        sb.reverse();
        String S1 = sb.toString();

        if (s.equals(S1))
            return true;

        return false;
    }

    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";

        System.out.println(isPalindrome(s));

    }
}
