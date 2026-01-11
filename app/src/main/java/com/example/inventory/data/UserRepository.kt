package com.example.inventory.data

interface UserRepository {
    suspend fun insertUser(user: User)
    // Puedes agregar más funciones si necesitas (ej: getUser)
}

class OfflineUserRepository(private val userDao: UserDao) : UserRepository {
    override suspend fun insertUser(user: User) = userDao.insert(user)
}