import java.util.ArrayList;

public class PersonManage {
    ArrayList<Person> list = new ArrayList<>();

    public void addPerson(Person person){
        if (list.add(person));
    }
    public void dele(String mail){
        int ind = -1;
        for (Person p : list){
            if(p.getMail().equalsIgnoreCase(mail)){
                ind = list.indexOf(p);
            }
        }
        if(ind!=-1) {
            list.remove(ind);
            System.out.println("Xoa thanh cong");
        }else {
            System.out.println("Khong tim thay");
        }
    }

    public void display(){
        for (Person p : list){
            System.out.println(p.getName());
            System.out.println(p.getMail());
            System.out.println(p.getPhone());
        }
    }
}
