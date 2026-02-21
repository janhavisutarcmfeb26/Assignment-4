public class LabPart4 {
    public static void main(String[] args) {
        // Q24: Reverse String
        String str = "hello";
        String rev = new StringBuilder(str).reverse().toString();

        // Q25: Vowels
        int vowels = 0;
        for (char c : str.toCharArray()) 
            if ("aeiou".indexOf(c) != -1) vowels++;

        // Q26: Palindrome
        boolean isPal = str.equals(rev);

        // Q27: String Literals (Same Object)
        String s1 = "hello", s2 = "hello";
        System.out.println(s1 == s2); // true

        // Q28: New Keyword (Different Objects)
        String n1 = new String("hello"), n2 = new String("hello");
        System.out.println(n1 == n2); // false
        System.out.println(n1.equals(n2)); // true

        // Q29: Concatenation
        String c1 = "hello", c2 = "world";
        String c3 = c1 + c2;
        System.out.println(c3 == "helloworld"); // false (new object created)

        // Q30: intern() Method
        String i1 = new String("hello");
        String i2 = i1.intern();
        String i3 = "hello";
        System.out.println(i2 == i3); // true
    }
}
