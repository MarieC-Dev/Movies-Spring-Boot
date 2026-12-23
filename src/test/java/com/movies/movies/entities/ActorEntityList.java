package com.movies.movies.entities;

import java.util.Arrays;
import java.util.List;

public class ActorEntityList {
    public static ActorEntity DAVID_TEST = new ActorEntity(
            "David", "Test"
    );

    public static ActorEntity EMMA_DUPONT = new ActorEntity(
            "Emma", "Dupont"
    );

    public static ActorEntity FARID_MARTIN = new ActorEntity(
            "Farid", "Martin"
    );

    public static ActorEntity GINA_DURAND = new ActorEntity(
            "Gina", "Durand"
    );

    public static ActorEntity HUGO_PETIT = new ActorEntity(
            "Hugo", "Petit"
    );

    public static ActorEntity INES_MOREAU = new ActorEntity(
            "Inès", "Moreau"
    );

    public static List<ActorEntity> ALL = Arrays.asList(DAVID_TEST, EMMA_DUPONT, FARID_MARTIN, GINA_DURAND, HUGO_PETIT, INES_MOREAU);
}
