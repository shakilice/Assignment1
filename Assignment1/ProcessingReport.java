package Assignment1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ProcessingReport {
    private List<Model> uriRawData;
    private Map<Integer,Set<String> > unicUrlTimeFrame = new HashMap<>();
    Map<Integer,ProcesData>  finalData = new HashMap<>();
    ProcessingReport(InformationExtraction informationExtraction )
    {
        this.uriRawData = informationExtraction.getInformationData();
       
    }
    public void dataProcessing(){
        for(Model RawData : uriRawData){
            int timeFrame = ((UriModel)RawData).getHour();
            String type = ((UriModel)RawData).getRequestType();
            int responseTime = ((UriModel)RawData).getResponseTime();
            if(!unicUrlTimeFrame.containsKey(timeFrame)){
                unicUrlTimeFrame.put(timeFrame, new HashSet<>());
                unicUrlTimeFrame.get(timeFrame).add(((UriModel)RawData).getResponseUrl());
                ProcesData  pData = new ProcesData(0,0,0,0);
                finalData.put(timeFrame,pData);
                updateProcesData(pData,type,unicUrlTimeFrame.get(timeFrame).size(),responseTime);
            }
            else{
                unicUrlTimeFrame.get(timeFrame).add(((UriModel)RawData).getResponseUrl());
                updateProcesData(finalData.get(timeFrame),type,unicUrlTimeFrame.get(timeFrame).size(),responseTime);
            }
        }
    }
    public void updateProcesData(ProcesData pData,String type,int uniqueCount,int responseTime){
        if(type.equals("GET")){
             ProcesData.updateProcesData(pData,uniqueCount,1,0,responseTime);
        }
        else{
            ProcesData.updateProcesData(pData,uniqueCount,0,1,responseTime);
        }
    }
    
}
