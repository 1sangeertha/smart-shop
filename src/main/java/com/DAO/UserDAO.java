//package com.DAO;
//
//import com.entity.User;
//
//public interface UserDAO {
//   public boolean userRegister(User us);
//	
//}

package com.DAO;

import com.entity.User;

public interface UserDAO {
    boolean userRegister(User us);

	User userLogin(String email, String password);
}
