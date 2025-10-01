package org.example;

import java.util.Set;

public class Employee {
    private int eid;
    private String ename;
//    private Set<String> defaultemployee;
    private Set<Account> defaultAccount;

    public Employee(){
    }
//    public Employee(Set<String> defaultemployee){
//        this.defaultemployee=defaultemployee;
//    }
public Employee(Set<Account> defaultAccount){
    super();
    this.defaultAccount=defaultAccount;
}

    public int getEid() {
        return eid;
    }

    public String getEname() {
        return ename;
    }

    public void setEid(int eid) {
        this.eid = eid;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

//    public Set<String> getDefaultemployee() {
//        return defaultemployee;
//    }
//
//    public void setDefaultemployee(Set<String> defaultemployee) {
//        this.defaultemployee = defaultemployee;
//    }
public Set<Account> getdefaultAccount() {
    return defaultAccount;
}

    public void setdefaultAccount(Set<Account> defaultAccount) {
        this.defaultAccount = defaultAccount;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "eid=" + eid +
                ", ename='" + ename + '\'' +
//                ", defaultemployee=" + defaultemployee +
                ", defaultAccount=" + defaultAccount +

                '}';
    }
}
