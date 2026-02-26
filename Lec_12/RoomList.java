/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec_12;

import java.util.ArrayList;

public class RoomList {

    private final ArrayList<Room> roomList;

    public RoomList() {
        roomList = new ArrayList<>();
    }

    public void addRoom(Room room) {
        roomList.add(room);
    }

    public boolean updateRoomById(String id) {
        for (Room r : roomList) {
            if (r.getId().equals(id)) {
                r.updateRoom();
                return true;
            }
        }
        return false;
    }

    public boolean deleteRoomById(String id) {
        for (Room r : roomList) {
            if (r.getId().equals(id)) {
                roomList.remove(r);
                return true;
            }
        }
        return false;
    }

    public Room findRoomById(String id) {
        for (Room r : roomList) {
            if (r.getId().equals(id)) {
                return r;
            }
        }
        return null;
    }

    public void displayAllRooms() {
        for (Room r : roomList) {
            r.displayDetails();
        }
    }

    public void countRooms() {
        System.out.println("Tong so phong: " + roomList.size());
    }
}
