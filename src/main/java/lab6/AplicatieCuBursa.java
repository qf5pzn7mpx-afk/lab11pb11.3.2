package lab6;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AplicatieCuBursa {

    public static void main(String[] args) {
        AplicatieCuBursa instanta = new AplicatieCuBursa();
        List<StudentBursier> lista = instanta.genereaza();

        System.out.println("--- Lista initiala ---");
        for (StudentBursier student : lista) {
            System.out.println(student);
        }

        System.out.println("\n--- Lista sortata ---");
        List<StudentBursier> sortata = instanta.sorteaza(lista);
        for (StudentBursier student : sortata) {
            System.out.println(student);
        }
    }

    public List<StudentBursier> genereaza() {
        List<StudentBursier> lista = new ArrayList<>();
        // Am corectat mica eroare de scriere (typo) din documentul de laborator
        lista.add(new StudentBursier(1025, "Andrei", "Popa", "ISM141/2", 8.70, 725.50));
        lista.add(new StudentBursier(1024, "Ioan", "Mihalcea", "ISM141/1", 9.80, 801.10));
        lista.add(new StudentBursier(1029, "Bianca", "Popescu", "TI131/1", 9.10, 780.80));
        lista.add(new StudentBursier(1026, "Anamaria", "Prodan", "TI131/1", 8.90, 745.50));
        lista.add(new StudentBursier(1030, "Ana", "Popescu", "TI131/1", 9.10, 100.00));

        return lista;
    }

    public List<StudentBursier> sorteaza(List<StudentBursier> lst) {
        // Implementam logica de sortare ceruta:
        // formatie -> nume -> prenume -> nota -> bursa
        lst.sort(new Comparator<StudentBursier>() {
            @Override
            public int compare(StudentBursier s1, StudentBursier s2) {
                int formatieCmp = s1.getFormatieDeStudiu().compareTo(s2.getFormatieDeStudiu());
                if (formatieCmp != 0) return formatieCmp;

                int numeCmp = s1.getNume().compareTo(s2.getNume());
                if (numeCmp != 0) return numeCmp;

                int prenumeCmp = s1.getPrenume().compareTo(s2.getPrenume());
                if (prenumeCmp != 0) return prenumeCmp;

                int notaCmp = Double.compare(s1.getNota(), s2.getNota());
                if (notaCmp != 0) return notaCmp;

                return Double.compare(s1.getCuantumBursa(), s2.getCuantumBursa());
            }
        });

        return lst;
    }
}
