package librarymanagement;

import java.util.ArrayList;
import java.time.LocalDate;

public abstract class Item {
    protected final int id;
    private static int c=1;
    protected String address;
    protected int yearOfPublication;
    protected String specialization;
    protected boolean available=true;
    protected ArrayList <Member> borrowers=new ArrayList<>();
    protected ArrayList <LocalDate> loanDates=new ArrayList<>();
    protected ArrayList <LocalDate> returnDates=new ArrayList<>();
   


    
    public Item( String address, int yearOfPublication, String specialization) {
        this.id=c++;
        this.address = address;
        this.yearOfPublication = yearOfPublication;
        this.specialization = specialization;
    }
    
//    لارجاع المعرف
    public int getId() {
        return this.id;
    }

//    لارجاع العنوان
    public String getAddress() {
        return address;
    }

//    لارجاع التخصص
    public String getSpecialization() {
        return specialization;
    }

//    لارجاع اذا كان العنصر متاح
    public boolean isAvailable() {
        return this.available;
    }
    
//    لارجاع المستعير
    public Member getTheBorrower() {
        if (borrowers.isEmpty()) {
            return null;
        }
        return borrowers.get(borrowers.size()-1);
    }

//    لارجاع اخر تاريخ اعارة
    public LocalDate getLastLoanDate() {
        if (loanDates.isEmpty()) 
            return null;
        return loanDates.get(loanDates.size()-1);
    }

//    لارجاع اخر تاريخ اعادة
    public LocalDate getLastReturnDate() {
        if (returnDates.isEmpty())
            return null;
        return returnDates.get(returnDates.size()-1);
    }
    
//    لاعارة العنصر
    public void loanItem(Member m,LocalDate ld) {
        this.borrowers.add(m);
        this.loanDates.add(ld);
        this.available=false;
    }
    
//  لاعادة العنصر
    public void returnItem(LocalDate ld) {
        this.returnDates.add(ld);
        this.available=true;
    }
    
//    لارجاع العضو المتأخر
    public Member late(){
        if (!available){
            LocalDate ld1=loanDates.get(loanDates.size()-1);
            LocalDate ld2=LocalDate.now();
            if (ld1.plusDays(7).isBefore(ld2))
                return borrowers.get(borrowers.size()-1);
        }
        return null;
    }

//    لارجاع المستعيرين خلال وقت معين
public ArrayList<Member> BorrowersInRange(LocalDate ld1,LocalDate ld2) {
    ArrayList<Member> Ms=new ArrayList<>();

    if (loanDates.isEmpty()) {
        return Ms;
    }

    if (ld1.isAfter(ld2)) {
        LocalDate temp=ld1;
        ld1=ld2;
        ld2=temp;
    }

    for (int i=0;i<loanDates.size();i++) {
        LocalDate loanDate=loanDates.get(i);

        LocalDate returnDate=null;
        if (i<returnDates.size()) {
            returnDate=returnDates.get(i);
        }

        if (returnDate==null) {
            if (!loanDate.isAfter(ld2)) {
                Ms.add(borrowers.get(i));
            }
        } 
        else {
            if (!loanDate.isAfter(ld2)&&!returnDate.isBefore(ld1)) {
                Ms.add(borrowers.get(i));
            }
        }
    }

    return Ms;
}

    
//    تابع للطباعة
    public abstract void printInfo();
    
}

