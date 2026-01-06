package Assignment1;

public class ProcesData {

    private int postCount ;
    private int getCount;
    private int uniqueUrlCount;
    private int totalResponseTime;
    public ProcesData (int postCount,int getCount,int uniqueUrlCount,int toatalResponseTime){
        this.postCount = postCount;
        this.getCount = getCount;
        this.uniqueUrlCount = uniqueUrlCount;
        this.totalResponseTime = toatalResponseTime;
    }
    public static void  updateProcesData(ProcesData pData,int countUrl,int countGet, int countPost,int responseTime){
        pData.getCount = pData.getCount+countGet;
        pData.postCount = pData.postCount +countPost;
        pData.uniqueUrlCount = countUrl;
        pData.totalResponseTime = pData.totalResponseTime+responseTime;
    }
    public int getPostCount() {
         return postCount;
    }

    public int getGetCount() {
        return getCount;
    }

    public int getUniqueUrlCount() {
         return uniqueUrlCount;
    }

     public int getTotalResponseTime() {
        return totalResponseTime;
     }

}
