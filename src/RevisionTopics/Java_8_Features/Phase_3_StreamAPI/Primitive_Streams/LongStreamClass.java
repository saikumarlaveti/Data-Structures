package RevisionTopics.Java_8_Features.Phase_3_StreamAPI.Primitive_Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LongSummaryStatistics;
import java.util.stream.LongStream;

public class LongStreamClass {
    public static void main(String[] args) {
        System.out.println("Q6. Find the maximum and minimum");
        long[] numbers = {500L, 100L, 900L, 300L, 700L};
        long minimum = Arrays.stream(numbers).min().orElse(0L);
        long maximum = Arrays.stream(numbers).max().orElse(0L);
        System.out.println("Minimum "+minimum);
        System.out.println("Maximum "+ maximum);

        System.out.println("Q7. Find the average - Generate numbers from 1 to 100 and calculate the average using average().");
        double average = LongStream.rangeClosed(1,100).average().orElse(0.0);
        System.out.println("Average " + average);

        System.out.println("Q8. Find the first matching number - Generate numbers from 1 to 1,000 and find the first number that:\n" +
                "- Is greater than 100.\n" +  "Is divisible by both 9 and 11.");
         long result8 = LongStream.rangeClosed(1,1000).filter(n->n%9==0).filter(m->m%11==0).filter(s->s>100).findFirst().orElse(0L);
        System.out.println(result8);

        System.out.println("Q9.Calculate the factorial of 10 using LongStream and reduce().");
        long result9 = LongStream.rangeClosed(1,10).reduce(1,(a,b)->a*b);
        System.out.println(result9);

        System.out.println("Q10. Use summaryStatistics()");
        long[] numbers10 = {1000L, 2000L, 3000L, 4000L, 5000L};
        LongSummaryStatistics result10 = Arrays.stream(numbers10).summaryStatistics();
        System.out.println("Count :" + result10.getCount());
        System.out.println("Sum :" + result10.getSum());
        System.out.println("Minimum :" + result10.getMin());
        System.out.println("Maximum : " + result10.getMax());
        System.out.println("Average : " + result10.getAverage());

        System.out.println("Q11. Second-highest distinct number");
        long[] numbers11 = {100L, 500L, 300L, 500L, 200L, 400L};
        long result11  = LongStream.of(numbers11).boxed().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(0L);
        System.out.println(result11);

        System.out.println("Q12. Generate numbers from 1 to 100, filter even numbers, square them, and calculate their sum.");
        long result12 = LongStream.rangeClosed(1,100).filter(n->n%2==0).map(m->m*m).sum();
        System.out.println(result12);

        System.out.println("Q13.Generate numbers from 1 to 10,000. Find the first number greater than 500 that is divisible by both 13 and 17.");
        long result13 = LongStream.rangeClosed(1,10000).filter(n->n>500).filter(m->m%13==0).filter(p->p%17==0).findFirst().orElse(0L);
        System.out.println(result13);





    }
}
