package ru.aston.hometask;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;


public class Main {
    private static final File FILE = new File("src/student.json");

    public static void main(String[] args) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        List<Student> studentList = objectMapper.readValue(FILE, new TypeReference<>() {
        });

        studentList.stream()
                .peek(student -> System.out.println(student.getStudentName()))
                .peek(Student::getBookList)
                .flatMap(student -> student.getBookList().stream())
                .peek(Book::getBookTitle)
                .sorted(Comparator.comparingInt(Book::getPages))
                .filter(book -> book.getPublicationYear() > 2000)
                .distinct()
                .limit(3)
                .map(Book::getPublicationYear)
                .findFirst()
                .ifPresentOrElse(System.out::println
                        , () -> System.out.println("A book with this title has not been find"));
    }
}

