package ro.ulbs.proiectaresoftware.students;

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
    public static void main(){
        Student s1=new Student(112, "Ioan", "Popa", "TI21/1");
        Student s2=new Student(112, "Maria", "Oprea", "TI21/1");
        Student s3=new Student(120, "Alis", "Popa", "TI21/2");
        Student s4=new Student(122, "Mihai", "Vecerdea", "TI22/1");
        Student s5=new Student(122, "Eugen", "Uritescu", "TI22/2");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);
    }
 }
