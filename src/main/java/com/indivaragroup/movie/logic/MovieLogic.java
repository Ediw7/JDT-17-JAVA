package com.indivaragroup.movie.logic;
import com.indivaragroup.movie.dto.DataListDto;

import java.time.LocalDate;
import java.util.ArrayList;

public class MovieLogic {
    public void filterKodeAktorRemu() {
        ArrayList<DataListDto> remuList = new ArrayList<>();


        remuList.add(new DataListDto("START-4124", LocalDate.of(2025, 5, 4)));
        remuList.add(new DataListDto("START-4125", LocalDate.of(2026, 2, 10)));
        remuList.add(new DataListDto("START-4126", LocalDate.of(2024, 11, 20)));
        remuList.add(new DataListDto("START-4127", LocalDate.of(2026, 8, 15)));


        ArrayList<DataListDto> listGaKeUpdate = new ArrayList<>();


        for (DataListDto data : remuList) {


            if (data.getReleaseDate().getYear() < 2026) {
                listGaKeUpdate.add(data);
            }

        }


        System.out.println("=== DAFTAR KODE YANG UDAH GA KE-UPDATE (< 2026) ===");
        for (DataListDto usang : listGaKeUpdate) {
            System.out.println("Kode: " + usang.getReleaseCode() + " | Tanggal Rilis: " + usang.getReleaseDate());
        }
    }
}