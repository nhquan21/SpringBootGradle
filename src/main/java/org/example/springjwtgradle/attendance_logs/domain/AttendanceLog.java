package org.example.springjwtgradle.attendance_logs.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.springjwtgradle.employee.domain.Employee;
import org.example.springjwtgradle.work_shift.domain.WorkShift;

import java.sql.Timestamp;
import java.util.UUID;

@Table(name = "attendance_logs")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttendanceLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id")
    private Long id;

    @Column(name = "log_time")
    private Timestamp logTime;

    @Column(name = "log_type")
    private String logType;

    @Column(name = "recognition_result")
    private String recognitionResult;

    @Column(name = "public_id")
    private UUID publicId;

    @ManyToOne
    @JoinColumn(name = "emp_id",referencedColumnName = "emp_id")
    private Employee emp;

    @ManyToOne
    @JoinColumn(name = "shift_id",referencedColumnName = "shift_id")
    private WorkShift workShift;

}
