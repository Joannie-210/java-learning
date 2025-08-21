package aptech.com;

import org.w3c.dom.ls.LSOutput;

import java.util.Arrays;

public class ArrayDemo {
    public static void main(String[] args) {
        int[] numbers = {20,34,19,90,67};
//        System.out.println(numbers[0]);
//        System.out.println(Arrays.toString(numbers));

        int length = numbers.length;
//        System.out.println(length);

        int last_number = numbers[numbers.length - 1];
//        System.out.println(last_number);

         numbers[length - 1]=200;
//        System.out.println(numbers[length-1]);


//        for(int i=0; i<numbers.length; i++){
//            System.out.println(numbers[i]);
//        }
//
//        for(int number : numbers){
//            System.out.println(number);
//        }

        String[] names = new String[3];
        names[0] = "Adebayo";
        names[1] = "Michael";
        names[2] = "Korede";
//        System.out.println(names[200]);

        int[] nums = {1,2,3,4,5,6,7,8,9,10};
//        System.out.println(ArrayDemo.sumElement(nums));
//        System.out.println(Arrays.toString(ArrayDemo.evenOnly(nums)));
//        int even = counterEven(nums);
//        System.out.println(even);

        int[] evened = evenOnly(nums);
        System.out.println(Arrays.toString(evened));



    }

//    find sum of array element

    public static int sumElement(int[] numbers){
        int sum  = 0;
        for(int number : numbers){
            sum +=number;
        }
      return sum;
    }

    public  static  int[] filterAge(int[] ages, int choice){

        for(int i=0; i<ages.length; i++){
            if(ages[i] >= choice){
                return new int[] {ages[i]};
            }
        }
        return new int[] {};
    }

//    display only even numbers

    public static int[] evenOnly(int[] numbers){

        int count = counterEven(numbers);

        int no = 0;

        int[] newValues = new int[count];
        for(int i=0; i<numbers.length; i++){
            if(numbers[i] % 2 == 0){
                newValues[no] = numbers[i];
                no++;
            }

        }

       return newValues;

    }
    public static int counterEven(int[] numbers){
        int count =0;
     for(int i=0; i<numbers.length; i++) {
         if (numbers[i] % 2 == 0) {
             count++;
         }
     }
     return count;
    }

}
