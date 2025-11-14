package com.example.server.config;

import com.example.server.Entity.PermissionEntity;
import com.example.server.Entity.RoleEntity;
import com.example.server.Entity.UserEntity;
import com.example.server.Enums.Permission;
import com.example.server.Enums.Role;
import com.example.server.Exception.ErrorCode;
import com.example.server.Exception.ResourceNotFoundException;
import com.example.server.Repository.PermissionRepository;
import com.example.server.Repository.RoleRepository;
import com.example.server.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.BeanDefinitionDsl;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Configuration
@Slf4j
@RequiredArgsConstructor
public class AppInitConfig {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    private final String USERNAME = "dev";
    private final String PASSWORD = "123456";
    @Bean
    ApplicationRunner init() {
        return args -> {
            log.info("Initializing application data.........");
            seedRoles();
            seedPermissions();
            seedAccount();
            log.info("Application data initialized.........");
        };
    }

    private void seedRoles(){
        if(roleRepository.count() == 0){
            log.info("Seeding roles.........");
            Set<RoleEntity> roleEntities = new HashSet<>();
            for(Role role: Role.values()){
                RoleEntity roleEntity = RoleEntity.builder()
                        .name(role.name())
                        .build();
                roleEntities.add(roleEntity);
            }
            roleRepository.saveAll(roleEntities);
        }
    }
    private void seedPermissions(){
        if(permissionRepository.count() == 0){
            log.info("Seeding permissions.........");
            Set<PermissionEntity> permissions = new HashSet<>();
            for(Permission permission : Permission.values()){
                PermissionEntity permissionEntity = PermissionEntity.builder()
                        .name(permission.name())
                        .description(permission.getDescription())
                        .build();
                permissions.add(permissionEntity);
            }
            permissionRepository.saveAll(permissions);
            RoleEntity roleAdmin = roleRepository.findByName(Role.ADMIN.name()).get();
            roleAdmin.setPermissions(permissions);

            RoleEntity roleUser = roleRepository.findByName(Role.USER.name()).get();
            Set<PermissionEntity> userPermissions = permissionRepository.findAllByNameIn(List.of(
                    Permission.USER_VIEW.toString(),
                    Permission.USER_UPDATE.toString()
            ));

            RoleEntity roleOwner = roleRepository.findByName(Role.OWNER.name()).get();
            Set<PermissionEntity> ownerPermissions = permissionRepository.findAllByNameIn(List.of(
                    Permission.USER_VIEW.toString(),
                    Permission.USER_UPDATE.toString(),
                    Permission.USER_APPROVE.toString(),
                    Permission.USER_REMOVE.toString(),
                    Permission.USER_REJECT.toString(),
                    Permission.ROLE_ASSIGN.toString()
            ));

            roleUser.setPermissions(userPermissions);

            roleOwner.setPermissions(ownerPermissions);
            roleRepository.save(roleAdmin);
            roleRepository.save(roleUser);
            roleRepository.save(roleOwner);
        }
    }

    private void seedAccount(){
        if(userRepository.count() == 0){
            log.info("Seeding account.........");

            RoleEntity devRole = roleRepository.findByName(Role.ADMIN.toString())
                    .orElseThrow(() -> new ResourceNotFoundException(ErrorCode.RESOURCE_NOT_FOUND.getMessage()));

            UserEntity user = UserEntity.builder()
                    .username(USERNAME)
                    .password(passwordEncoder.encode(PASSWORD))
                    .tokenVersion(1L)
                    .enabled(true)
                    .roles(Set.of(devRole))
                    .build();

            userRepository.save(user);
        }
    }

}