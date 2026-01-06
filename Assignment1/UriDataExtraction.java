package Assignment1;

public class UriDataExtraction implements DataExtraction {

    private  UriModel dataModel;
    public void extracTime(String logInformation){
        int hour  = 0;
        hour  = hour*10 +(logInformation.charAt(11)-'0');
        hour  = hour*10+ (logInformation.charAt(12)-'0');
        dataModel.setHour(hour);
    }
    public void extracUrl(String uri){
        StringBuilder url = new StringBuilder("");
        int parentacisCount = 0;
        for(int indexUri=0;indexUri<uri.length();indexUri++){
              if(parentacisCount==2){
                break;
              }
              if(parentacisCount==1&&uri.charAt(indexUri)!=']'){
                url.append(uri.charAt(indexUri));
              }
              if(uri.charAt(indexUri)=='['){
                parentacisCount++;
              }
              if(uri.charAt(indexUri)==']'){
                parentacisCount++;
              }
        }
        dataModel.setResponseUrl(url.toString());

    }
    public void extracResponseType(String uri){
        char type = 'P';
        boolean  checkParenthethis  = false;
        for(int iterateUri =0;iterateUri<uri.length();iterateUri++){
            if(checkParenthethis==true && uri.charAt(iterateUri)=='G'){
                type = 'G';
                break;
            }
            if(uri.charAt(iterateUri)==']'){
                checkParenthethis = true;
            }
        }

         if(type == 'G'){
             dataModel.setRequestType("GET");
        }
         else {
            dataModel.setRequestType("POST");
         }

    }
    public void extracResponseTime(String uri){
        int responseTime = 0;
        boolean checkEqual = false;
        for(int iterateUri = 0; iterateUri<uri.length();iterateUri++){
            if(uri.charAt(iterateUri)=='='){
                checkEqual = true;
            }
            if(checkEqual == true && (uri.charAt(iterateUri)>='0'&&uri.charAt(iterateUri)<='9')){
                responseTime = responseTime*10 +(uri.charAt(iterateUri)-'0');
            }
        }
        dataModel.setResponseTime(responseTime);
    }
    public String extracUriPart(String logInformation) {
    int startIndex = logInformation.indexOf("URI=");
        if (startIndex == -1) {
             return null;
        }
        return logInformation.substring(startIndex);
     }

    @Override
    public Model getDatamodel(String logInformation) {
        dataModel = new UriModel();
        String uriPart = extracUriPart(logInformation);
        extracTime(logInformation);
        extracUrl(uriPart);
        extracResponseType(uriPart);
        extracResponseTime(uriPart);
        return dataModel;
    }
    
}
