package com.mycompany.lockerbookingsystem;

public class Locker {

    private int lockerID;
    private String lockerStatus;

    public Locker(int lockerID, String lockerStatus) {
        this.lockerID = lockerID;
        this.lockerStatus = lockerStatus;
    }

    public int getLockerID() {
        return lockerID;
    }

    public String getLockerStatus() {
        return lockerStatus;
    }

    public boolean checkAvailability() {
        return lockerStatus.equals("Available");
    }
    
    public void updateStatus(String newStatus){
        this.lockerStatus= newStatus;
    }
    
    public boolean reserveLocker(){
        if(checkAvailability()){
            updateStatus("Reserned");
            return true;
        }
        return false;
    }
}
