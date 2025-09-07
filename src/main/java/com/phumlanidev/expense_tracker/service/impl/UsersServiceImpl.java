package com.phumlanidev.expense_tracker.service.impl;

import com.phumlanidev.expense_tracker.repository.UsersRepository;
import com.phumlanidev.expense_tracker.service.UsersService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UsersServiceImpl implements UsersService {

  private final UsersRepository usersRepository;

  @Override
  public void createUser() {

  }

  @Override
  public void getAllUsers() {
    log.info("Fetching all users from the database");
    usersRepository.findAll();
    log.info("Successfully fetched all users");
  }

  @Override
  public void getUserById(Long userId) {

  }

  @Override
  public void updateUser(Long userId) {

  }

  @Override
  public void deleteUser(Long userId) {

  }
}
