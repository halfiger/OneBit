package stream_api.unit1.p2;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main3 {

    public List<String> practice1 (List <String> sentences) {
        return sentences.stream()
                .flatMap(s-> Arrays.stream(s.split("\\s+")))
                .map(String::toLowerCase)
                .distinct()
                .toList();
    }

    public int practice2 (int [][] array) {
        return Arrays.stream(array)
                .flatMapToInt(Arrays::stream)
                .filter(x->x%2==0)
                .min()
                .orElse(-1);
    }

    public List <Integer> practice3 (List<List<Integer>> list) {
        return list.stream()
                .flatMap(Collection::stream)
                .filter(a->a>0)
                .sorted()
                .toList();
    }

    public List <String> practice4 (List<String> emails) {
        return emails.stream()
                .map(str->str.substring(0,str.indexOf('@')))
                .sorted(Comparator.comparing(String::length))
                .toList();
    }

    public List <String> practice5 (String str) {
        return str.chars().distinct()
                .mapToObj(c->String.valueOf((char)c))
                .toList();
    }

    public List <String> practice6 (String s) {
        return s.chars()
                .filter(Character::isUpperCase)
                .mapToObj(c->String.valueOf((char)c))
                .toList();
    }

    public List <Integer> practice7 (String s) {
        return s.chars()
                .map(c->c+'a'+1)
                .boxed()
                .toList();
    }

    public List <Character> practice8 (String s) {
        return s.chars()
                .filter(Character::isAlphabetic)
                .mapToObj(c->(char)c)
                .sorted(Comparator.reverseOrder())
                .toList();

    }

    public String practice9 (List <String> list) {
        return list.stream()
                .max(Comparator.comparingInt(w->w.chars().sum()))
                .orElse("");
    }

    public Map<Character, Long> practice10 (String s) {
        return s.chars()
                .filter(Character::isLetter)
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }



}
