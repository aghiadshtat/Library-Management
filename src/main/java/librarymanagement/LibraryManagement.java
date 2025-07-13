package librarymanagement;

import java.time.LocalDate;
import java.util.Scanner;

public class LibraryManagement {

//    للتسهيل عحالنا
    public static void bOrp() {
        System.out.println("");
        System.out.println("""
                            Enter a number: 
                            1. book
                            2. project""");
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Library lib = new Library();
        int order,BorP,sp,choice,num,num2;
        String str;
        Item i;
        Member m;
        
        
        
        String[] specializations={"Basic","Network","Software","AI"};
        
        while (true) {
            System.out.println("""
                                
                                Enter the number of the order you want.

                                1.  Show all books or projects.
                                2.  Show all members and their borrowed items.
                                3.  Add a book or a project.
                                4.  Add a new member.
                                5.  Remove a book or a project.
                                6.  Remove a member.
                                7.  Search for a book or a project.
                                8.  Search for a member.
                                9.  Borrow a book or a project.
                                10. Return a book or a project.
                                11. Show the last return or loan process for a book or a project or the last borrower.
                                12. Show all projects in a specific year.
                                13. Show members who have borrowed a specific Specialization's book or project.
                                14. Show members whose loan period has expired.
                                15. Show all available books or projects.
                                16. Show all currently borrowed books or projects.
                                17. Show all available books or projects within a specific specialization.
                                18. Show members who have borrowed a specific item during a specific period.
                                19. exit.""");
            order=in.nextInt();
            System.out.println("");
            
            switch (order) {
                case 1: {
                    System.out.println("""
                                       
                                        To display :
                                        1. the books
                                        2. the projects""");
                    BorP=in.nextInt();
                    System.out.println("");
                    if (BorP<1&&BorP>2) {
                        System.out.println("Sorry, The input is invalid.");
                        System.out.println("");
                        
                        break;
                    }
                    
                    lib.printAllItems(BorP);
                    System.out.println("");
                    
                    break;
                }
                
                case 2: {
                    lib.printAllMembers();
                    System.out.println("");
                    
                    break;
                }
                
                case 3: {
                    bOrp();
                    BorP = in.nextInt();
                    System.out.println("");
                    
                    System.out.println("Enter the address: ");
                    in.nextLine();
                    String address = in.nextLine();
                    System.out.println("");
                    
                    System.out.println("Enter the year of publication: ");
                    int yearOfPublication = in.nextInt();
                    System.out.println("");

                    System.out.println("""
                                       
                            Enter the specific specialization's number: 
                            1. Basic
                            2. Network
                            3. Software
                            4. AI""");
                    sp=in.nextInt();
                    System.out.println("");
                    if (sp<1&&sp>4) {
                        System.out.println("Sorry, The input is invalid.");
                        System.out.println("");
                        
                        break;
                    }
                    
                    if (BorP==1) {
                        System.out.println("Enter the author name: ");
                        in.nextLine();
                        String name = in.nextLine();
                        System.out.println("");
                        
                        System.out.println("Enter the number of pages: ");
                        int pages = in.nextInt();
                        System.out.println("");
                        
                        System.out.println("Enter the publishing house: ");
                        in.nextLine();
                        String publishingHouse = in.nextLine();
                        System.out.println("");
                        
                        lib.addBook(name,pages,publishingHouse,address,yearOfPublication,specializations[sp-1]);
                        System.out.println("Done.");
                        System.out.println("");
                    }
                    
                    else if (BorP==2) {
                        System.out.println("Enter the academic year: ");
                        int academicYear = in.nextInt();
                        System.out.println("");
                        
                        if (academicYear<1&&academicYear>5) {
                            System.out.println("Sorry, The input is invalid.");
                            System.out.println("");

                            break;
                        }
                        
                        System.out.println("Enter the number of the team: ");
                        int numOfMembers = in.nextInt();
                        System.out.println("");
                        
                        String[] names=new String[numOfMembers];
                        System.out.println("enter the names of the team");
                        in.nextLine();
                        for (int j=0;j<numOfMembers;j++) {
                            System.out.print((j+1)+". ");
                            names[j]=in.nextLine();
                        }
                        System.out.println("");
                        
                        lib.addProject(academicYear, numOfMembers, address, yearOfPublication, specializations[sp-1],names);
                        System.out.println("Done.");
                        System.out.println("");
                    }
                    
                    else{
                        System.out.println("Sorry, The input is invalid.");
                        System.out.println("");
                    }
                    
                    break;
                }
                
                case 4: {                    
                    System.out.println("Enter the full name: ");
                    in.nextLine();
                    lib.addMember(in.nextLine());
                    System.out.println("");
                    
                    System.out.println("Done.");
                    System.out.println("");
                    break;
                }
                
                case 5: {
                    bOrp();
                    BorP=in.nextInt();
                    System.out.println("");
                    if (BorP<1&&BorP>2) {
                        System.out.println("Sorry, The input is invalid.");
                        System.out.println("");
                        
                        break;
                    }
                    
                    System.out.println("Enter the ID: ");
                    lib.removeItem(in.nextInt(),BorP);
                    System.out.println("");
                    
                    
                    break;
                }
                
                case 6: {
                    System.out.println("Enter the member's ID: ");
                    lib.removeMember(in.nextInt());
                    System.out.println("");
                    break;
                }
                
                case 7: {
                    System.out.println("""
                                       
                                       To search by :
                                       1. ID
                                       2. address
                                       3. specialization""");
                    choice = in.nextInt();
                    System.out.println("");
                    
                    switch (choice) {
                        case 1: {
                            System.out.println("Enter the ID: ");
                            i=lib.searchById(in.nextInt());
                            System.out.println("");
                            
                            if (i!=null) {
                                i.printInfo();
                                System.out.println("");
                                break;
                            }
                            
                            System.out.println("There is no item with this id. ");
                            System.out.println("");
                            
                            break;
                        }
                        
                        case 2: {
                            System.out.println("""
                                               
                                               Enter the number: 
                                               1. for a book
                                               2. for a project""");
                            BorP = in.nextInt();
                            System.out.println("");
                            if (BorP<1&&BorP>2) {
                                System.out.println("Sorry, The input is invalid.");
                                System.out.println("");

                                break;
                            }
                            
                            System.out.println("Enter the address: ");
                            in.nextLine();
                            str=in.nextLine();
                            System.out.println("");
                            
                            if (lib.searchByAddress(str,BorP).isEmpty()) {
                                System.out.println("There is no item with this address.");
                                System.out.println("");
                                break;
                            }
                             
                            for (Item x:lib.searchByAddress(str,BorP)) {
                                x.printInfo();
                                System.out.println("");
                            }
                            
                            break;
                        }
                        
                        case 3: {
                            bOrp();
                            BorP = in.nextInt();
                            System.out.println("");
                            
                            if (BorP<1&&BorP>2) {
                                System.out.println("Sorry, The input is invalid.");
                                System.out.println("");

                                break;
                            }
                            
                            System.out.println("""
                                                
                                                Enter the specific specialization's number: 
                                                1. Basic
                                                2. Network
                                                3. Software
                                                4. AI
                                                """);
                            sp=in.nextInt();
                            System.out.println("");
                            
                            if (sp<1&&sp>4) {
                                System.out.println("Sorry, The input is invalid.");
                                System.out.println("");

                                break;
                            }
                            
                            if (lib.searchBySpecialization(specializations[sp-1],BorP).isEmpty()) {
                                System.out.println("There is no item in this specialization.");
                                System.out.println("");
                                
                                break;
                            }
                            
                            for (Item x: lib.searchBySpecialization(specializations[sp-1],BorP)) {
                                System.out.println("");
                                x.printInfo();
                            }
                            
                            break;
                        }
                        
                        default: {
                            System.out.println("Sorry, The input is invalid.");
                            System.out.println("");
                            
                            break;
                        }
                    }
                    
                    break;
                }
                
                case 8: {
                    System.out.println("""
                                       Serch for a member by:
                                       1. ID
                                       2. name""");
                    choice=in.nextInt();
                    System.out.println("");
                    
                    switch (choice){
                        case 1:{
                            System.out.println("Enter the member's Id: ");
                            num=in.nextInt();
                            System.out.println("");
                            m=lib.searchMemberByID(num);
                            
                            if (m!=null) {
                                m.printInfo();
                                System.out.println("");
                                
                                break;
                            }
                            
                            System.out.println("There is no member with this ID.");
                            System.out.println("");
                            
                            break;
                        }
                        case 2: {
                            System.out.println("Enter the member's name: ");
                            in.nextLine();
                            str=in.nextLine();
                            System.out.println("");
                            
                            m=lib.searchMemberByName(str);
                            
                            if (m!=null) {
                                m.printInfo();
                                System.out.println("");
                                
                                break;
                            }
                            
                            System.out.println("There is no member with this name.");
                            System.out.println("");
                            
                            break;
                        }
                        default:  {
                            System.out.println("Sorry, The input is invalid.");
                            System.out.println("");
                            
                            break;
                        }
                    }
                    break;
                }
                
                case 9:{
                    System.out.println("Enter the member's ID: ");
                    num = in.nextInt();
                    System.out.println("");
                    
                    System.out.println("Enter the book's or the project's ID");
                    num2 = in.nextInt();
                    System.out.println("");
                    
                    System.out.println("""
                                       Enter the number: 
                                       1. to set the date of the borrow manually.
                                       2. to set the date as now""");
                    choice = in.nextInt();
                    
                    switch (choice) {
                        case 1: {
                            try {
                                System.out.println("Enter the date: ( day , month ,year )");
                                int day = in.nextInt(), month = in.nextInt(), year = in.nextInt();
                                System.out.println("");

                                lib.loanItem(num,num2,LocalDate.of(year, month, day));
                            }
                            catch(Exception e) {
                                System.out.println("Please enter a valid date.");
                                System.out.println("");
                            }
                            break;
                        }

                        case 2: {
                            lib.loanItem(num, num2, LocalDate.now());
                            
                            break;
                        }

                        default: {
                            System.out.println("Sorry, The input is invalid.");
                            System.out.println("");
                            
                            break;
                        }
                    }
                break;
                }
                
                case 10: {
                    System.out.println("Enter the member's ID: ");
                    num = in.nextInt();
                    System.out.println("");
                    
                    System.out.println("Enter the book's or the project's ID: ");
                    num2 = in.nextInt();
                    System.out.println("");
                    
                    System.out.println("""
                                        Enter the number: 
                                        1. to set the date of the return manually.
                                        2. to set the date as now""");
                    choice= in.nextInt();
                    System.out.println("");
                                        
                    switch (choice) {
                        case 1: {
                            try{
                                System.out.println("Enter the date: ( day , month ,year )");
                                int day = in.nextInt(), month = in.nextInt(), year = in.nextInt();
                                System.out.println("");

                                lib.returnItem(num,num2,LocalDate.of(year, month, day));
                            }
                            catch (Exception e){
                                 System.out.println("Please enter a valid date.");
                                 System.out.println("");
                            }
                            
                            break;
                        }
                        case 2: {
                            lib.returnItem(num, num2, LocalDate.now());
                            
                            break;
                        }
                        default: {
                            System.out.println("Sorry, The input is invalid.");
                            System.out.println("");
                            
                            break;
                        }
                    }
                    break;
                }
                
                case 11:{
                    System.out.println("""
                                       Enter a number:
                                       1. The date of the last loan.
                                       2. The date of the last return.
                                       3. The last borrower.""");
                    choice=in.nextInt();
                    System.out.println("");
                    
                    System.out.println("Enter the ID: ");
                    i=lib.searchById(in.nextInt());
                    System.out.println("");

                    if (i!=null) {
                        switch (choice) {
                            case 1: {
                                if (i.getLastLoanDate()==null) {
                                    System.out.println("No one has borrowed this item yet.");
                                    System.out.println("");
                                    
                                    break;
                                }
                                System.out.println("The date of the last loan:  "+i.getLastLoanDate());
                                System.out.println("");
                                
                                break;
                            }
                            case 2: {
                                if (i.getLastLoanDate()==null) {
                                    System.out.println("No one has returned this item yet.");
                                    System.out.println("");

                                    break;
                                }
                                System.out.println("The date of the last return:  "+i.getLastReturnDate());
                                System.out.println("");
                                
                                break;
                            }
                            case 3: {
                                if (i.getTheBorrower()==null) {
                                    System.out.println("No one has borrowed this item yet.");
                                    System.out.println("");

                                    break;
                                }
                                System.out.println("The last borrower :  "+i.getTheBorrower().getNameAndID());
                                System.out.println("");
                                
                                break;
                            }
                            default: {
                                System.out.println("Sorry, The input is invalid.");
                                System.out.println("");

                                break;
                            }
                        }
                        System.out.println("");
                        break;
                    }

                    System.out.println("There is no item with this id. ");
                    System.out.println("");

                    break;
                }
                
                case 12: {
                    System.out.println("Enter the year: ");
                    num = in.nextInt();
                    System.out.println("");
                    
                    if (num<1&&num>5) {
                        System.out.println("Sorry, The input is invalid.");
                        System.out.println("");

                        break;
                    }
                    
                    if (lib.searchProjectsByYear(num).isEmpty()) {
                        System.out.println("There is no project for this year.");
                        System.out.println("");
                        
                        break;
                    }
                        
                    for (Project x :lib.searchProjectsByYear(num))
                    {
                        x.printInfo();
                        System.out.println("");
                    }
                    
                    break;
                }
                
                case 13: {
                    System.out.println("""
                                        Enter the specific specialization's number: 
                                        1. Basic
                                        2. Network
                                        3. Software
                                        4. AI """);
                    sp = in.nextInt();
                    System.out.println("");
                    
                    if (sp<1&&sp>5) {
                        System.out.println("Sorry, The input is invalid.");
                        System.out.println("");

                        break;
                    }
                    
                    bOrp();
                    BorP=in.nextInt();
                    
                    if (BorP<1&&BorP>2) {
                        System.out.println("Sorry, The input is invalid.");
                        System.out.println("");

                        break;
                    }
                    
                    System.out.println("");
                    lib.printAllMembersByItemSpecialization(specializations[sp-1],BorP);
                    
                    break;
                }
                
                case 14: {
                    bOrp();
                    BorP=in.nextInt();
                    System.out.println("");
                    
                    if (BorP<1&&BorP>2) {
                        System.out.println("Sorry, The input is invalid.");
                        System.out.println("");

                        break;
                    }
                    
                    lib.printLateMembers(BorP);
                    
                    break;
                }
                
                case 15: {
                    bOrp();
                    BorP=in.nextInt();
                    
                    if (BorP<1&&BorP>2) {
                        System.out.println("Sorry, The input is invalid.");
                        System.out.println("");

                        break;
                    }
                    
                    System.out.println("");
                    lib.printAvailableItems(BorP);
                    
                    break;
                }
                
                case 16: {
                    bOrp();
                    BorP=in.nextInt();
                    System.out.println("");
                    
                    if (BorP<1&&BorP>2) {
                        System.out.println("Sorry, The input is invalid.");
                        System.out.println("");

                        break;
                    }
                    
                    lib.printNotAvailableItems(BorP);
                    
                    break;
                }
                
                case 17: {
                    bOrp();
                    BorP = in.nextInt();
                    
                    if (BorP<1&&BorP>2) {
                        System.out.println("Sorry, The input is invalid.");
                        System.out.println("");

                        break;
                    }
                    
                    System.out.println("""
                                        Enter the specific specialization's number: 
                                        1. Basic
                                        2. Network
                                        3. Software
                                        4. AI """);
                    sp = in.nextInt();
                    System.out.println("");
                    
                    if (sp<1&&sp>4) {
                        System.out.println("Sorry, The input is invalid.");
                        System.out.println("");

                        break;
                    }
                    
                    lib.printAllAvailableItemsSpecialization(specializations[sp-1],BorP);
                    
                    break;
                }
                
                case 18: {
                    System.out.println("Enter the item's id: ");
                    num = in.nextInt();
                    System.out.println("");
                    
                    try{
                        System.out.println("Enter the first date: ( day , month ,year )");
                        int day1 = in.nextInt(), month1 = in.nextInt(), year1 = in.nextInt();
                        System.out.println("");

                        System.out.println("Enter the second date: ( day , month ,year )");
                        int day2 = in.nextInt(), month2 = in.nextInt(), year2 = in.nextInt();
                        System.out.println("");

                        lib.printBorrowersInRang(num, LocalDate.of(year1, month1, day1), LocalDate.of(year2, month2, day2));
                    }
                    
                    catch(Exception e) {
                         System.out.println("Please enter a valid date.");
                         System.out.println("");
                    }
                    
                    break;
                }
                
                case 19: {
                    System.out.println("Goodbye");
                    return;
                }
                
                default: {
                    System.out.println("Sorry, The input is invalid.");
                    System.out.println("");
                    break; 
                }
            }
            System.out.println("");
            System.out.println("_______________________________________________________________");
        }
    }
}