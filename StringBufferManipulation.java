public class StringBufferManipulation {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("pineapple");
        System.out.println(sb); 
        
        sb.append(" pen");
        System.out.println(sb);

        sb.insert(9, " apple");
        System.out.println(sb); 
        
        sb.delete(0, 10);
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);

        sb.replace(0, 9, "pineapple");
        System.out.println(sb);

        int capacity = sb.capacity();
        System.out.println("Capacity: " + capacity);

        if (sb.length() >= 5) {
            String subStr = sb.substring(0, 4);
            System.out.println(subStr);
        } else {
            System.out.println("characters not enough.");
        }

        sb.ensureCapacity(26);
        System.out.println("New capacity: " + sb.capacity());

        sb.replace(2, 4, "HI");
        System.out.println(sb);

        char ch = sb.charAt(5);
        System.out.println("Character at index 5: " + ch);

        String str=sb.toString().replace("p","Hello");
        System.out.println(str);
        System.out.println(str.indexOf("Hello"));
        System.out.println(str.equalsIgnoreCase("Pineapple"));
        System.out.println(str+"pi");
        System.out.println(str.toLowerCase());
        System.out.println(str.toUpperCase());
    }
}
