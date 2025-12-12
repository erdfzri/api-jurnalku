package id.jurnalku.app.entity

import id.jurnalku.app.enumerations.Grade
import jakarta.persistence.*

@Entity
@Table(name = "users")
data class User(

    @Id
    @Column(name = "nis", nullable = false, unique = true)
    val nis: String,   // dijadikan primary key

    @Column(name = "name", nullable = false)
    val name: String,

    @Enumerated(EnumType.STRING)
    @Column(name = "grade", nullable = false)
    val grade: Grade,

    @Column(name = "rombel", nullable = false)
    val rombel: String,

    @Column(name = "photo_profile")
    val photoProfile: String? = null,

    @Column(name = "password", nullable = false)
    val password: String
)
