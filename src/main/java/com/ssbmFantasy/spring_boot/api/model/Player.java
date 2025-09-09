package com.ssbmFantasy.spring_boot.api.model;

public class Player {
    private String name;
    private int rank;
    private String main;
    public String getName() {
        return name;
    }

    public int getRank() {
        return rank;
    }

    public String getMain() {
        return main;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public void setMain(String main) {
        this.main = main;
    }




    public Player(String name, int rank, String main) {
        this.name = name;
        this.rank = rank;
        this.main = main;
    }
}
