package org.example.springjwtgradle.attendance_bonus_rules.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.util.UUID;

@Table(name = "attendance_bonus_rules")
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceBonusRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rule_id")
    private Long id;

    @Column(name = "min_work_days")
    private Integer minWorkDay;

    @Column(name = "max_late_days")
    private Integer maxWorkDay;

    @Column(name = "bonus_amount", precision = 19, scale = 2)
    private BigDecimal bonusAmount;

    @UuidGenerator
    @Column(name = "public_id")
    private UUID publicId;
}
