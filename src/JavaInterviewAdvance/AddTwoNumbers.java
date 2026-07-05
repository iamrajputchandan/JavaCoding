package JavaInterviewAdvance;

import java.util.*;

public class AddTwoNumbers {

    public static List<Integer> add(List<Integer> l1, List<Integer> l2) {

        List<Integer> result = new ArrayList<>();

        int i = 0;
        int carry = 0;

        while (i < l1.size() || i < l2.size() || carry != 0) {

            int sum = carry;

            if (i < l1.size()) {
                sum += l1.get(i);
            }

            if (i < l2.size()) {
                sum += l2.get(i);
            }

            result.add(sum % 10);
            carry = sum / 10;

            i++;
        }

        return result;
    }

    public static void main(String[] args) {

        List<Integer> l1 = Arrays.asList(2, 4, 3, 8);
        List<Integer> l2 = Arrays.asList(5, 6, 4);

        List<Integer> result = add(l1, l2);

        System.out.println(result);
    }
}