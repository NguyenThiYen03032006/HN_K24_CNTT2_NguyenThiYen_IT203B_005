package ra.presentation;

import ra.business.DocumentBusiness;
import ra.entity.Document;

import java.util.Scanner;

public class DocumentManegement {
    public static void main(String[] args) {
        DocumentBusiness documentBusiness=DocumentBusiness.getInstance();
        Scanner sc=new Scanner(System.in);

        while (true){
            System.out.println("""
            =====QUAN LY TAI LIEU SO=====
            1. Hien thi danh sach toan bo tai lieu
            2. Them moi tai lieu
            3. Cap nhat thong tin tai lieu theo ma tai lieu
            4. Xoa tai lieu theo ma tai lieu
            5. Tim kiem tai lieu theo ten
            6. Loc danh sach tai lieu pho bien (>=1000)
            7. Sap xep danh sach tai lieu giam dan theo luot tai
            8. Thoat       
            ============================= """);
            System.out.println("Lua chon cua ban: ");
            int choice;
            while (true){
                try{
                    choice=Integer.parseInt(sc.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Vui long nhap so hop le !!!");
                }
            }
            switch (choice){
                case 1:
                    documentBusiness.showList();
                    break;
                case 2:
                    while (true){// dung while de lien tuc them
                        System.out.println("Nhap ma tai lieu: ");
                        String id=sc.nextLine();
                        Document newDoc= new Document();
                        newDoc.setDocumentId(id);
                        newDoc.inputData(sc);
                        documentBusiness.addDocument(newDoc);

                        System.out.println("Ban muon tiep tuc them (y)?");
                        if (!sc.nextLine().equalsIgnoreCase("y")){
                            break;// neu chon khac y thi thoat vong lap
                        }
                        // neu chon y thi tiep tuc them moi
                    }
                    break;
                case 3:{
                    System.out.println("Nhap ma tai lieu: ");
                    String id=sc.nextLine();
                    documentBusiness.updateInfo(id,sc);
                    break;}
                case 4:{
                    System.out.println("Nhap ma tai lieu: ");
                    String id=sc.nextLine();
                    documentBusiness.deleteDoc(id);
                    break;}
                case 5:{
                    System.out.println("Nhap ten tai lieu muon tim: ");
                    String name= sc.nextLine();
                    documentBusiness.searchByName(name);
                    break;}
                case 6:{
                    documentBusiness.filterByDownloads();
                    break;}
                case 7:{
                    documentBusiness.sortDownload();
                    break;}
                case 8:
                    System.out.println("Ban da chon thoat");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Lua chon cua ban khong co trong menu !!!");
            }
        }
    }
}
