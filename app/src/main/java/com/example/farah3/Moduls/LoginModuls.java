package com.example.farah3.Moduls;

public class LoginModuls {
    String UserName;
    String Password;
    boolean remember;

    public LoginModuls(String userName, String password, boolean remember) {
        UserName = userName;
        Password = password;
        this.remember = remember;
    }

    public LoginModuls() {
    }
public boolean notEmpty(){
        var res=this.UserName!=null&&this.Password!=null;
        return res;
}
    public String getUserName() {
        return UserName;
    }

    public void setUserName(String userName) {
        UserName = userName;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public boolean isRemember() {
        return remember;
    }

    public void setRemember(boolean remember) {
        this.remember = remember;
    }
}
