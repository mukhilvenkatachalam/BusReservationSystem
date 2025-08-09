package  BusResv;

class Bus{
    private int BusNo;
    private Boolean AC;
    private int capacity;

    public Bus(int no, Boolean ac, int cap) {
         this.BusNo = no;
         this.AC = ac;
         this.capacity = cap;
    }

    public int getCapacity(){
        return capacity;
    }

    public void setCapacity(int cap){
        capacity = cap;
    }

    public Boolean isAC(){
        return AC;
    }

    public void setAC(Boolean val){
        AC = val;
    }

    public int getBusNo() {
        return BusNo;
    }

    void displayInfo(){
        System.out.println("BusNo : "+BusNo+"...  AC : "+AC+"...  Capacity : "+capacity);
    }

}
