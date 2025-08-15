package com.prueba_senasoft.auth.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.proxy.HibernateProxy;

import java.time.LocalDateTime;
import java.util.Objects;



@Getter
@Setter
@ToString
@RequiredArgsConstructor
@Entity
@Table(name = "users")
public class Users {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id_user;
        @Column(name = "name", nullable = false)
        private String name;
        @Column(name = "last_name")
        private String last_name;
        @Column(name = "email", unique = true)
        private String email;
        @Column(name = "phone_number")
        private String phoneNumber;
        @Column(name = "address")
        private String address;
        @Column
        private LocalDateTime born_date;
        @Column
        private int identification_number;
        @Column
        private String type_identification;
        @Column
        private String biologic_sex;
       @Column(nullable = false)
        private String avatar = "https://i.pinimg.com/736x/5a/29/9e/5a299e4d3df7af991eae3bd9504bb63e.jpg";
        @Column(updatable = false, insertable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
        private LocalDateTime createdAt;




        @Override
        public final boolean equals(Object o) {
            if (this == o)
                return true;
            if (o == null)
                return false;
            Class<?> oEffectiveClass = o instanceof HibernateProxy
                    ? ((HibernateProxy) o).getHibernateLazyInitializer().getPersistentClass()
                    : o.getClass();
            Class<?> thisEffectiveClass = this instanceof HibernateProxy
                    ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass()
                    : this.getClass();
            if (thisEffectiveClass != oEffectiveClass)
                return false;
            Users users = (Users) o;
            return getId_user() != null && Objects.equals(getId_user(), users.getId_user());
        }

        @Override
        public final int hashCode() {
            return this instanceof HibernateProxy
                    ? ((HibernateProxy) this).getHibernateLazyInitializer().getPersistentClass().hashCode()
                    : getClass().hashCode();
        }
}
