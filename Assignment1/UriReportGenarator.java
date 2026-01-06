package Assignment1;

import java.io.IOException;

public class UriReportGenarator {
    public static void main(String[] args) throws IOException{
        String path = "C:/Users/WIN 10/OneDrive/Desktop/Assignment1/assignment1/log-parser-sample-file.log";
        FileOpneable logOpen = new LocalFileOpener();
        
        Filter uriFilter = new UriFilter();
        uriFilter.itemFilter(logOpen.openFile(path));

        InformationExtraction extracInformation = new InformationExtraction();
        extracInformation.generateInformationData(uriFilter);

        ProcessingReport createReport = new ProcessingReport(extracInformation);
        createReport.dataProcessing();

        ViewReport reportViewer = new ViewReport(createReport);
        reportViewer.showData();
    }
}
