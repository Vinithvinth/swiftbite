package com.vinith.SwiftBite.user.dto;

public class UserResponse {
    import com.swiftbite.user.UserEntity;
    import com.swiftbite.user.enums.UserRole;
    import java.time.LocalDateTime;
    
    public record UserResponse(
        Long id,
        String fullName,
        String email,
        String phone,
        UserRole role,
        boolean active,
        LocalDateTime createdAt
    ) {
        // Static factory method — keeps mapping logic close to the DTO
        public static UserResponse from(UserEntity user) {
            return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhone(),
                user.getRole(),
                user.isActive(),
                user.getCreatedAt()
            );
        }
    }
}
