package InterviewPractice;

public class ClusterCalculation {
    public static void main(String[] args) {
        int fileSize = 1500;
        int clusterSize = 512;

        int clustersNeeded = (fileSize + clusterSize - 1) / clusterSize;
        int totalAllocatedSize = clustersNeeded * clusterSize;

        System.out.println("Clusters Needed: " + clustersNeeded);
        System.out.println("Total Allocated Size: " + totalAllocatedSize);
    }
}
