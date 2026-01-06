package Assignment1;

import java.util.ArrayList;
import java.util.List;

public class InformationExtraction {
    
   private List<Model> informationData = new ArrayList<>();

   void generateInformationData (Filter filter){
        List<String> information = filter.getFilterInformation();
        DataExtraction uriData = new UriDataExtraction();
        for(String inf : information){
            Model datamodel = uriData.getDatamodel(inf);
            informationData.add(datamodel);
        }

   }
   public List<Model> getInformationData(){
        return informationData;
   }

}
