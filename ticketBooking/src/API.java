
import org.json.JSONObject;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.io.BufferedReader;
import java.io.InputStreamReader;



public class API {

    // we'll create a url object

    private String apiKey = "096b61d973ff49f413634229c6e1aaa4";

    private String endpoint = "https://api.aviationstack.com/v1/flightsFuture?";

    private HttpURLConnection connection;
    //we will create a constructor



    API(String iataCode, String type, String date)   {


            this.endpoint = endpoint
                    + "iataCode=" + iataCode
                    + "&type=" + type
                    + "&date=" + date
                    + "&access_key=" + apiKey;
            //we have created the endpoint
        }

    //now we will create the url code


    public void setApiKey(String apiKey){
        this.apiKey=apiKey;
    }


    private URL URLCreated(){
        try {

            return new URL(endpoint);

        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    // this will enable a creation of http connection and it'll open the connection too


    private void HttpConnection(){
        try {
            this.connection= (HttpURLConnection) URLCreated().openConnection();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


    // we will set the request method to get

    private void setRequest(){
        try {
            connection.setRequestMethod("GET");
        } catch (ProtocolException e) {
            throw new RuntimeException(e);
        }
    }

    //after that we will check the status of this connection is it working or not

    public boolean checkStatusCode(){

        try {
            if(connection.getResponseCode()==HttpURLConnection.HTTP_OK)
                return true;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return false;
        //this will help us check if the connection was made and we have gotten the request
    }


    // we will create a reader now

    private BufferedReader Reader() throws IOException {
        // before creating the reader we will basically set request method then check status
        HttpConnection(); // and we have also created the http connection
        setRequest();//we have set the request method to get

        if(checkStatusCode()){
            //if the connection was made successfully then we will create a reader
            return new BufferedReader(new InputStreamReader(connection.getInputStream()));
        }

        return null;
    }


    //we will create a response that is read from the buffereader

    private String response() throws IOException {

        StringBuilder response = new StringBuilder();// we use string builder to optimize usage of memory
        BufferedReader reader= Reader();

        if (reader!=null) {
            String line;
            while ((line = reader.readLine()) != null) {
                 response.append(line);
            }
            return response.toString();
        }
        return null;
    }


    public JSONObject getJson(){
        try {

            String response= response();
            if (response!=null)// just to ensure there is a response extra safety measure
                return new JSONObject(response);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return null;
    }








}