class car{
    String modelCar;
    int year;

    car(String modelCar , int year){
    this.modelCar = modelCar;
    this.year =  year;
    
    }
    void Display(){
        System.out.println(modelCar + + year);

    }
    
        public static void main(String[] args){
            car myCar = new car ("toyota",2024);
            myCar.Display();>

        }
    
}