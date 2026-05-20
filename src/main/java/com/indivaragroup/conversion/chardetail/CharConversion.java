package com.indivaragroup.conversion.chardetail;

public class CharConversion {

    public void charKonversi() {
        char huruf = 'A';
        char angka = '7';
        char simbol = '#';
        char spasi = ' ';

        System.out.println("Huruf : " + huruf);
        System.out.println("Angka : " + angka);
        System.out.println("Simbol : " + simbol);
        System.out.println("Spasi : " + spasi);

        char newline = '\n';
        char tab = '\t';
        char quote = '\'';

        System.out.println("Escape sequence:");
        System.out.println("Baris 1" + newline + "Baris2");
        System.out.println("Kolom 1" + tab + "Kolom2");
        System.out.println("Tanda Kutip " + quote);

    }
}
