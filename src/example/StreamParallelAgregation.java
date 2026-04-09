package example;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamParallelAgregation {
    public void printAverageGradesForSubjects (final List<Student> students) {

        students.stream()
                .flatMap(student -> student.getGrades().entrySet().stream())
                .collect(
                        Collectors.groupingBy(
                                Map.Entry::getKey,
                                Collectors.summarizingInt(Map.Entry::getValue)
                        )
                )
                .forEach((subject, statistics)
                        -> System.out.printf("%s: %.2f%n", subject, statistics.getAverage())
        );
    }

}
