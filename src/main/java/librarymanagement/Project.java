package librarymanagement;

import java.util.ArrayList;
public class Project extends Item{
    private final int academicYear;
    private ArrayList<String> team=new ArrayList<>();
    private final int numOfMembers;
    
    public Project(int academicYear,int numOfMembers, String address, int yearOfPublication, String specialization,String[] names) {
        super(address, yearOfPublication, specialization);
        this.academicYear = academicYear;
        this.numOfMembers=numOfMembers;
        addMembers(names,numOfMembers);
    }
    
//    لاضافة اعضاء الفريق
    private void addMembers(String[] names,int n)
    {
        for (int i=0;i<n;i++) {
            team.add(names[i]);
        }
    } 

//    لارجاع السنة الدراسية
    public int getAcademicYear() {
        return academicYear;
    }
    
//    لطباعة معلومات المشروع
    @Override
    public void printInfo() {    
        System.out.printf("""
                            Project's :
                            id: %d , address: %s
                            year of publication: %d , specialization: %s
                            academic Year : %d
                            the team :
                            """,id,address,yearOfPublication,specialization,academicYear);
        for (String x:team) {
            System.out.println("      "+x);
        }
        System.out.println("");
    }
}

