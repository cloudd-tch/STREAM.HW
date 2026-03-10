import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class student {
    String studentName;
    int gpa;
    String group;
    public student(String studentName, String group, int gpa) {
        this.studentName = studentName;
        this.group = group;
        this.gpa = gpa;
    } public String getStudentName() {
        return studentName;
    } public int getGpa() {
        return gpa;
    } public String group() {
        return group;
    } public String toString() {
        return studentName + " " + gpa;
    }
}
public class Main {
    public static void main(String[] args) {
        //task 1
        List<Integer> nums = new ArrayList<>(Arrays.asList(2, 6, 7, 5, 1, 8));
        List<Integer> even = nums.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
        System.out.println(even);

        //task 2
        List<String> mushrooms = new ArrayList<>(Arrays.asList("fly agaric", "honey fungus", "puffball"));
        List<String> m = mushrooms.stream().map(j -> j.toUpperCase()).collect(Collectors.toList());
        System.out.println(m + " starts with 'p'");

        //task 3
        int r = mushrooms.stream()
                .filter(mushroom -> mushroom.startsWith("p"))
                .mapToInt(mushroom -> 1)
                .sum();
        System.out.println(r);

        //task 4
        List<Integer> d = nums.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println("in descending order: " + d);

        //task 5
        Integer min = nums.stream().min(Integer::compareTo).get();
        Integer max = nums.stream().max(Integer::compareTo).get();
        System.out.println("minimum number:  " + min);
        System.out.println("maximum number:  " + max);

        //task 6
        List<Integer> u = new ArrayList<>(nums);
        u.add(2);
        u.add(6);
        u.add(5);
        List<Integer> noDup = u.stream().distinct().toList();
        System.out.println("without duplicates: " + noDup);

        //task 7
        String coma = mushrooms.stream().collect(Collectors.joining(", "));
        System.out.println(coma);

        //task 8
        List<student> st = new ArrayList<>();
        st.add(new student("Dariia", "COMSE25", 89));
        st.add(new student("Ayana", "COMSE25", 96));
        st.add(new student("Aziret", "MATDAIS25", 98));
        st.add(new student("Sanzhar", "COMSEH25", 79));
        st.add(new student("Yrys", "COMSEH23", 75));
        st.add(new student("Grape", "COMSE25", 78));
        st.add(new student("Armin", "COMSE25", 99));
        List<student> group1 = st.stream().filter(s -> s.group().equals("COMSE25")).collect(Collectors.toList());
        List<student> group2 = st.stream().filter(s -> s.group().equals("COMSEH25")).collect(Collectors.toList());
        List<student> group3 = st.stream().filter(s -> s.group().equals("COMSEH23")).collect(Collectors.toList());
        List<student> group4 = st.stream().filter(s -> s.group().equals("MATDAIS25")).collect(Collectors.toList());
        System.out.println("COMSE25: " + group1);
        System.out.println("COMSEH25: " + group2);
        System.out.println("COMSEH23: " + group3);
        System.out.println("MATDAIS25: " + group4);

        //task 9
        double average = st.stream().mapToDouble(n -> n.getGpa()).average().orElse(0.00);
        System.out.println("average GPA: " + average);

        //task 10
        List<student> h = st.stream()
                .filter(s -> s.getGpa() > 87.5)
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("Top 3 GPA Students: " + h);

        //task 11
        long tt = st.stream().filter(s -> s.getGpa() > 87.5).count();
        System.out.println(tt + " students have GPA higher than 87.5 (3.5)");
    }
}