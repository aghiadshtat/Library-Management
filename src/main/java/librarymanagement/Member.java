/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarymanagement;
import java.util.ArrayList;

public class Member {
    private final int membershipNo;
    private static int c=1;
    private final String name;
    private ArrayList<Item> borrowedItems;

    public Member(String name) {
        this.borrowedItems = new ArrayList <> ();
        this.membershipNo = c;
        this.name = name;
        c++;
    }

//    لاسعارة عنصر
    public void borrowItem(Item x) {
        borrowedItems.add(x);
    }

//    لاعادة عنصر
    public void returnItem(Item x) {
        borrowedItems.remove(x);
    }
    
//    لاعادة ما اذا كان هذا العضو يمتلك هذا الكتاب
    public boolean hasItem(Item i)
    {
        for (Item x : borrowedItems)
        {
            if (i==x)
                return true;
        }
        return false;
    }

//    لاعادة كم عنصر تمت استعارته
    public int itemsLoandNo() {
        return borrowedItems.size();
    }

//    لاعادة اسم العضو و رقمه
    public String getNameAndID() {
       return "Member's id: "+this.membershipNo+" ,Member's name: "+this.name;
    }

//    لاعادة رقم العضوية
    public int getMembershipNo() {
        return membershipNo;
    }

//    لاعادة الاسم
    public String getName() {
        return name;
    }
    
    
//    لطباعة العضو والعناصر المستعارة لديه
    public void printInfo()
    {
        System.out.println("Member's id: "+this.membershipNo+" ,Member's name: "+this.name);
        if (itemsLoandNo()!=0)
        {
            System.out.println("This member has these items: ");
            for (Item x:borrowedItems)
            {   System.out.println("      ");
                x.printInfo();
            }
        }
        else
            System.out.println("This member didn't borrow any thing.");
    }
}

