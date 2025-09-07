package com.phumlanidev.expense_tracker.service;

public interface UsersService {

  void createUser();
    void getAllUsers();
    void getUserById(Long userId);
    void updateUser(Long userId);
    void deleteUser(Long userId);
}
