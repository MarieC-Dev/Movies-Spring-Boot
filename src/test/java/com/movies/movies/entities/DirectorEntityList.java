package com.movies.movies.entities;

import java.util.Arrays;
import java.util.List;

public class DirectorEntityList {
    public static DirectorEntity ALICE_BIDON = new DirectorEntity(
            "Alice",
            "Bidon"
    );

    public static DirectorEntity BRUNO_FACTICE = new DirectorEntity(
            "Bruno",
            "Factice"
    );

    public static DirectorEntity CHLOE_EXEMPLE = new DirectorEntity(
            "Chloé",
            "Exemple"
    );

    public static List<DirectorEntity> ALL = Arrays.asList(ALICE_BIDON, BRUNO_FACTICE, CHLOE_EXEMPLE);
}
