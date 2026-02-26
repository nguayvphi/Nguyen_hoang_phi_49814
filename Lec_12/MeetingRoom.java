    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec_12;

public class MeetingRoom extends Room {

    private int capacity;

    public MeetingRoom(String id, String name, double baseCost, int capacity) {
        super(id, name, baseCost);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public void addRoom() {
        System.out.println("Them phong hop: " + name);
    }

    @Override
    public void updateRoom() {
        System.out.println("Cap nhat phong hop: " + id);
    }

    @Override
    public void displayDetails() {
        System.out.println("MeetingRoom - ID: " + id
                + ", Name: " + name
                + ", BaseCost: " + baseCost
                + ", Capacity: " + capacity);
    }
}
