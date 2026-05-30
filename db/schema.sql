CREATE TABLE courses (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255),
    description TEXT
);

CREATE TABLE teachers (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255),
    email VARCHAR(255)
);

CREATE TABLE parents (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255),
    email VARCHAR(255),
    timezone VARCHAR(100)
);

CREATE TABLE offerings (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    course_id BIGINT,
    teacher_id BIGINT,
    title VARCHAR(255),
    teacher_timezone VARCHAR(100),

    FOREIGN KEY (course_id) REFERENCES courses(id),
    FOREIGN KEY (teacher_id) REFERENCES teachers(id)
);

CREATE TABLE sessions (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    offering_id BIGINT,
    start_time TIMESTAMP,
    end_time TIMESTAMP,

    FOREIGN KEY (offering_id) REFERENCES offerings(id)
);

CREATE TABLE bookings (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    parent_id BIGINT,
    offering_id BIGINT,
    created_at TIMESTAMP,

    UNIQUE(parent_id, offering_id),

    FOREIGN KEY (parent_id) REFERENCES parents(id),
    FOREIGN KEY (offering_id) REFERENCES offerings(id)
);