package Assignment1;

import java.util.Map;

public class ViewReport {
    Map<Integer,ProcesData> structureData ;
    ViewReport(ProcessingReport reportProcessor){
        this.structureData = reportProcessor.finalData;
    }
    void showData(){
        for (Map.Entry<Integer, ProcesData> entry : structureData.entrySet()) {
               Integer key = entry.getKey();
               ProcesData value = entry.getValue();
               System.out.println(key + " "+value.getGetCount()+ "/"+value.getPostCount()+" "+value.getUniqueUrlCount()+" "+value.getTotalResponseTime());
        }
    }
}
