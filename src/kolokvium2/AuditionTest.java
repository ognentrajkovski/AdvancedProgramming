package kolokvium2;

import java.util.*;
import java.util.stream.Collectors;

class Participant{
    String city;
    String code;
    String name;
    int age;

    public Participant(String city, String code, String name, int age) {
        this.city = city;
        this.code = code;
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCity() {
        return city;
    }

    public String getCode() {
        return code;
    }

    @Override
    public String toString() {
        return String.format("%s %s %d", code, name, age);
    }
}
class Audition{
    Map<String , Set<String>> containedCityCodes;
    List<Participant> participants;

    public Audition() {
        containedCityCodes = new HashMap<>();
        participants = new ArrayList<>();
    }

    void addParticpant(String city, String code, String name, int age){
        Set<String> cityCodes = containedCityCodes.getOrDefault(city, new HashSet<>());

        if(!cityCodes.contains(code)){
            Participant participant = new Participant(city, code, name, age);
            participants.add(participant);
            cityCodes.add(code);
            containedCityCodes.put(city, cityCodes);
        }
    }

    public void listByCity(String city) {
        Comparator<Participant> comparator = Comparator.comparing(Participant::getName)
                .thenComparing(Participant::getAge);

        participants.stream()
                .sorted(comparator)
                .forEach(System.out::println);
    }
}

public class AuditionTest {
    public static void main(String[] args) {
        Audition audition = new Audition();
        List<String> cities = new ArrayList<String>();
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(";");
            if (parts.length > 1) {
                audition.addParticpant(parts[0], parts[1], parts[2],
                        Integer.parseInt(parts[3]));
            } else {
                cities.add(line);
            }
        }
        for (String city : cities) {
            System.out.printf("+++++ %s +++++\n", city);
            audition.listByCity(city);
        }
        scanner.close();
    }
}