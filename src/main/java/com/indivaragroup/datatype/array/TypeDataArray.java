package com.indivaragroup.datatype.array;

public class TypeDataArray {
    public void arrayDalamArray(){
        int[][] data = {
                {1, 2, 3},
                {4, 5, 6}
        };

        int nilai = data[1][2];

        int [][] matrix = new int [2][3];
        matrix[0][0] = 10;
        matrix [0][1] = 20;

        System.out.println("Nilai matrix[0][0] adalah: " + matrix[0][0]);
        System.out.println("Nilai matrix[0][1] adalah: " + matrix[0][1]);
    }
}
