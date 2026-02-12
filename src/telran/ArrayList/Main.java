package telran.ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    static void main() {
        List<Integer> list = new ArrayList<>();
        System.out.println(list);
        Integer[] numbersArray = {-2,7,-3,6,8,4,160,17,2000,-2,0,-245};
        for(Integer number : numbersArray) {
            list.add(number);
        }
//        System.out.println(list);

        List<Integer> list1 = new ArrayList<>(Arrays.asList(numbersArray));
//        System.out.println(list1);
//list1.add(10000);
//System.out.println(list1);
        List<Integer> list2 = Arrays.asList(numbersArray);


//        list.add(10000);
//        System.out.println(list);
//        System.out.println(list1);
//        list2.add(10000);
        list2.set(0,10000);
        System.out.println(list2);
        System.out.println(Arrays.toString(numbersArray));
    }
}
