package com.visitorcontrol.domain.entity.users;

import com.visitorcontrol.domain.entity.users.valueobject.Email;
import com.visitorcontrol.domain.entity.users.valueobject.Name;
import com.visitorcontrol.domain.entity.users.valueobject.Password;
import com.visitorcontrol.domain.entity.users.valueobject.Phone;
import com.visitorcontrol.domain.shared.BaseEntity;

public class User extends BaseEntity {

    private  Name name;
    private  Email email;
    private  Password password;
    private  Phone phone;

    protected User(){
        this.name = null;
        this.email = null;
        this.password = null;
        this.phone = null;
    }

    public User(Name name, Email email, Password password, Phone phone){
        super();
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
    }

    public void updateDetails(Name name, Email email, Phone phone) {
        if (name != null) {
            this.name = name;
        }
        if (email != null) {
            this.email = email;
        }
        if (phone != null) {
            this.phone = phone;
        }
    }

    public void updatePassword(Password password) {
        if (password != null) {
            this.password = password;
        }
    }

    public Name getName() {return this.name;}
    public Email getEmail() {return this.email;}
    public Password getPassword() {return this.password;}
    public Phone getPhone() {return this.phone;}
}
