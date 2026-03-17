package org.example.springjwtgradle.face_profile.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.springjwtgradle.employee.domain.Employee;

import java.sql.Timestamp;
import java.util.UUID;

@Table(name = "face_profiles")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FaceProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "face_id")
    private Long id;

    @Column(name = "face_encoding")
    private String encoding;

    @Column(name = "created_at")
    private Timestamp createdAt;

    @Column(name = "public_id")
    private UUID publicId;

    @OneToOne
    @JoinColumn(name = "emp_id",referencedColumnName = "emp_id")
    private Employee employee;
}
