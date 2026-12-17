package com.alumni.model;

public class Alumni {

    private int id;
    private String batch;
    private String company;
    private String city;
    private String mentoring;

    public Alumni(int id, String batch,
            String company, String city,
            String mentoring) {

        this.id = id;
        this.batch = batch;
        this.company = company;
        this.city = city;
        this.mentoring = mentoring;
    }

    public int getId() {
        return id;
    }

    public String getBatch() {
        return batch;
    }

    public String getCompany() {
        return company;
    }

    public String getCity() {
        return city;
    }

    public String getMentoring() {
        return mentoring;
    }
}