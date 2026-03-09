import java.io.*;
import java.util.*;
import java.util.stream.*;


class Country {

    private String code;
    private String name;
    private String continent;
    private double surfaceArea;
    private double population;
    private double gnp;
    private int capital; // capital city id like refrence key

    public Country(String code, String name, String continent,
                   double surfaceArea, int population,
                   double gnp, int capital) {

        this.code = code;
        this.name = name;
        this.continent = continent;
        this.surfaceArea = surfaceArea;
        this.population = population;
        this.gnp = gnp;
        this.capital = capital;
    }

    public String getName() { return name; }
    public String getContinent() { return continent; }
    public double getPopulation() { return population; }
    public int getCapital() { return capital; }
}


class City {

    private int id;
    private String name;
    private int population;
    private String countryCode;

    public City(int id, String name, int population, String countryCode) {
        this.id = id;
        this.name = name;
        this.population = population;
        this.countryCode = countryCode;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getPopulation() { return population; }
    public String getCountryCode() { return countryCode; }
}



public class WorldApp {

    public static void main(String[] args) {

        List<Country> countries = readCountries("Countries.csv");
        List<City> cities = readCities("Cities.csv");

        // 1️⃣ Highest populated city of each country
        System.out.println("Highest populated city of each country:");


// each country has a code and population, we store the highest then compare 
        Map<String, City> highestCity = new HashMap<>();

        // loop through cities
        cities.stream().forEach(city -> {

            String code = city.getCountryCode();

// if code is new or city population is higher than the current highest, update the map
            if (!highestCity.containsKey(code) ||
                city.getPopulation() > highestCity.get(code).getPopulation()) {

                highestCity.put(code, city);
            }
        });

        highestCity.forEach((code, city) ->
                System.out.println(code + " -> " + city.getName())
        );



System.out.println("\n--------------------------");



        System.out.println("\nMost populated country of each continent:");

        // same but this time string with conteent 
        Map<String, Country> highestCountry = new HashMap<>();

// list<city> ----> stream<city> with .stram() to be fit with .filter and other

        countries.stream().forEach(country -> {

            // get the continent of the country as string
            String continent = country.getContinent();

                // if continent is new or country population is higher than the current highest, update the map
            if (!highestCountry.containsKey(continent) ||
                country.getPopulation() > highestCountry.get(continent).getPopulation()) {

                highestCountry.put(continent, country);
            }
        });

        highestCountry.forEach((continent, country) ->
                System.out.println(continent + " -> " + country.getName())
        );


        System.out.println("\n--------------------------");


        System.out.println("\nHighest populated capital city:");

        City highestCapital = null;

        // loop through countries,
        for (Country country : countries) {

            // loop for each country, find the capital city by matching the capital id with city id
            // each country has a capital id, we want to find the city with that id;

// find first ---> cause filter returns stream, we want the first match only, if not found return null


// List<City>
//      ↓
// stream()
//      ↓
// Stream<City>
//      ↓
// filter()
//      ↓
// Stream<City>
//      ↓
// findFirst()
//      ↓
// Optional<City>
//      ↓
// orElse(null)
//      ↓
// City

            City capitalCity = (City) cities.stream()
                    .filter(city -> city.getId() == country.getCapital())
                    .findFirst()
                    .orElse(null);

            if (capitalCity != null) {

                if (highestCapital == null ||
                    capitalCity.getPopulation() > highestCapital.getPopulation()) {

                    highestCapital = capitalCity;
                }
            }
        }


        if (highestCapital != null) {
            System.out.println(highestCapital.getName());
        }




    }

    public static List<Country> readCountries(String fileName) {

            List<Country> countries = new ArrayList<>();

            try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

                br.readLine(); // skip header

                String line;
            while ((line = br.readLine()) != null) {

        String[] data = line.split(",");

        try {

            Country country = new Country(
                    data[0],
                    data[1],
                    data[2],
                    Double.parseDouble(data[3]),
                    (int) Double.parseDouble(data[4]),
                    Double.parseDouble(data[5]),
                    Integer.parseInt(data[6])
            );

            countries.add(country);

        } catch (Exception e) {
            System.out.println("ERROR IN ROW:");
            System.out.println(Arrays.toString(data));
            e.printStackTrace();
        }
    }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return countries;
    }

    public static List<City> readCities(String fileName) {

        List<City> cities = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            br.readLine(); // skip header

            String line;
            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                City city = new City(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2]),
                        data[3]
                );

                cities.add(city);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cities;
    }
}
