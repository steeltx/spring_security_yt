package com.example.security_app;

import com.example.security_app.model.Permission;
import com.example.security_app.model.Role;
import com.example.security_app.model.RoleEnum;
import com.example.security_app.model.User;
import com.example.security_app.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.Set;

@SpringBootApplication
public class SecurityAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(SecurityAppApplication.class, args);
	}

	@Bean
	CommandLineRunner init(UserRepository userRepository){
		return args -> {
			Permission createPermission = Permission.builder().name("CREATE").build();
			Permission readPermission = Permission.builder().name("READ").build();
			Permission updatePermission = Permission.builder().name("UPDATE").build();
			Permission deletePermission = Permission.builder().name("DELETE").build();
			Permission refactorPermission = Permission.builder().name("REFACTOR").build();

			Role roleAdmin = Role.builder()
					.roleEnum(RoleEnum.ADMIN)
					.permissions(Set.of(createPermission, readPermission, updatePermission, deletePermission))
					.build();
			Role roleUser = Role.builder()
					.roleEnum(RoleEnum.USER)
					.permissions(Set.of(createPermission, readPermission))
					.build();
			Role roleInvited = Role.builder()
					.roleEnum(RoleEnum.INVITED)
					.permissions(Set.of(readPermission))
					.build();
			Role roleDeveloper = Role.builder()
					.roleEnum(RoleEnum.DEVELOPER)
					.permissions(Set.of(createPermission, readPermission, updatePermission, deletePermission,refactorPermission))
					.build();

			User user1 = User.builder()
					.username("user1")
					.password("$2a$10$BVOr7iHOLyifaHkd.tUfDOTuv/SNpb2kKPdnwsKvKobPEwDRwrlI2")
					.isEnabled(true)
					.accountNoExpired(true)
					.accountNoLocked(true)
					.credentialNoExpired(true)
					.role(Set.of(roleAdmin))
					.build();

			User user2 = User.builder()
					.username("user2")
					.password("$2a$10$BVOr7iHOLyifaHkd.tUfDOTuv/SNpb2kKPdnwsKvKobPEwDRwrlI2")
					.isEnabled(true)
					.accountNoExpired(true)
					.accountNoLocked(true)
					.credentialNoExpired(true)
					.role(Set.of(roleUser))
					.build();

			User user3 = User.builder()
					.username("user3")
					.password("$2a$10$BVOr7iHOLyifaHkd.tUfDOTuv/SNpb2kKPdnwsKvKobPEwDRwrlI2")
					.isEnabled(true)
					.accountNoExpired(true)
					.accountNoLocked(true)
					.credentialNoExpired(true)
					.role(Set.of(roleInvited))
					.build();

			User user4 = User.builder()
					.username("user4")
					.password("$2a$10$BVOr7iHOLyifaHkd.tUfDOTuv/SNpb2kKPdnwsKvKobPEwDRwrlI2")
					.isEnabled(true)
					.accountNoExpired(true)
					.accountNoLocked(true)
					.credentialNoExpired(true)
					.role(Set.of(roleDeveloper))
					.build();

			userRepository.saveAll(List.of(user1, user2, user3, user4));
		};
	}

}
