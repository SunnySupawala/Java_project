package com.ds.interview;

import java.util.*;
import java.util.stream.Collectors;

public class CompanyRestaurant {
    public String company;
    public String restaurant;


    public String food;

    public Integer restRank;

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(String restaurant) {
        this.restaurant = restaurant;
    }

    public String getFood() {
        return food;
    }

    public void setFood(String food) {
        this.food = food;
    }

    public Integer getRestRank() {
        return restRank;
    }

    public void setRestRank(Integer restRank) {
        this.restRank = restRank;
    }

    public CompanyRestaurant() {

    }

    public CompanyRestaurant(String company, String restaurant, String food, Integer restRank) {
        this.company = company;
        this.restaurant = restaurant;
        this.food = food;
        this.restRank = restRank;
    }


    public static void main(String[] args) {
        List<CompanyRestaurant> listOfCompanyRestaurant = new ArrayList<>();
        listOfCompanyRestaurant.add(new CompanyRestaurant("JP_Morgan", "Portbelly", "FishFry", 5));
        listOfCompanyRestaurant.add(new CompanyRestaurant("JP_Morgan", "Portbelly", "FishFry", 4));
        listOfCompanyRestaurant.add(new CompanyRestaurant("JP_Morgan", "Portbelly", "Sandwich", 5));
        listOfCompanyRestaurant.add(new CompanyRestaurant("JP_Morgan", "Wingzza", "Chicken Fry", 3));
        listOfCompanyRestaurant.add(new CompanyRestaurant("JP_Morgan", "Wingzza", "Sandwich", 3));
        listOfCompanyRestaurant.add(new CompanyRestaurant("JP_Morgan", "Wingzza", "FishFry", 3));

        listOfCompanyRestaurant.add(new CompanyRestaurant("Barclays", "Wingzza", "Chicken Fry", 5));
        listOfCompanyRestaurant.add(new CompanyRestaurant("Barclays", "Dominos", "Dominos", 3));
        listOfCompanyRestaurant.add(new CompanyRestaurant("Barclays", "Portbelly", "Fish fry", 4));
        listOfCompanyRestaurant.add(new CompanyRestaurant("Barclays", "Portbelly", "Portbelly", 3));

        listOfCompanyRestaurant.add(new CompanyRestaurant("Alphabet", "Chai Pani", "Samosa", 4));
        new CompanyRestaurant().count(listOfCompanyRestaurant);


    }

    public void count(List<CompanyRestaurant> list){
        Set<String> setOfCompany = list.stream().map(s -> s.company).collect(Collectors.toSet());
        List<String> listOfKey = list.stream().map(s -> new StringBuilder(s.getCompany()).append(s.getRestaurant()).append(s.getFood()).toString()).distinct().collect(Collectors.toList());
        Map<String, Long> mapOfCount  = list.stream().collect(Collectors.groupingBy(CompanyRestaurant::getCompany, Collectors.counting()));
        System.out.println("Count of Company :: "+ mapOfCount);
        System.out.println("Count of listOfKey :: "+ listOfKey + "List Size :: "+listOfKey.size());
        System.out.println(setOfCompany);

        Map<String, Set<String>> uniqueOrder = new HashMap<>();

        list.forEach(s -> {
            String companyKey = s.getCompany();
            String uniqueOrderString = s.getRestaurant() +"_"+ s.getFood();
            uniqueOrder.putIfAbsent(companyKey, new HashSet<>());
            uniqueOrder.get(companyKey).add(uniqueOrderString);

        });
        Map<String, Integer> result = new HashMap<>();

        uniqueOrder.forEach((company, orders) -> {
            result.put(company, orders.size());
        });
        System.out.println("Unique_Count_order" + result);


    }


}
