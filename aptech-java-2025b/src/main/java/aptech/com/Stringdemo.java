package aptech.com;

import java.util.Arrays;

public class Stringdemo {
    public static void main(String[] args) {
        String school_name = "Aptech PortHarcourt";
//        System.out.println(school_name.length());
//        System.out.println(school_name.charAt(school_name.length()-1));
//        String strCase = school_name.toUpperCase();
//        System.out.println(strCase);

        char c = school_name.charAt(2);
//        System.out.println(c);

        int t = school_name.indexOf('t');

//        System.out.println(t);

//        System.out.println(greet("Kemi".concat(" Uchenna\nMike \t\t \\Ade")));
//        System.out.println("I cannot\'s do with you");

//        String str =  new String("This is lovely");

        String name ="Zion";
        String username =  new String("zion");

//        System.out.println(name.equalsIgnoreCase(username));

//        System.out.println(name.substring(2, 4));

//        System.out.println(firstLetter("stephnie"));

        String[] allStudentName = getAllStudentName("Micheal,Stephine,Samuel,Elon");
//        System.out.println(Arrays.toString(allStudentName));
//        for(String all : allStudentName){
//            System.out.println(all);
//        }

//        conversion

        int price = 12556;
        String s = String.valueOf(price);
        System.out.println(s);
//        int i = Integer.parseInt(s);

        StringBuilder sb =  new StringBuilder("Love is wicked");
        sb.append(" Yoriyori");
//        System.out.println(sb);
//        System.out.println( sb.reverse());
//        System.out.println(reverseWord("Aptech is trying"));


        int[] mikes = countVowels_consonats("hello");
        System.out.println(Arrays.toString(mikes));



    }

    public static String greet(String name){
        return "Hello "+name.toUpperCase()+"!";
    }

    public static String firstLetter(String name){
       return name.substring(0, 1).toUpperCase()+name.substring(1);
    }

    public static String[] getAllStudentName(String names){
        String[] users = names.split(",");
        return users;
    }

    //reverse words in a sentences

    public static String reverseWord(String words){
        String[] s = words.split((" "));
        StringBuilder sb =  new StringBuilder();

        for(int i=s.length-1; i>=0;i--){
            sb.append(s[i]).append(" ");
        }
    return sb.toString().trim();

    }

    //count vowels and consonant in any given string
    //mike => [2,2]

    public static int[] countVowels_consonats(String str){
        String vowels = "aeiou";
        int vcount = 0;
        int cCount  = 0;

        for(int i=0; i<str.length(); i++){
            if(vowels.indexOf(str.charAt(i)) !=-1){
               vcount++;
            }else{
                cCount++;
            }
        }

        return new int[]{vcount, cCount};
    }




}
