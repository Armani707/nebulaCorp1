package nebulaCorp;

import java.util.Arrays;

public class main {

    public static void main(String[] args) {
        Crew [] peopleOnStation = new Crew[5];
        TechSystem [] systemsOnStation = new TechSystem[3];

        Crew crew1 = new Crew("Ivan", Rank.CADET, new Pilot());
        Crew crew2 = new Crew("Bido", Rank.OFFICER, new Engineer());
        Crew crew3 = new Crew("joto", Rank.CAPITAN, new Medic());
        Crew crew4 = new Crew("Dolito", Rank.COMMANDER, new Pilot());
        Crew crew5 = new Crew("Bndo", Rank.CADET, new Engineer());

        //Лишний член экипажа для проверки негативного сценария
        Crew crew6 = new Crew("Лишняк", Rank.CADET, new Engineer());


        MoveSupply ms1 = new MoveSupply("rightSightMove", Status.OFFLINE, 20);
        MoveSupply ms2 = new MoveSupply("leftSightMove", Status.OFFLINE, 40);
        LifeSupply ls1 = new LifeSupply("forLife", Status.OFFLINE, 33);

        LifeSupply ls2 = new LifeSupply("forLife2", Status.OFFLINE, 54);

        Station mainStation = new Station(peopleOnStation, systemsOnStation);
        //Добавляем 5 членов экипажа в станцию
        mainStation.addCrewToStation(peopleOnStation, crew1);
        mainStation.addCrewToStation(peopleOnStation, crew2);
        mainStation.addCrewToStation(peopleOnStation, crew3);
        mainStation.addCrewToStation(peopleOnStation, crew4);
        mainStation.addCrewToStation(peopleOnStation, crew5);

        //НУЖНО ВЫБРОСИТЬ ОШИБКУ по членам экипажа
        //mainStation.addCrewToStation(peopleOnStation, crew6);

        //Добавляем 3 системы в станцию
        mainStation.addSystemToStation(systemsOnStation, ms1);
        mainStation.addSystemToStation(systemsOnStation, ms2);
        mainStation.addSystemToStation(systemsOnStation, ls1);

        //Лишняя система для проверки негативного сценария
        //mainStation.addSystemToStation(systemsOnStation, ls2);


        System.out.println(Arrays.toString(mainStation.getTechSystem()));

        System.out.println(mainStation.findByName("jotokjhn", peopleOnStation));

        //ОДНИМ МЕТОДОМ ВКЛЮЧАЮ ВСЕ СИСТЕМЫ
        mainStation.onAllSystemsOnStation(systemsOnStation);

        //Спровоцировать ошибку нехватки кислорода — поймать и обработать.
        //ls1.oxygenConsumption();

        //Спровоцировать ошибку нехватки топлива — поймать и обработать.
        ms1.speedUp(100);


        mainStation.allInfoAboutStation(peopleOnStation, systemsOnStation);



        //ms.speedUp(10);
    }
}
