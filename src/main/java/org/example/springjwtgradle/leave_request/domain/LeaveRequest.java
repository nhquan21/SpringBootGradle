package org.example.springjwtgradle.leave_request.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.springjwtgradle.employee.domain.Employee;

import java.time.LocalDate;
import java.util.UUID;

@Table(name = "leave_requests")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeaveRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "leave_id")
    private Long id;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "leave_type")
    private String leaveType;

    @Column(name = "reason")
    private String reason;

    @Column(name = "public_id")
    private UUID publicId;

    @ManyToOne
    @JoinColumn(name = "emp_id",referencedColumnName = "emp_id")
    private Employee employee;

}
