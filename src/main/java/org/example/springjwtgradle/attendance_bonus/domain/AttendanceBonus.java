package org.example.springjwtgradle.attendance_bonus.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.springjwtgradle.employee.domain.Employee;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "attendance_bonus")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttendanceBonus {
    @Id
    @Column(name = "bonus_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "month_year")
    private String monthYear;

    @Column(name = "work_days")
    private Integer workDays;

    @Column(name = "late_days")
    private Integer lateDays;

    @Column(name = "bonus_amount", precision = 19, scale = 2)
    private BigDecimal bonusAmount;

    @Column(name = "calculated_date")
    private LocalDate calculatedDate;

    @UuidGenerator
    @Column(name = "public_id")
    private UUID publicId;

    @ManyToOne
    @JoinColumn(name = "emp_id",referencedColumnName = "emp_id")
    private Employee emp;
}
