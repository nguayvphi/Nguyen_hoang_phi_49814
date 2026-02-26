/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec_12;

public class BedRoom extends Room {

    private int numberOfBeds;

    public BedRoom(String id, String name, double baseCost, int numberOfBeds) {
        super(id, name, baseCost);
        this.numberOfBeds = numberOfBeds;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public void setNumberOfBeds(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
    }

    @Override
    public void addRoom() {
        System.out.println("Them phong ngu: " + name);
    }

    @Override
    public void updateRoom() {
        System.out.println("Cap nhat phong ngu: " + id);
    }

    @Override
    public void displayDetails() {
        System.out.println("BedRoom - ID: " + id
                + ", Name: " + name
                + ", BaseCost: " + baseCost
                + ", NumberOfBeds: " + numberOfBeds);
    }
}
