package kolokviumski;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

interface IGeo{
    double getLatitude();
    double getLongitude();

    default double distance(IGeo other){
        return Math.sqrt(Math.pow(this.getLatitude() - other.getLatitude(), 2) +
                Math.pow(this.getLongitude() -other.getLongitude(), 2));
    }
}

class BadSensorException extends Exception{

    public BadSensorException(String sensorID) {
        super(String.format("No readings for sensor: %d", sensorID));
    }
}

class BadMeasureException extends Exception{
    int timestamp;
    String sensorID;

    public BadMeasureException(int timestamp, String sensorID){
        this.timestamp = timestamp;
        this.sensorID = sensorID;

    }

    public void setSensorID(String sensorID) {
        this.sensorID = sensorID;
    }


    @Override
    public String getMessage() {
        return String.format("Error in timestamp: %d from sensor: %s",timestamp, sensorID);
    }
}

class Measurment{
    int timestamp;
    double value;



    public Measurment(int timestamp, double value) {
        this.timestamp = timestamp;
        this.value = value;
    }

    public static Measurment createMeasurment(String data, String sensorID) throws BadMeasureException {
        String [] parts = data.split(":");
        int timestamp= Integer.parseInt(parts[0]);
        double value = Double.parseDouble(parts[1]);
        if(value < 0){
            throw new BadMeasureException(timestamp, sensorID);
        }
        return new Measurment( timestamp, value);
    }
}

class Sensor{
    String sensorID;
    IGeo location;
    List<Measurment> measurments;

    public Sensor(String sensorID, IGeo location, List<Measurment> measurments) {
        this.sensorID = sensorID;
        this.location = location;
        this.measurments = measurments;
    }

    public static Sensor createSensor(String line) throws BadMeasureException, BadSensorException {
        //sesnorId sensorLatirtude sensonLongitue timestamp1:value1 timestamp2: value 2
        //2 2 4 6:3 7:9 8:4
        String[]parts = line.split("//s+");
        String sensorID = parts [0];

        if(parts.length == 3){
            throw new BadSensorException(sensorID);
        }

        IGeo location = new IGeo() {
            @Override
            public double getLatitude() {
                return Double.parseDouble(parts[1]);
            }

            @Override
            public double getLongitude() {
                return Double.parseDouble(parts[2]);
            }
        };

        List<Measurment> measurments = new ArrayList<>();
        long toSkip = 3;
        for (String part : parts) {
            if (toSkip > 0) {
                toSkip--;
                continue;
            }
            Measurment measurment = Measurment.createMeasurment(part, sensorID);
            measurments.add(measurment);
        }

        return new Sensor(sensorID, location, measurments);
    }

    @Override
    public String toString() {
        return "Sensor{" +
                "sensorID='" + sensorID + '\'' +
                '}';
    }
}

class GeoSensorApplication {

    List<Sensor> sensors;

    GeoSensorApplication(){
        sensors = new ArrayList<>();
    }

    void readGeoSensors(Scanner scanner) throws BadSensorException, BadMeasureException{
        while (scanner.hasNextLine()){
            String line =  scanner.nextLine();
            sensors.add(Sensor.createSensor(line));
        }
    }

    public List<Sensor> inRange(IGeo location, double distance) {
        return sensors.stream()
                .filter(sensor -> sensor.location.distance(location) < distance)
                .collect(Collectors.toList());
    }

    //sesnorId sensorLatirtude sensonLongitue timestamp1:value1 timestamp2: value 2
        //2 2 4 6:3 7:9 8:4
        //SENSORID 2 LATITUDE 2 LONGITUDE4 TIMESTAMP6:3 TIMESTAMP7:8 TIMESTAMP8:4
}

public class SensorAnalysis {
    public static void main(String[] args) {
        GeoSensorApplication app = new GeoSensorApplication();

        Scanner s = new Scanner(System.in);
        double lat = s.nextDouble();
        double lon = s.nextDouble();
        double dis = s.nextDouble();
        long t1 = s.nextLong();
        long t2 = s.nextLong();

        s.nextLine();

        System.out.println("Access point on {" + lat + ", " + lon + "} distance: " + dis + " from:" + t1 + " - to:" + t2);

        try {
            app.readGeoSensors(s);

            System.out.println(app.inRange(new IGeo() {

                @Override
                public double getLatitude() {
                    return lat;
                }

                public double getLongitude() {
                    return lon;
                }
            }, dis));

        } catch (BadSensorException e) {
            System.out.println(e.getMessage());
        } catch (BadMeasureException e) {
            System.out.println(e.getMessage());
        } finally {
            s.close();
        }
    }
}
