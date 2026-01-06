package Assignment1;

public class UriModel implements Model {
    private int hour;
    private String resourceUrl;
    private String requestType;
    private int responseTime;
    void setHour(int hour){
        this.hour = hour;
    }
     void setResponseUrl(String resourceUrl){
        this.resourceUrl = resourceUrl;
    }
    void setRequestType(String requestType){
        this.requestType = requestType;
    }
    void setResponseTime(int responseTime){
        this.responseTime = responseTime;
    }

    int getHour(){
       return this.hour;
    }
    String getResponseUrl(){
        return this.resourceUrl ;
    }
    String getRequestType(){
        return this.requestType;
    }
    int getResponseTime(){
        return this.responseTime;
    }
}
