
package com.ayman.aifashionstylist.mapper;

import com.ayman.aifashionstylist.dto.UserResponse;
import com.ayman.aifashionstylist.entity.User;

public class UserMapper {

    private UserMapper() {
    }

    public static UserResponse toResponse(User user) {

        if (user == null) {
            return null;
        }

        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getCreatedAt()
        );
    }
}
