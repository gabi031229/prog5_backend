-- ---------- BASE TABLES ----------

CREATE TABLE IF NOT EXISTS department (
    id SERIAL PRIMARY KEY,
    code VARCHAR(64) UNIQUE NOT NULL,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS teacher (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    office VARCHAR(255),
    department_id INTEGER NULL,
    CONSTRAINT fk_teacher_department
        FOREIGN KEY (department_id) REFERENCES department(id)
        ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS student (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL
);

CREATE TABLE IF NOT EXISTS course (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    archived BOOLEAN NOT NULL DEFAULT FALSE,
    teacher_id INTEGER NULL,
    department_id INTEGER NULL,
    CONSTRAINT fk_course_teacher
        FOREIGN KEY (teacher_id) REFERENCES teacher(id)
        ON DELETE SET NULL,
    CONSTRAINT fk_course_department
        FOREIGN KEY (department_id) REFERENCES department(id)
        ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS enrollment (
    id SERIAL PRIMARY KEY,
    student_id INTEGER NOT NULL,
    course_id INTEGER NOT NULL,
    semester VARCHAR(32) NOT NULL,
    status VARCHAR(32) NOT NULL,
    grade INTEGER NULL,

    CONSTRAINT fk_enr_student
        FOREIGN KEY (student_id) REFERENCES student(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_enr_course
        FOREIGN KEY (course_id) REFERENCES course(id)
        ON DELETE CASCADE,

    CONSTRAINT uq_enrollment_student_course_semester
        UNIQUE (student_id, course_id, semester)
);

-- ---------- NEW: CLASSROOM / LESSON / ATTENDANCE ----------

CREATE TABLE IF NOT EXISTS classroom (
    id SERIAL PRIMARY KEY,
    code VARCHAR(64) UNIQUE NOT NULL,
    building VARCHAR(255),
    capacity INTEGER
);

CREATE TABLE IF NOT EXISTS lesson (
    id SERIAL PRIMARY KEY,
    course_id INTEGER NOT NULL,
    teacher_id INTEGER NULL,
    classroom_id INTEGER NULL,
    type VARCHAR(32) NOT NULL,
    start_time TIMESTAMPTZ NOT NULL,
    end_time TIMESTAMPTZ NOT NULL,
    topic VARCHAR(255),

    CONSTRAINT fk_lesson_course
        FOREIGN KEY (course_id) REFERENCES course(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_lesson_teacher
        FOREIGN KEY (teacher_id) REFERENCES teacher(id)
        ON DELETE SET NULL,

    CONSTRAINT fk_lesson_classroom
        FOREIGN KEY (classroom_id) REFERENCES classroom(id)
        ON DELETE SET NULL
);

CREATE INDEX IF NOT EXISTS idx_lesson_course_start ON lesson(course_id, start_time);

CREATE TABLE IF NOT EXISTS attendance (
    id SERIAL PRIMARY KEY,
    student_id INTEGER NOT NULL,
    lesson_id INTEGER NOT NULL,
    status VARCHAR(32) NOT NULL,
    note VARCHAR(255),

    CONSTRAINT fk_att_student
        FOREIGN KEY (student_id) REFERENCES student(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_att_lesson
        FOREIGN KEY (lesson_id) REFERENCES lesson(id)
        ON DELETE CASCADE,

    CONSTRAINT uq_attendance_student_lesson
        UNIQUE (student_id, lesson_id)
);

-- ---------- DEMO DATA ----------

INSERT INTO department (code, name) VALUES
('MIK-IT', 'Informatikai Intézet'),
('MIK-MATH', 'Matematikai Intézet')
ON CONFLICT (code) DO NOTHING;

INSERT INTO teacher (name, email, office, department_id) VALUES
('Dr. Kóbor Kázmér', 'kazmer.kobor@mik.pte.demo.hu', 'A/12', (SELECT id FROM department WHERE code='MIK-IT')),
('Dr. Minta Mária', 'maria.minta@mik.pte.demo.hu', 'B/07', (SELECT id FROM department WHERE code='MIK-MATH'))
ON CONFLICT (email) DO NOTHING;

INSERT INTO student (name, email) VALUES
('Teszt Teodor', 'test.teodor@mik.pte.demo.hu'),
('Teszt Teobald', 'test.teobald@mik.pte.demo.hu'),
('Teszt Tamerlán', 'test.tamerlan@mik.pte.demo.hu')
ON CONFLICT (email) DO NOTHING;

INSERT INTO course (name, archived, teacher_id, department_id) VALUES
('Munkavédelmi ismeretek', FALSE,
 (SELECT id FROM teacher WHERE email='kazmer.kobor@mik.pte.demo.hu'),
 (SELECT id FROM department WHERE code='MIK-IT')),
('Vállalkozói alapismeretek', FALSE,
 (SELECT id FROM teacher WHERE email='maria.minta@mik.pte.demo.hu'),
 (SELECT id FROM department WHERE code='MIK-MATH'))
ON CONFLICT DO NOTHING;

INSERT INTO enrollment (student_id, course_id, semester, status, grade) VALUES
(
  (SELECT id FROM student WHERE email='test.teodor@mik.pte.demo.hu'),
  (SELECT id FROM course WHERE name='Munkavédelmi ismeretek'),
  '2025/26/1',
  'ENROLLED',
  NULL
)
ON CONFLICT ON CONSTRAINT uq_enrollment_student_course_semester DO NOTHING;

INSERT INTO classroom (code, building, capacity) VALUES
('A-212', 'MIK', 40),
('B-107', 'MIK', 25)
ON CONFLICT (code) DO NOTHING;

INSERT INTO lesson (course_id, teacher_id, classroom_id, type, start_time, end_time, topic) VALUES
(
  (SELECT id FROM course WHERE name='Munkavédelmi ismeretek'),
  (SELECT id FROM teacher WHERE email='kazmer.kobor@mik.pte.demo.hu'),
  (SELECT id FROM classroom WHERE code='A-212'),
  'LECTURE',
  '2026-01-05T08:00:00+01:00',
  '2026-01-05T09:30:00+01:00',
  'Bevezetés, követelmények'
)
ON CONFLICT DO NOTHING;

INSERT INTO attendance (student_id, lesson_id, status, note) VALUES
(
  (SELECT id FROM student WHERE email='test.teodor@mik.pte.demo.hu'),
  (SELECT id FROM lesson ORDER BY id DESC LIMIT 1),
  'PRESENT',
  NULL
)
ON CONFLICT ON CONSTRAINT uq_attendance_student_lesson DO NOTHING;
