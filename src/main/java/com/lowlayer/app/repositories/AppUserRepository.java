package com.lowlayer.app.repositories;


import org.springframework.data.jpa.repository.JpaRepository;

import com.lowlayer.app.model.AppUser;

public interface AppUserRepository extends JpaRepository<AppUser, Integer>{

}
