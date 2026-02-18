public class temperature {
    private String location;
    private double reading = 0.0;
    public temperature(String location, double reading) {

            this.location = location;


            if(reading < -50.0 && reading > 50.0 ) {
                this.reading = reading;
            }


        }
    public double getReading() {
        return this.reading;
    }
}
