package ro.ulbs.proiectaresoftware.students;

import java.util.ArrayList;
import java.util.List;

public class Main {
}

 class Student{
    int numarMatricol;
    String prenume;
    String nume;
    String formatieDeStudiu;

     public Student(int numarMatricol, String prenume, String nume, String formatieDeStudiu) {
         this.numarMatricol = numarMatricol;
         this.prenume = prenume;
         this.nume = nume;
         this.formatieDeStudiu  = formatieDeStudiu;
     }

     public int getNumarMatricol() {
         return numarMatricol;
     }

     public String getPrenume() {
         return prenume;
     }

     public String getNume() {
         return nume;
     }

     public String getFormatieDeStudiu() {
         return formatieDeStudiu;
     }

     @Override
     public String toString() {
        /* return "Student{" +
                 "numarMatricol=" + numarMatricol +
                 ", prenume='" + prenume + '\'' +
                 ", nume='" + nume + '\'' +
                 ", formatieDeStudiu='" + formatieDeStudiu + '\'' +
                 '}';
         */
         return String.format("%d %10s %10s %5s", numarMatricol, prenume, nume, formatieDeStudiu);
     }
 }

 class Application{
    public static void main(String[] args){
        List<Student> listaStudenti = new ArrayList<>();
        listaStudenti.add(new Student(112, "Ioan", "Popa", "TI21/1"));
        listaStudenti.add(new Student(112, "Maria", "Oprea", "TI21/1"));
        listaStudenti.add(new Student(120, "Alis", "Popa", "TI21/2"));
        listaStudenti.add(new Student(122, "Mihai", "Vecerdea", "TI22/1"));
        listaStudenti.add(new Student(122, "Eugen", "Uritescu", "TI22/2"));

        System.out.println("Lista de studenți:");
        for (Student s : listaStudenti) {
            System.out.println(s);
        }

        Student cautat1 = new Student(120, "Alis", "Popa", "TI21/2");
        System.out.println("Studentul Alis Popa prezent? " + existaStudent(listaStudenti, cautat1));

        Student cautat2 = new Student(112, "Maria", "Popa", "TI21/1");
        System.out.println("Studentul Maria Popa prezent? " + existaStudent(listaStudenti, cautat2));
    }

     public static boolean existaStudent(List<Student> lista, Student deCautat) {
         for (Student s : lista) {
             if (s.getPrenume().equals(deCautat.getPrenume()) &&
                     s.getNume().equals(deCautat.getNume()) &&
                     s.getFormatieDeStudiu().equals(deCautat.getFormatieDeStudiu())) {
                 return true;
             }
         }
         return false;
     }
 }


