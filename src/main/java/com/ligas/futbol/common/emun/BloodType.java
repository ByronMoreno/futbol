package com.ligas.futbol.common.emun;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum BloodType {
    O_NEGATIVE("O-"),
    O_POSITIVE("O+"),
    A_NEGATIVE("A-"),
    A_POSITIVE("A+"),
    B_NEGATIVE("B-"),
    B_POSITIVE("B+"),
    AB_NEGATIVE("AB-"),
    AB_POSITIVE("AB+");

    private final String label;

    /// Constructor
    private BloodType(String label) {
        this.label = label;
    }

    /// Metodo get
    public String getLabel() {
        return label;
    }

    /// Metodo
    @Override
    /// System.out.println(BloodType.O_NEGATIVE);
    /// 👉 Imprima: O-
    public String toString() {
        return label;
    }
    public static List<String> getAllLabels(){
        return Arrays.stream(BloodType.values())
                .map(BloodType::getLabel)
                .collect(Collectors.toList());
    }
}
