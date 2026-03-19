package ra.business;

import ra.entity.Document;

import java.util.*;

public class DocumentBusiness {
    List<Document> documentList;

    // Design Pattern
    private static DocumentBusiness instance;
    private DocumentBusiness(){
        documentList=new ArrayList<>();
    }
    public static DocumentBusiness getInstance(){
        if(instance==null){
            instance=new DocumentBusiness();
        }
        return instance;
    }

    // hien thi danh sach
    public void showList(){
        if(documentList.isEmpty()){
            System.out.println("Danh sach rong !!!");
            return;
        }
        System.out.println("===SHOW LIST===");
        documentList.forEach(Document::displayData);

        System.out.println("===============");
    }

    // them tai lieu
    public void addDocument(Document newDoc){
        // check trung id
        if(findID(newDoc.getDocumentId())){
            System.out.println("Id da ton tai !!!");
            return;
        }
        documentList.add(newDoc);
    }

    // cap nhat thong tin
    public void updateInfo(String id, Scanner sc){
        // tim id de sua
        if(!findID(id)){
            System.out.println("Khong tim thay Tai lieu co id "+id);
            return;
        }
        Optional<Document> optionalDocument= documentList.stream()
                .filter(d-> d.getDocumentId().equals(id))
                .findFirst();
        Document document=optionalDocument.get();

        // menu lua chon thong tin muon cap nhat
        System.out.println("""
        ===== CHON THONG TIN MUON CHINH SUA =====
        1. Ten tai lieu
        2. Dung luong file(MB)
        3. Luot tai xuong        """);
        System.out.print("Lua chon cua ban: ");
        // validate du lieu chon
        int choice;
        while (true){
            try{
                choice=Integer.parseInt(sc.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so hop le !!!");
            }
        }
        // switch-case
        // dung vong lap de nhap den khi nao thoa man
        switch (choice){
            case 1:
                while (true){
                    System.out.println("Nhap ten tai lieu: ");
                    String newName=sc.nextLine();
                    if(newName.trim().isEmpty()){
                        System.out.println("Ten tai lieu khong duoc de trong !!!");
                    }else{
                        document.setDocumentName(newName);
                        break;
                    }
                }
                break;
            case 2:
                while (true){
                    System.out.println("Nhap dung luong file (MB): ");
                    try{
                        double newSize=Double.parseDouble(sc.nextLine());
                        if(newSize>0){
                            document.setFileSize(newSize);
                            break;
                        }else{
                            System.out.println("Dung luong file phai lon hon 0 !!");
                        }
                    }catch (NumberFormatException e){
                        System.out.println("Dung luong file phai la so thuc!!!!");
                    }
                }
                break;
            case 3:
                while (true){
                    System.out.println("Nhap luot tai xuong: ");
                    try{
                        int newDownloads=Integer.parseInt(sc.nextLine());
                        if(newDownloads>0){
                            document.setDownloads(newDownloads);
                            break;
                        }else{
                            System.out.println("Luot tai phai lon hon 0");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Luot tai phai la so nguyen ");
                    }
                }
                break;
            default:
                System.out.println("Lua chon cua ban khong co trong menu");
        };
    }

    // tim kiem theo ten
    public void searchByName(String name){
        List<Document> listSearch= documentList.stream()
                .filter(d->d.getDocumentName().toLowerCase().contains(name.toLowerCase()))
                .toList();
        if(listSearch.isEmpty()){
            System.out.println("Khong tim thay du lieu nao");
            return;
        }
        // hien thi thong tin chi tiet
        System.out.printf("|%5s|%20s|%10s|%10s|\n",
                "ID","NAME","SIZE","DOWNLOADS");
        listSearch.forEach(Document::displayData);
        System.out.println("==================================");
        System.out.println("So luong ket qua: "+listSearch.size());// tong so ket qua
    }

    // Xoa tai lieu
    public void deleteDoc(String id){
        int sizeBefore=documentList.size();// so phan tu truoc khi xoa
        documentList.removeIf(d-> d.getDocumentId().equals(id));
        int sizeAfter= documentList.size();
        if(sizeBefore==sizeAfter){// so luong truoc va sau khi xoa bang nhau -> ko ton tai id
            System.out.println("Ma tai lieu khong ton tai ");
        }else{
            System.out.println("Xoa thanh cong tai lieu co ma "+id);
        }

    }

// Sap xep luot tai xuong -> giam dan
    public void sortDownload(){
        documentList.sort(Comparator.comparing(Document::getDownloads));
        System.out.println("==================================");
        System.out.println("DANH SACH SAU KHI SAP XEP");
        System.out.printf("|%5s|%20s|%10s|%10s|\n",
                "ID","NAME","SIZE","DOWNLOADS");
        documentList.forEach(Document::displayData);
        System.out.println("==================================");
    }

// loc danh sach co luot tai xuong >=1000
    public void filterByDownloads(){
        List<Document> filterList=
                documentList.stream().filter(d->d.getDownloads()>=1000).toList();
        System.out.println("DANH SACH TAI LIEU PHO BIEN");
        System.out.printf("|%5s|%20s|%10s|%10s|\n",
                "ID","NAME","SIZE","DOWNLOADS");
        filterList.forEach(Document::displayData);
        System.out.println("==================================");
    }


    // check tim ID
    public boolean findID(String id){
        List<Document> check= documentList.stream()
                .filter(d->d.getDocumentId().equals(id))
                .toList();
        if(check.isEmpty()){
            return false;// neu ko tim thay
        }else{
            return true;// neu tim thay
        }
    }
}
