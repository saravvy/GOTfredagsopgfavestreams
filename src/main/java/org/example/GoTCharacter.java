package org.example;

import java.time.LocalDate;

enum House { STARK, LANNISTER, TARGARYEN, TULLY, MORMONT, WILDLING, NONE }
enum Role { KING, QUEEN, LORD, LADY, COMMANDER, ADVISOR, WARRIOR, ASSASSIN, MAESTER, SMUGGLER, PRIESTESS,DINMOR }
enum Allegiance { NORTH, CROWN, DAENERYS, FREEFOLK, FAITH, NIGHT_WATCH, NONE }

public record GoTCharacter(
        String name,
        House house,
        Role role,
        Allegiance allegiance,
        LocalDate born,
        boolean alive,
        int seasonsAppeared,
        int killCount,
        double notoriety // 0-10, hvor berømt/berygtet de er
) {}