package com.app.quizone_backend.security;

import com.app.quizone_backend.entity.Users;
import com.app.quizone_backend.entity.UsersRole;
import com.app.quizone_backend.enums.RoleType;
import com.app.quizone_backend.exception.NotFoundException;
import com.app.quizone_backend.exception.UnauthorizedException;
import org.springframework.stereotype.Component;

@Component
public class RoleCheckUtil {

    public void checkRoleForQuizCreation(Users user) throws UnauthorizedException{
        UsersRole usersRole = user.getUsersRole();

        if (usersRole == null){
            throw new NotFoundException(NotFoundException.NotFound.USER_HAS_NO_ANY_ROLE);
        }

        if (usersRole.getRole().getRoleName().equals(RoleType.USER.name())){
            throw new UnauthorizedException(UnauthorizedException.Unauthorized.USER_HAS_NO_REQUIRED_ROLE);
        }
    }
}
