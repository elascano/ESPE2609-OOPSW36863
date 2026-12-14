import json
import csv

from student import Student
from teacher import Teacher
from course import Course


class Operations:

    def __init__(self):
        self.students = []
        self.teachers = []
        self.courses = []

    # ---------- Buscar ----------

    def find_student(self, student_id):
        for student in self.students:
            if student.student_id == student_id:
                return student
        return None

    def find_teacher(self, teacher_id):
        for teacher in self.teachers:
            if teacher.teacher_id == teacher_id:
                return teacher
        return None

    def find_course(self, name):
        for course in self.courses:
            if course.name.lower() == name.lower():
                return course
        return None

    # ---------- Registrar ----------

    def add_student(self, name, age, student_id):
        if self.find_student(student_id) is not None:
            print("Ya existe un estudiante con ese ID.")
            return

        self.students.append(Student(name, age, student_id))
        self.save_json()
        print("Estudiante registrado correctamente.")

    def add_teacher(self, name, teacher_id):
        if self.find_teacher(teacher_id) is not None:
            print("Ya existe un profesor con ese ID.")
            return

        self.teachers.append(Teacher(name, teacher_id))
        self.save_json()
        print("Profesor registrado correctamente.")

    def add_course(self, name):
        if self.find_course(name) is not None:
            print("Ya existe un curso con ese nombre.")
            return

        self.courses.append(Course(name))
        self.save_json()
        print("Curso creado correctamente.")

    # ---------- Relacionar ----------

    def enroll_student(self, student_id, course_name):
        student = self.find_student(student_id)
        course = self.find_course(course_name)

        if student is None:
            print("Estudiante no encontrado.")
        elif course is None:
            print("Curso no encontrado.")
        elif course in student.courses:
            print("El estudiante ya está en ese curso.")
        else:
            student.enroll_course(course)
            self.save_json()
            print("Estudiante inscrito correctamente.")

    def assign_teacher(self, teacher_id, course_name):
        teacher = self.find_teacher(teacher_id)
        course = self.find_course(course_name)

        if teacher is None:
            print("Profesor no encontrado.")
        elif course is None:
            print("Curso no encontrado.")
        else:
            # si el curso ya tenía profesor, se le quita el curso
            if course.teacher is not None:
                course.teacher.courses.remove(course)

            teacher.assign_course(course)
            self.save_json()
            print("Profesor asignado correctamente.")

    # ---------- Mostrar ----------

    def show_students(self):
        for student in self.students:
            student.show_information()
            print("--------------------")

    def show_teachers(self):
        for teacher in self.teachers:
            teacher.show_information()
            print("--------------------")

    def show_courses(self):
        for course in self.courses:
            course.show_information()
            print("--------------------")

    def search_student(self, student_id):
        student = self.find_student(student_id)

        if student is not None:
            student.show_information()
        else:
            print("Estudiante no encontrado.")

    # ---------- JSON ----------

    def save_json(self):
        students_list = []
        for student in self.students:
            students_list.append({
                "name": student.name,
                "age": student.age,
                "student_id": student.student_id
            })

        teachers_list = []
        for teacher in self.teachers:
            teachers_list.append({
                "name": teacher.name,
                "teacher_id": teacher.teacher_id
            })

        courses_list = []
        for course in self.courses:
            student_ids = []
            for student in course.students:
                student_ids.append(student.student_id)

            teacher_id = None
            if course.teacher is not None:
                teacher_id = course.teacher.teacher_id

            courses_list.append({
                "name": course.name,
                "teacher_id": teacher_id,
                "student_ids": student_ids
            })

        with open("students.json", "w", encoding="utf-8") as file:
            json.dump(students_list, file, indent=4, ensure_ascii=False)

        with open("teachers.json", "w", encoding="utf-8") as file:
            json.dump(teachers_list, file, indent=4, ensure_ascii=False)

        with open("courses.json", "w", encoding="utf-8") as file:
            json.dump(courses_list, file, indent=4, ensure_ascii=False)

    def load_json(self):
        try:
            with open("students.json", "r", encoding="utf-8") as file:
                students_list = json.load(file)

            with open("teachers.json", "r", encoding="utf-8") as file:
                teachers_list = json.load(file)

            with open("courses.json", "r", encoding="utf-8") as file:
                courses_list = json.load(file)

        except FileNotFoundError:
            print("Todavía no existen archivos guardados.")
            return

        for data in students_list:
            student = Student(data["name"], data["age"], data["student_id"])
            self.students.append(student)

        for data in teachers_list:
            teacher = Teacher(data["name"], data["teacher_id"])
            self.teachers.append(teacher)

        # los cursos se cargan al final porque necesitan a los
        # estudiantes y profesores ya creados
        for data in courses_list:
            course = Course(data["name"])
            self.courses.append(course)

            teacher = self.find_teacher(data["teacher_id"])
            if teacher is not None:
                teacher.assign_course(course)

            for student_id in data["student_ids"]:
                student = self.find_student(student_id)
                if student is not None:
                    student.enroll_course(course)

    # ---------- CSV ----------

    def export_csv(self):
        with open("school.csv", "w", newline="", encoding="utf-8") as file:
            writer = csv.writer(file)

            writer.writerow(["course", "teacher", "student_id", "student_name"])

            for course in self.courses:
                teacher_name = ""
                if course.teacher is not None:
                    teacher_name = course.teacher.name

                if len(course.students) == 0:
                    writer.writerow([course.name, teacher_name, "", ""])

                for student in course.students:
                    writer.writerow([
                        course.name,
                        teacher_name,
                        student.student_id,
                        student.name
                    ])

        print("Archivo school.csv creado.")
