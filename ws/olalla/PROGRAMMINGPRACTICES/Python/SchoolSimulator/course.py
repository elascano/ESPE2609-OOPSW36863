class Course:

    def __init__(self, name):
        self.name = name
        self.students = []
        self.teacher = None

    def add_students(self, student):
        self.students.append(student)

    def show_information(self):
        print("Curso:", self.name)
        self.show_teacher()
        self.show_students()

    def show_students(self):
        print("Estudiantes:")

        for student in self.students:
            print("-", student.name)

    def show_teacher(self):
        if self.teacher is not None:
            print("Profesor:", self.teacher.name)
        else:
            print("Profesor: sin asignar")
