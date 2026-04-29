import java.util.*;

public class Q4 {

        public static double totalsum (List < ? extends Number > list){
            double sum = 0;
            for (Number n : list) {
                sum += n.doubleValue();
            }
            return sum;
        }

        public static <T extends Number & Comparable < ? super T >> void sortList (List < T > list) {
            Collections.sort(list);
        }

        public static <T extends Number & Comparable < ? super T >> T maxValue(List < T > list) {
            return Collections.max(list);
        }

        public static <T extends Number & Comparable < ? super T >> void process (List < T > list) {
            sortList(list);

            System.out.println("Sorted List: " + list);
            System.out.println("Sum: " + totalsum(list)); // now valid
            System.out.println("Max: " + maxValue(list));
        }
        public static void main (String[]args){

            List<Integer> intList = new ArrayList<>(Arrays.asList(5, 2, 9, 1));
            List<Double> doubleList = new ArrayList<>(Arrays.asList(3.5, 1.2, 7.8, 2.4));

            process(intList);
            process(doubleList);
        }
    }
