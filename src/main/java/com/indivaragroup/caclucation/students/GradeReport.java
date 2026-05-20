package com.indivaragroup.caclucation.students;

public class GradeReport {

    public void prosesPenilaian() {

        String[] listName = {
                "EDI",
                "VERRY",
                "FINO",
                "ANIS",
                "BUDI",
                "SITI",
                "AGUS",
                "DEWI",
                "JOKO",
                "REZA",
                "PUTRA",
                "NINA",
                "BAYU",
                "TARI",
                "DIMAS",
                "RINA",
                "HADI"};

        int[] listNilai = {
                100, 85, 92, 75, 60, 95, 88, 70,
                65, 100, 78, 91, 50, 82, 98, 73, 100
        };

        System.out.println("=== SISTEM PENILAIAN " + listName.length + " MURID ===");

        for (int i = 0; i < listName.length; i++) {

            String nama = listName[i];
            int nilai = listNilai[i];

            String predikat;


            if (nilai >= 100) {
                predikat = "JAGO BANGET";
            } else if (nilai >= 90) {
                predikat = "BELUM JAGO BANGET TAPI JAGO AJA";
            } else if (nilai >= 70) {
                predikat = "B AJA (BIASA AJA)";
            } else {
                predikat = "PERLU BELAJAR LAGI";
            }


            System.out.println(nama + " mendapatkan predikat: " + predikat);

        }

        System.out.println("Semua nilai murid telah selesai direkap!");
    }
}