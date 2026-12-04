package stream_api.unit1.p2;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main2 {

    public List<String> practice1 (List <String> sentences) {
        return sentences.stream()
                .flatMap(s-> Arrays
                        .stream(s.split("\\s+")))
                .map(String::toLowerCase)
                .distinct()
                .toList();
    }

    public int practice2 (int [][] array) {
        return Arrays.stream(array)
                .flatMapToInt(Arrays::stream)
                .filter(a->a%2==0)
                .min()
                .orElse(-1);
    }

    public List <Integer> practice3 (List <List <Integer>> lists) {
        return lists.stream()
                .flatMap(Collection::stream)
                .filter(i->i>0)
                .sorted()
                .toList();
    }

    public List <String> practice4 (List <String> emails) {
        return emails.stream()
                .map(str->str.substring(0, str.indexOf('@')))
                .sorted(Comparator.comparing(String::length))
                .toList();
    }

    public List<String> practice5 (String s) {
        return s.chars().distinct()
                .mapToObj(c->String.valueOf((char)c))
                .toList();
    }

    public List <Integer> practice6 (String s) {
        return s.chars().map(c->c-'a'+1)
                .boxed()
                .toList();
    }

    public List <Character> practice7 (String s) {
        return s.chars()
                .filter(Character::isAlphabetic)
                .mapToObj(c->(char)c)
                .sorted(Comparator.reverseOrder())
                .toList();
    }

    public String practice8 (List<String> list) {
        return list.stream()
                .max(Comparator.comparingInt(w->w.chars().sum()))
                .orElse("");
    }

    public Map<Character, Long> practice9 (String s) {
        return s.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

}
