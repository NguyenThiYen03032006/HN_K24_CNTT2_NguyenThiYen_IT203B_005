package ra.entity;

import java.util.Scanner;

public class Document {
    private String documentId;
    private String documentName;
    private double fileSize;
    private int downloads;

    public Document() {
    }

    public Document(String documentId, String documentName, int downloads, double fileSize) {
        this.documentId = documentId;
        this.documentName = documentName;
        this.downloads = downloads;
        this.fileSize = fileSize;
    }

    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public int getDownloads() {
        return downloads;
    }

    public void setDownloads(int downloads) {
        this.downloads = downloads;
    }

    public double getFileSize() {
        return fileSize;
    }

    public void setFileSize(double fileSize) {
        this.fileSize = fileSize;
    }
    // inputData
    public void inputData(Scanner sc){
        // nhap name, validate chuoi rong
        while (true){
            System.out.println("Nhap ten tai lieu: ");
            this.documentName=sc.nextLine();
            if(this.documentName.trim().isEmpty()){
                System.out.println("Ten tai lieu khong duoc de trong !!!");
            }else{
                break;
            }
        }
        // nhap dung luong file, lon hon 0
        while (true){
            System.out.println("Nhap dung luong file (MB): ");
            try{
                this.fileSize=Double.parseDouble(sc.nextLine());
                if(this.fileSize>0){
                    break;
                }else{
                    System.out.println("Dung luong file phai lon hon 0 !!");
                }
            }catch (NumberFormatException e){
                System.out.println("Dung luong file phai la so thuc!!!!");
            }
        }
        // nhap luot tai xuong , lon hon 0
        while (true){
            System.out.println("Nhap luot tai xuong: ");
            try{
                this.downloads=Integer.parseInt(sc.nextLine());
                if(this.downloads>0){
                    break;
                }else{
                    System.out.println("Luot tai phai lon hon 0");
                }
            } catch (NumberFormatException e) {
                System.out.println("Luot tai phai la so nguyen ");
            }
        }
    }

    // displayData
    public void displayData(){
        System.out.printf("|%5s|%20s|%10.2f|%10d|\n",
                this.documentId,this.documentName,this.fileSize,this.downloads);
    }
}
