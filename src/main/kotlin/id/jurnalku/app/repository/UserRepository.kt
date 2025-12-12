package id.jurnalku.app.repository

import id.jurnalku.app.entity.User
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, String> {
    fun findByNis(nis: String): User?
}
