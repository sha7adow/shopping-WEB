package com.leshop.shopping.Service_recommend;

import com.leshop.shopping.Dao.sign.SignUp_interface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class SignUpService {
    @Autowired private SignUp_interface signUp_interface;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public int signUp(String username,String password){
        String encodedPassword = passwordEncoder.encode(password);
        return signUp_interface.signUp(username,encodedPassword);
    }
}
