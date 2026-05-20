package com.indivaragroup.caclucation.identity;

public class Registration {
    public void prosesKtp() {
        int uang = 10000;
        boolean harusBuatKtp = false;
        int biayaKtp = 5000;

        System.out.println("Uang awal saya: Rp" + uang);

        if (uang == 10000) {
            harusBuatKtp = true;
            System.out.println("Kondisi Terpenuhi: Saya harus buat KTP.");

            if (harusBuatKtp) {
                uang = uang - biayaKtp;
                System.out.println("Membayar biaya KTP sebesar: Rp" + biayaKtp);
            }
        } else {
            harusBuatKtp = false;
            System.out.println("Kondisi Tidak Terpenuhi: Tidak perlu buat KTP.");
        }

        System.out.println("Sisa uang saya sekarang: Rp" + uang);
    }
}
