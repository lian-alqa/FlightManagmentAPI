
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.stream.Collectors;


public class Flight {


    /*
    this class will contain real time data regarding the flights that we will get from the api
     */


    private API api;
    private JSONObject json;
    private String iatacodeDeparture;
    private boolean codeshare=false;//by default, we will assume we won't be using the codeshare
    private ArrayList <JSONObject> filteredFligths;//will store an arraylist of filtered flights

    Flight(String iatacode,String type, String date)  {
         this.api=new API(iatacode,type,date);
         iatacodeDeparture=iatacode;
         //we will need to get the json response from the api
         this.json= api.getJson();
    }



    private ArrayList getFlightsFromApi( ) {

//this method will ensure that the objects of flights from the api will get stored in the arraylist
        ArrayList<JSONObject> flights = new ArrayList<>();//to store all json object regarding each and every flight

        //to get the api value first things first

        JSONArray data = json.getJSONArray("data");//we got the array oj objects now we store them in the arraylist th objects
        for (int i = 0; i < data.length(); i++) {
            JSONObject obj = data.getJSONObject(i);
            flights.add(obj);
        }

        return flights;

    }


    private void findFlights( String iatacodearrival,String airline,String scheduledTime){
        //this method based on the request will filter things out and return available flights based on the search

        //iatacode departure is pretty much needed or else they won't be able to search flights from where


        ArrayList<JSONObject> flights = getFlightsFromApi();//we got all flights available from the api

        //this method will filter it out based on the input

       filteredFligths= flights.stream()
               .filter(flight->iatacodearrival==null
                       || iatacodearrival.equalsIgnoreCase(flight.getJSONObject("arrival").getString("iataCode")))
               .filter(flight-> scheduledTime==null ||
                       scheduledTime.equalsIgnoreCase(flight.getJSONObject("departure").getString("scheduledTime")))
               .filter(flight-> {

                   if (airline!=null){
                       //then we can implement the filtering

                       if(!(flight.getJSONObject("codeshared").getJSONObject("airline").getString("name").equalsIgnoreCase(""))){

                           //this is going to check if codeshare exists in this case we will filter base on it otherwise we will filter based on the operating airline
                            codeshare=true;//this means we will be using the flights of codehsare

                           return airline.equalsIgnoreCase(flight.getJSONObject("codeshared").getJSONObject("airline").getString("name"));
                           //what this does it either return true or false if equal true which means we leave it, otherwise if false it'll be filtered out

                       }
                       else{
                           //this means codeshare doesn't exist which means we will filter out based on operating airline
                            codeshare=false;//because not every flight will have a codeshare

                           return airline.equalsIgnoreCase(flight.getJSONObject("airline").getString("name"));

                       }

                   }


                   return true;//which means filter nothing since the airline hasn't been specified by the user
               })


               .collect(Collectors.toCollection(ArrayList::new));


    }


    public ArrayList<JSONObject> getFilteredFligths() {
    return filteredFligths;
    }

    public void setFilteredFligths() {


    }



@Override
    public String toString() {
        //this will format and print everything to user after filtering the flights so that they can choose whihc flight they'll

    String formatted="";


    for ()



    }





    }





}
