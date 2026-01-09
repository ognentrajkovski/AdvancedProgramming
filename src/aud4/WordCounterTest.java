package aud4;

import java.io.*;
import java.util.Scanner;
import java.util.function.Consumer;

class LineConsumer implements Consumer<String> {

    int lines = 0, words = 0, characters = 0;

    @Override
    public void accept(String s) {
        ++lines;
        words+=s.split("\\s+").length;
        characters += s.length();
    }

    @Override
    public String toString() {
        return String.format("Lines: %d, Words: %d, Characters: %d", lines, words, characters);
    }
}

class WordCounter {
    public static void count(InputStream is) {
        Scanner sc = new Scanner(is);
        int l = 0, w = 0, c = 0;
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            ++l;
            w += line.split("\\s+").length;
            c += line.length();
        }
        System.out.println(String.format("Lines: %d, Words: %d, Characters: %d", l, w, c));
    }

    public static void countWithStreams(InputStream is){
        BufferedReader br = new BufferedReader(new InputStreamReader(is));
        LineConsumer consumer = new LineConsumer();
        br.lines().forEach(consumer);
        System.out.println(consumer);
    }
}

public class WordCounterTest {
    public static void main(String[] args) {
        try {
            InputStream isFromFile = new FileInputStream(new File("desen click, copy path referance, content root"));
            //WordCounter.count(isFromFile);
            WordCounter.countWithStreams(isFromFile);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
