package ru.aston.hometask;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Getter
@NoArgsConstructor
@EqualsAndHashCode
public class Student implements Serializable {
    private String studentName;
    private List<Book> bookList;

    public Student(String name, List<Book> bookList) {
        this.studentName = name;
        this.bookList = bookList;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + studentName + '\'' +
                ", bookList=" + bookList +
                '}';
    }
}
