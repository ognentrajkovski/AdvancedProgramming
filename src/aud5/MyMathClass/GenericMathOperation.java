package aud5.MyMathClass;

import java.util.DoubleSummaryStatistics;
import java.util.List;

public class GenericMathOperation {

    public static String statistics(List<? extends Number> numbers){
//        DoubleSummaryStatistics doubleSummaryStatistics = new DoubleSummaryStatistics();
//        numbers.stream().forEach(i -> doubleSummaryStatistics.accept(i.doubleValue()));

        DoubleSummaryStatistics doubleSummaryStatistics =
                numbers.stream()
                .mapToDouble(Number::doubleValue)
                .summaryStatistics();

        double standardDeviation = 0;
        for (Number n : numbers)
            standardDeviation += (n.doubleValue() - doubleSummaryStatistics.
                    getAverage())
                    *(n.doubleValue() - doubleSummaryStatistics.
                    getAverage());

        double finalStandardDeviation = Math.sqrt(standardDeviation/numbers.size());

        return String.format("""
                        Min: %.2f
                        Max: %.2f
                        Average: %.2f
                        Standard Deviation %.2f
                        Count: %d
                        Sum: %.2f""",
                doubleSummaryStatistics.getMin(),
                doubleSummaryStatistics.getMax(),
                doubleSummaryStatistics.getAverage(),
                finalStandardDeviation,
                doubleSummaryStatistics.getCount(),
                doubleSummaryStatistics.getSum());

    }

    public static void main(String[] args) {

    }
}
