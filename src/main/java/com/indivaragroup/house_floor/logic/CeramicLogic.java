package com.indivaragroup.house_floor.logic;

import com.indivaragroup.house_floor.dto.CeramicDto;

public class CeramicLogic {
    public  void showCeramic(CeramicDto ceramicDTO) {

        System.out.println(ceramicDTO.getNamaCeramic());
        System.out.println(ceramicDTO.getTypeCeramic());

        if (ceramicDTO.getNamaCeramic().equals("MARMER")) {

            System.out.println("Ini marmer");

        } else {

            System.out.println("ini bukan marmer men");
        }
    }
}
