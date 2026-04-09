package example;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamParallelAgregation {

    public void printAverageGradesForSubjects (final List<Student> students) {
        students.parallelStream()
                .flatMap(student -> student.getGrades().entrySet().stream())
                .collect(
                        Collectors.groupingByConcurrent(
                                Map.Entry::getKey,
                                Collectors.averagingInt(Map.Entry::getValue)
                        )
                )
                .forEach((subject, averageGrade)
                        -> System.out.printf("%-10s: %.2f%n", subject, averageGrade)
        );
    }

}
