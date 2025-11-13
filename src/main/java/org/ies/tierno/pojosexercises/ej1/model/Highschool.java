package org.ies.tierno.pojosexercises.ej1.model;

import java.util.Arrays;
import java.util.Objects;

public class Highschool {
    private String hsName;
    private Student[] studentsArray;

    public Highschool(String hsName, Student[] studentsArray){
        this.hsName = hsName;
        this.studentsArray = studentsArray;
    }

    public String getHsName() {
        return hsName;
    }

    public void setHsName(String hsName) {
        this.hsName = hsName;
    }

    public Student[] getStudentsArray() {
        return studentsArray;
    }

    public void setStudentsArray(Student[] studentsArray) {
        this.studentsArray = studentsArray;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Highschool that = (Highschool) o;
        return Objects.equals(hsName, that.hsName) && Objects.deepEquals(studentsArray, that.studentsArray);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hsName, Arrays.hashCode(studentsArray));
    }

    @Override
    public String toString() {
        return "Highschool{" +
                "hsName='" + hsName + '\'' +
                ", studentsArray=" + Arrays.toString(studentsArray) +
                '}';
    }

    public void printHs(){
        System.out.println("Mi instituto se llama " + hsName + " y hay " + studentsArray + " estudiantes.");
    }
}
