package com.tadinhos.fitclass.domain.user;

import com.tadinhos.fitclass.domain.address.Address;
import com.tadinhos.fitclass.domain.gymowner.GymOwner;
import com.tadinhos.fitclass.domain.gymrat.GymRat;
import com.tadinhos.fitclass.domain.personal.Personal;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

@Entity(name = "User")
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User implements UserDetails {
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (this instanceof GymRat) {
            return List.of(new SimpleGrantedAuthority("GYM_RAT"));
        } else if (this instanceof Personal) {
            return List.of(new SimpleGrantedAuthority("PERSONAL"));
        } else if (this instanceof GymOwner) {
            return List.of(new SimpleGrantedAuthority("GYM_OWNER"));
        }

        return List.of();
    }

    @Override
    public String getUsername() {
        return this.name;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;
    private String phoneNumber;
    private String cpf;
    private char gender;
    @Column(name = "birthdate")
    private LocalDate birthDate;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private Address address;

    public User(String name, String email, String password, String phoneNumber, String cpf, char gender, LocalDate birthDate, Address address) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.cpf = cpf;
        this.gender = gender;
        this.birthDate = birthDate;
        this.address = address;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
