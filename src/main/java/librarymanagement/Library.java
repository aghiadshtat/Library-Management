package librarymanagement;

import java.util.ArrayList;
import java.time.LocalDate;


public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Project> projects = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    
//    قسم اعداد المكتبة

//    لتضيف كتاب للمكتبة
    public void addBook(String name, int pages, String publishingHouse, String address, int yearOfPublication, String specialization) {
      books.add(new Book(name,pages,publishingHouse,address,yearOfPublication,specialization));
    }
    
//    لتضيف بروجيكت للمكتبة
    public void addProject(int academicYear,int numOfMembers, String address, int yearOfPublication, String specialization,String[] names) {
      projects.add(new Project(academicYear, numOfMembers, address, yearOfPublication, specialization,names));
    }
//    لتضيف عضو للمكتبة
    public void addMember(String name) {
        members.add(new Member(name));
    }
    
//    لتحذف عنصر من المكتبة
    public void removeItem(int id,int BorP) {
        Item i=searchById(id);
        
        if (i==null){
            System.out.println("This Item's ID is incorrect.");
            System.out.println("");
            return;
        }
        if (!i.isAvailable()) {
            System.out.println("The Item isn't available now to remove.");
            System.out.println("");
            return;
        }
        if (BorP==1) {
            books.remove(i);
            System.out.println("Done.");
            System.out.println("");
        }
        else if (BorP==2) {
            projects.remove(i);
            System.out.println("Done.");
            System.out.println("");
        }
    }
    
//    لتحذف عضو من المكتبة
    public void removeMember(int id) {
        Member m=searchMemberByID(id);
        
        if (m==null){
            System.out.println("This Member's ID is incorrect.");
            System.out.println("");
            return;
        }
        if (m.itemsLoandNo()!=0) {
            System.out.println("This member have borrowed items,you cant remove it.");
            System.out.println("");
            return;
        }
        members.remove(m);
        System.out.println("Done.");
        System.out.println("");
    }
     

    
    
    
    
    
//    قسم العمليات
    
//    عملية الاعارة
    public void loanItem(int Mid,int Iid,LocalDate ld){
        Item i=searchById(Iid);
        if (i==null){
            System.out.println("This Item's ID is incorrect.");
            System.out.println("");
            return;
        }
        
        Member m=searchMemberByID(Mid);
        if (m==null){
            System.out.println("This Member's ID is incorrect.");
            System.out.println("");
            return;
        }
        
        LocalDate ld1=i.getLastReturnDate();
        if (ld1!=null){
            if (ld.isBefore(ld1)){
                System.out.println("The date is incorrect.");
                System.out.println("");
                
                return;
            }     
        }
        
        if (!i.isAvailable()) {
            System.out.println("The book isn't available now.");
            System.out.println("");
        }
        
        else if (m.itemsLoandNo()>=3) {
            System.out.println("This member borrowed three items and can't borrow any more.");
            System.out.println("");
        }
        
        else {
            m.borrowItem(i);
            i.loanItem(m,ld);
            
            System.out.println("Done.");
            System.out.println("");
        }   
    }
 
//    عمليةالارجاع
    public void returnItem(int Mid, int Iid, LocalDate ld) {
        Item i=searchById(Iid);
        if (i==null){
            System.out.println("This Item's ID is incorrect.");
            System.out.println("");
            return;
        }
        
        Member m=searchMemberByID(Mid);
        if (m==null){
            System.out.println("This Member's ID is incorrect.");
            System.out.println("");
            return;
        }
        
        LocalDate ld1=i.getLastLoanDate();
        if (ld1!=null) {
            if (ld.isBefore(ld1)) {
                System.out.println("The date is incorrect.");
                System.out.println("");
                return;
            }
        }
        
        if (!m.hasItem(i)){
            System.out.println("This member didn't borrow this item to return it.");
            System.out.println("");
        }
        
        else {
            i.returnItem(ld);
            m.returnItem(i);
            
            System.out.println("Done.");
            System.out.println("");
        }
    }
    
    
    
    
    
    
     
//قسم الارجاع والبحث    
     
//    للبحث عن عضو عبر رقم العصوية
    public Member searchMemberByID (int id) {
        for (Member x:members){
            if (x.getMembershipNo()==id)
                return x;
        }
        return null;
    } 
    
//    للبحث عن عصو حسب الاسم
    public Member searchMemberByName (String s) {
        for (Member x:members){
            if (x.getName().equals(s))
                return x;
        }
        return null;
    }
   
//    لارحاع العنصر ذو المعرف المعين
    public Item searchById(int id) {
    for (Book x:books) {
        if (x.getId()==id ) {
            return x;
            }
        }
    for (Project x:projects) {
        if (x.getId()==id ) {
            return x;
            }
        }
    return null;
    }
     
//    لارجاع العناصر ذات عنوان محدد
    public ArrayList<Item> searchByAddress(String address,int BorP) {
        ArrayList<Item> Is=new ArrayList();
        if (BorP==1) {
            for (Book x:books) {
                if (x.getAddress().equals(address)) {
                    Is.add(x);
                }
            }
        }
        else if (BorP==2) {
            for (Project x:projects) {
                if (x.getAddress().equals(address)) {
                    Is.add(x);
                }
            }
        }
        return Is;
    }
    
//    لارجاع العناصر ذات تخصص معين
    public ArrayList<Item> searchBySpecialization(String specialization,int BorP) {
        ArrayList<Item> Is=new ArrayList();
        if (BorP==1) {
            for (Book x:books) {
                if (x.getSpecialization().equals(specialization)) {
                    Is.add(x);
                }
            }
        }
        else if (BorP==2) {
            for (Project x:projects) {
                if (x.getSpecialization().equals(specialization)) {
                    Is.add(x);
                }
            }
        }
        return Is;
    }
    
//    لارجاع المشاريع لسنة معينة
    public ArrayList<Project> searchProjectsByYear(int year) {
        ArrayList<Project> Ps=new ArrayList <>();
        for (Project x : projects)
        {
            if (x.getAcademicYear()==year) {
                    Ps.add(x);
            }
        }
        return Ps;
    }
  
  
  
    
    
   
    
//    قسم الطباعة
    
//    لطباعة كل الكتب او المشاريع
    public void printAllItems(int BorP) {
        if (BorP==1) {
            if (books.isEmpty()) {
                System.out.println("There is no book in the library.");
                System.out.println("");
                return;
            }
            for (Book x : books) {
                x.printInfo();
                System.out.println(" ");
            }
        }
        else if (BorP==2) {
            if (projects.isEmpty()) {
                System.out.println("There is no project in the library.");
                System.out.println("");
                return;
            }
            for(Project x:projects) {
                x.printInfo();
                System.out.println(" ");
            }
        }
        else {
            System.out.println("Sorry, The input is invalid.");
            System.out.println("");
        }  
    }
       
//    لطباعة كل الاعضاء
    public void printAllMembers() {
        if (members.isEmpty()) {
            System.out.println("There is no members in the library.");
            System.out.println("");
            return;
        }
        for (Member m:members) {
            m.printInfo();
            System.out.println(" ");
        }
    }

//    لطباعة كل العناصر المتاحة
    public void printAvailableItems(int BorP){
        if (BorP==1){
            if (books.isEmpty()) {
                System.out.println("There is no book in the library.");
                System.out.println("");
                return;
            }
            
            boolean allNotAvailable = true;
            for (Book x : books) {
                if (x.isAvailable()) {
                    allNotAvailable = false;
                    break;
                }
            }
            if (allNotAvailable) {
                System.out.println("All the books are not available now.");
                System.out.println("");
                return;
            }
            
            for(Book x:books) {
                if (x.isAvailable()){
                    x.printInfo();  
                    System.out.println(" ");
                }       
            }
        }
        else if (BorP==2){
            if (projects.isEmpty()) {
                System.out.println("There is no project in the library.");
                System.out.println("");
                return;
            }
            
            boolean allNotAvailable = true;
            for (Project x : projects) {
                if (x.isAvailable()) {
                    allNotAvailable = false;
                    break;
                }
            }
            if (allNotAvailable) {
                System.out.println("All the projects are not available now.");
                System.out.println("");
                return;
            }
            
            for(Project x:projects) {
                if (x.isAvailable()){
                    x.printInfo();  
                    System.out.println(" ");
                }       
            }
        }
        else {
            System.out.println("Sorry, The input is invalid,");
            System.out.println("");
        }
    }
 
//    لطباعة كل العناصر غير المتاحة
    public void printNotAvailableItems(int BorP){
        if (BorP==1){
            if (books.isEmpty()) {
                System.out.println("There is no book in the library.");
                System.out.println("");
                return;
            }
            
            boolean allAvailable = true;
            for (Book x : books) {
                if (!x.isAvailable()) {
                    allAvailable = false;
                    break;
                }
            }
            if (allAvailable) {
                System.out.println("All the books are available now.");
                System.out.println("");
                return;
            }
            
            for(Book x:books) {
                if (!x.isAvailable()){
                    x.printInfo();  
                    System.out.println(" ");
                }       
            }
        }
        else if (BorP==2){
            if (projects.isEmpty()) {
                System.out.println("There is no project in the library.");
                System.out.println("");
                return;
            }
            
            boolean allAvailable = true;
            for (Project x : projects) {
                if (!x.isAvailable()) {
                    allAvailable = false;
                    break;
                }
            }
            if (allAvailable) {
                System.out.println("All the projects are available now.");
                System.out.println("");
                return;
            }
            
            for(Project x:projects) {
                if (!x.isAvailable()){
                    x.printInfo();  
                    System.out.println(" ");
                }       
            }
        }
        else {
            System.out.println("Sorry, The input is invalid.");
            System.out.println("");
        }
    }
  
//    لطباعةالأعضاء المستعيرين لتخصص معين
    public void printAllMembersByItemSpecialization(String s,int BorP) {
        if (members.isEmpty()) {
            System.out.println("There is no members in the library.");
            System.out.println("");
            return;
        }
        
        if (searchBySpecialization(s,BorP).isEmpty()) {
            System.out.println("There is no item at this specialization in the library.");
            System.out.println("");
            return;
        }
        
        boolean allNoBorrower = true;
        for (Item x :searchBySpecialization(s,BorP)) {
            if (x.getTheBorrower()!= null) {
                allNoBorrower = false;
                break;
            }
        }
        if (allNoBorrower) {
            System.out.println("All items at this specialization are not borrowed yet.");
            System.out.println("");
            return;
        }
        
        for (Item x:searchBySpecialization(s,BorP)) {
            if (x.getTheBorrower()!=null) {
                System.out.println("Book's name:"+x.getAddress());
                System.out.println("the borrower of this book is :");
                System.out.println(x.getTheBorrower().getNameAndID());
                System.out.println(" ");
            }
        }
    }
    
//    لطباعة العناصر المتاحة في تخصص معين
    public void printAllAvailableItemsSpecialization(String s,int BorP) {
        if (searchBySpecialization(s,BorP).isEmpty()) {
            System.out.println("There is no item at this specialization in the library.");
            System.out.println("");
            return;
        }
        
        boolean allNotAvailable = true;
        for (Item x :searchBySpecialization(s,BorP)) {
            if (x.isAvailable()) {
                allNotAvailable = false;
                break;
            }
        }
        if (allNotAvailable) {
            System.out.println("All the items at this specialization are not available now.");
            System.out.println("");
            return;
        }
        
        for (Item x:searchBySpecialization(s,BorP)) {
            if (x.isAvailable()){
                x.printInfo();}
                System.out.println(" ");
        }
    }
     
//    لطباعة الاعضاء المتاخرين
    public void printLateMembers(int BorP){
        if (BorP==1){
            boolean allNotLate = true;
            for (Book x : books) {
                if (x.late() != null) {
                    allNotLate = false;
                    break;
                }
            }
            if (allNotLate) {
                System.out.println("All the members are not late to return any book.");
                System.out.println("");
                return;
            }
            
            for (Book x:books){
                if (x.late()!=null){                    
                    System.out.println(x.late().getNameAndID()); 
                    System.out.println("This member is late to return this book: "+x.getAddress());
                    System.out.println("");
                }
            }
            System.out.println("");
        }
        else if (BorP==2){
            boolean allNotLate = true;
            for (Project x : projects) {
                if (x.late() != null) {
                    allNotLate = false;
                    break;
                }
            }
            if (allNotLate) {
                System.out.println("All the members are not late to return any project.");
                System.out.println("");
                return;
            }
            
            for (Project x:projects){
                if (x.late()!=null){
                    System.out.println(x.late().getNameAndID());
                    System.out.println("This member is late to return this project: "+x.getAddress());
                    System.out.println("");
                }
            }
            System.out.println("");
        }
        else {
            System.out.println("Sorry, The input is invalid.");
            System.out.println("");
        }
    }
    
//    لطباعة الاعضاء في فترة معينة
    public void printBorrowersInRang(int id,LocalDate ld1,LocalDate ld2) {
        Item i=searchById(id);
        if (i==null) {
            System.out.println("This Item ID is incorrect.");
            System.out.println("");
            return;
        }
        ArrayList<Member> Ms=i.BorrowersInRange(ld1, ld2);
        if(Ms.isEmpty()) {
            System.out.println("There is no Members borrowed this item in this range");
            System.out.println(" ");
            return;
        }
        
        for(Member x:Ms) {
            System.out.println(x.getNameAndID());
            System.out.println(" ");
        }
    }
}