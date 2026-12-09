class Parking {
    public String parkingCode ;
    public String location ; 
    public int avaibleplaces ;
    public int pricePerHour ; 
    public Parking(String parkingCode ,String location,int avaibleplaces ,int pricePerHour){
        this.parkingCode = parkingCode ; 
        this.location = location ; 
        if(avaibleplaces > 0 ) {
            this.avaibleplaces = avaibleplaces ;
        } 
        else {
            this.avaibleplaces = 0 ;
        }
        this.pricePerHour = pricePerHour ;  
    }
    public void incerasePlaces() {
        avaibleplaces++ ; 
    }
    public void descerasePlaces() {
        if(avaibleplaces <= 0 ){
            return ; 
        } 
        else {
            avaibleplaces-- ;
        }
    }
    public void displayParking() {
        System.out.println("parkingCode : " + parkingCode) ;
        System.out.println("location : " + location) ;
        System.out.println("avaibleplaces : " + avaibleplaces) ;
        System.out.println("pricePerHour : " + pricePerHour) ;
    }
    public static void main(String[] args)  {
        Parking p1 = new Parking("P001" ,"Btana" , 7 , 5); 
        p1.incerasePlaces() ; 
        p1.incerasePlaces() ; 
        p1.descerasePlaces() ;
        p1.location = "Califonia" ;
        p1.displayParking() ; 
    }
}