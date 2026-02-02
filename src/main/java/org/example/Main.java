package org.example;
import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import static java.time.LocalDate.of;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {


        List<GoTCharacter> characters = List.of(
                new GoTCharacter("Jon Snow",       House.STARK,     Role.COMMANDER, Allegiance.NORTH,       of(283,12,3),  true, 8, 45, 9.3),
                new GoTCharacter("Arya Stark",     House.STARK,     Role.ASSASSIN,  Allegiance.NORTH,       of(289,3,29),  true, 8, 65, 9.1),
                new GoTCharacter("Sansa Stark",    House.STARK,     Role.LADY,      Allegiance.NORTH,       of(286,2,20),  true, 8, 3,  8.6),
                new GoTCharacter("Ned Stark",      House.STARK,     Role.LORD,      Allegiance.NORTH,       of(263,2,11),  false,1, 5,  8.0),
                new GoTCharacter("Catelyn Stark",  House.TULLY,     Role.LADY,      Allegiance.NORTH,       of(264,5,10),  false,3, 2,  7.5),
                new GoTCharacter("Robb Stark",     House.STARK,     Role.KING,      Allegiance.NORTH,       of(283,11,23), false,3, 22, 8.4),
                new GoTCharacter("Bran Stark",     House.STARK,     Role.ADVISOR,   Allegiance.NORTH,       of(289,12,5),  true, 8, 0,  7.0),
                new GoTCharacter("Tyrion Lannister",House.LANNISTER,Role.ADVISOR,   Allegiance.DAENERYS,    of(273,1,1),   true, 8, 6,  9.2),
                new GoTCharacter("Jaime Lannister",House.LANNISTER, Role.WARRIOR,   Allegiance.CROWN,       of(266,2,14),  false,8, 45, 8.7),
                new GoTCharacter("Cersei Lannister",House.LANNISTER,Role.QUEEN,     Allegiance.CROWN,       of(266,11,30), false,8, 30, 9.0),
                new GoTCharacter("Tywin Lannister",House.LANNISTER, Role.LORD,      Allegiance.CROWN,       of(242,10,1),  false,4, 18, 8.3),
                new GoTCharacter("Daenerys Targaryen",House.TARGARYEN,Role.QUEEN,   Allegiance.DAENERYS,    of(284,7,12),  false,8, 200,9.5),
                new GoTCharacter("Jorah Mormont",  House.MORMONT,   Role.WARRIOR,   Allegiance.DAENERYS,    of(260,1,20),  false,8, 40, 8.1),
                new GoTCharacter("Brienne of Tarth",House.NONE,     Role.WARRIOR,   Allegiance.NORTH,       of(280,4,4),   true, 8, 20, 8.4),
                new GoTCharacter("Sandor Clegane", House.NONE,      Role.WARRIOR,   Allegiance.NONE,        of(270,6,17),  false,8, 50, 8.2),
                new GoTCharacter("Gregor Clegane", House.NONE,      Role.WARRIOR,   Allegiance.CROWN,       of(265,9,9),   false,8, 100,8.0),
                new GoTCharacter("Samwell Tarly",  House.NONE,      Role.MAESTER,   Allegiance.NIGHT_WATCH, of(283,10,2),  true, 8, 1,  7.8),
                new GoTCharacter("Davos Seaworth", House.NONE,      Role.SMUGGLER,  Allegiance.NORTH,       of(266,8,15),  true, 8, 4,  7.9),
                new GoTCharacter("Melisandre",     House.NONE,      Role.PRIESTESS, Allegiance.FAITH,       of(200,1,1),   false,8, 10, 8.1),
                new GoTCharacter("Tormund Giantsbane",House.WILDLING,Role.WARRIOR,  Allegiance.FREEFOLK,    of(270,3,3),   true, 8, 35, 8.3)
        );


        //Udskriv alle karakterer sorteret efter navn.
        List<GoTCharacter> sortedByName = characters.stream().sorted(Comparator.comparing(GoTCharacter::name)).toList();
        sortedByName.forEach(c -> System.out.println(c));

        //Udskriv alle karakterer fra huset STARK.

        List<GoTCharacter> starkMedlem = characters.stream().filter(c -> c.house() == House.STARK).toList();

        System.out.println("MEDLEMMER FRA STARK:");
        starkMedlem.forEach(c -> System.out.println(c));

        //Hent top-3 mest berygtede (notoriety) der stadig er i live.

        List<GoTCharacter> mestberygtedetoptre = characters.stream().sorted(Comparator.comparingDouble(GoTCharacter::notoriety).reversed()).limit(3).toList();

        System.out.println("TRE MEST BERYGTEDE");
        mestberygtedetoptre.forEach(c-> System.out.println(c));

        //Brug LocalDate og Period til at finde den ældste nulevende karakter.
        LocalDate currentYear = LocalDate.of(300,11,11);
        GoTCharacter ældstenulevende = characters.stream().filter(c -> c.alive()).max(Comparator.comparingInt(c -> Period.between(c.born(), currentYear).getYears())).orElse(null);
        System.out.println("Ældste levende karakter" + ældstenulevende);

        //Lav et Map<Allegiance, List<GoTCharacter>> og udskriv antal pr. allegiance.

        Map<Allegiance, Long> antalperallegiance = characters.stream().collect(Collectors.groupingBy(c -> c.allegiance(), Collectors.counting()));

        System.out.println("antal per allegiance");
        antalperallegiance.forEach((allegiance, aLong) -> System.out.println(allegiance + " " + aLong));

        //Find samlet antal kills for karakterer født efter of(280, 1, 1).

        int kills = characters.stream().filter(c -> c.born().isAfter(of(280,1,1))).mapToInt(c->c.killCount()).sum();
        System.out.println("samlet kills efter dato: " + kills);

        //Transformér til Map<String, Integer> med navn → sæsoner, og filtrér kun dem med >5 sæsoner.
        Map<String,Integer> karaktermedoverfemsæsoner = characters.stream().filter(c->c.seasonsAppeared()>5).collect(Collectors.toMap(c -> c.name(), c -> c.seasonsAppeared()));
        System.out.println("karakter med over 5 sæsoner");
        karaktermedoverfemsæsoner.forEach((karakter, sæsoner) -> System.out.println(karakter + " " + sæsoner));

        //Brug partitioningBy til at splitte levende/døde og udskriv gennemsnitlig notoriety for hver gruppe.

        Map<Boolean, Double> gennemsnitNotoriety = characters.stream().collect(Collectors.partitioningBy(c -> c.alive(), Collectors.averagingDouble(c ->c.notoriety())));

        System.out.println("gennemsnit Notoriety per død og i live gruppe");
        gennemsnitNotoriety.forEach((alive,notirety) -> System.out.println(alive +" " + notirety));

        //Udpeg pr. House den karakter med højest killCount (maxBy inde i grouping).

        Map<House, Optional<GoTCharacter>> højestekillcountbyhouse = characters.stream().collect(Collectors.groupingBy(c-> c.house(),Collectors.maxBy(Comparator.comparingInt(c -> c.killCount()))));

        højestekillcountbyhouse.forEach((house,o)-> System.out.println(house + " " + o));

        //Lav en stream, der returnerer de roller (Role), der ikke optræder i nogen karakter (hint: EnumSet.allOf(Role.class) minus brugte). Indsæt evt. en ekstra rolle i Role-enum for at være sikker på at der er en rolle som ikke bruges.
        List<Role> rollerikkeibrug;


        //Find gennemsnitlig killCount pr. House (Collectors.groupingBy + averagingInt).

        Map<House,Double> æ = characters.stream().collect(Collectors.groupingBy( c -> c.house(),Collectors.averagingInt(c -> c.killCount())));

        System.out.println("æ");
        æ.forEach((h,k) -> System.out.println(h + " " + k));


    }
    }

