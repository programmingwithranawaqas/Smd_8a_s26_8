package com.example.smd_8a_s26_8;

public class Passenger {
    String name;
    String phone;
    String preference;

    public Passenger(String name, String phone, String preference) {
        this.name = name;
        this.phone = phone;
        this.preference = preference;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPreference() {
        return preference;
    }

    public void setPreference(String preference) {
        this.preference = preference;
    }
}
