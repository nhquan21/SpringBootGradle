CREATE TABLE employees (
                           emp_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                           emp_name VARCHAR(100),
                           position VARCHAR(100),
                           base_salary DECIMAL(12,2),
                           public_id UUID NOT NULL
);
CREATE TABLE work_shifts (
                             shift_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                             shift_name VARCHAR(100),
                             start_time TIME,
                             end_time TIME,
                             public_id UUID NOT NULL
);
CREATE TABLE attendance (
                            attendance_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            emp_id BIGINT NOT NULL,
                            work_date DATE NOT NULL,
                            shift_id BIGINT NOT NULL,
                            check_in TIME,
                            check_out TIME,
                            status VARCHAR(50),
                            public_id UUID NOT NULL UNIQUE,
                            FOREIGN KEY (emp_id) REFERENCES employees(emp_id),
                            FOREIGN KEY (shift_id) REFERENCES work_shifts(shift_id),
                            CONSTRAINT uq_attendance UNIQUE (emp_id, work_date, shift_id)

);

--                             CONSTRAINT chk_status CHECK (
--                                 status IN (
--                                            'Đúng giờ',
--                                            'Đi trễ',
--                                            'Về sớm',
--                                            'Nghỉ phép',
--                                            'Nghỉ không phép'
--                                     )
--

CREATE TABLE attendance_logs (
                                 log_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                 emp_id BIGINT NOT NULL,
                                 shift_id BIGINT NOT NULL,
                                 log_time TIMESTAMP NOT NULL,
                                 log_type VARCHAR(20) NOT NULL, -- CHECK_IN / CHECK_OUT
                                 recognition_result VARCHAR(20), -- MATCH / FAIL
                                 public_id UUID NOT NULL UNIQUE,
                                 FOREIGN KEY (emp_id) REFERENCES employees(emp_id),
                                 FOREIGN KEY (shift_id) REFERENCES work_shifts(shift_id)
);

CREATE TABLE leave_requests (
                                leave_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                emp_id BIGINT NOT NULL,
                                start_date DATE NOT NULL,
                                end_date DATE NOT NULL,
                                leave_type VARCHAR(50), -- Có phép / Không phép
                                reason TEXT,
                                public_id UUID NOT NULL UNIQUE,
                                FOREIGN KEY (emp_id) REFERENCES employees(emp_id)
);

CREATE TABLE attendance_bonus_rules (
                                        rule_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                        min_work_days INT,
                                        max_late_days INT,
                                        public_id UUID NOT NULL,
                                        bonus_amount DECIMAL(12,2)
);

CREATE TABLE attendance_bonus (
                                  bonus_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                  emp_id BIGINT NOT NULL,
                                  month_year VARCHAR(7) NOT NULL, -- YYYY-MM
                                  work_days INT,
                                  late_days INT,
                                  bonus_amount DECIMAL(12,2),
                                  calculated_date DATE,
                                  public_id UUID NOT NULL UNIQUE,
                                  FOREIGN KEY (emp_id) REFERENCES employees(emp_id),
                                  CONSTRAINT uq_bonus UNIQUE (emp_id, month_year)
);

CREATE TABLE users (
                       user_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       username VARCHAR(50) UNIQUE NOT NULL,
                       password VARCHAR(255) NOT NULL,
                       role VARCHAR(20) NOT NULL, -- ADMIN / EMPLOYEE
                       email VARCHAR(255) NOT NULL,
                       emp_id BIGINT,
                       public_id UUID NOT NULL UNIQUE,
                       FOREIGN KEY (emp_id) REFERENCES employees(emp_id)
);

CREATE TABLE face_profiles (
                               face_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                               emp_id BIGINT UNIQUE,
                               face_encoding TEXT,        -- vector khuôn mặt
                               created_at TIMESTAMP,
                               public_id UUID NOT NULL,
                               FOREIGN KEY (emp_id) REFERENCES employees(emp_id)
);

-- INSERT INTO work_shifts VALUES
--     (1, 'Hành chính', '08:00', '17:00');
-- INSERT INTO employees VALUES
--                           (301, 'Nguyễn Văn G', 'Nhân viên', 10000000),
--                           (302, 'Trần Thị H', 'Nhân viên', 11000000);
-- INSERT INTO attendance_bonus_rules VALUES
--                                        (1, 22, 0, 1000000),
--                                        (2, 20, 2, 700000),
--                                        (3, 18, 4, 300000);
