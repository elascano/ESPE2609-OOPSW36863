class Teacher:

    def __init__(self, name, teacher_id):
        self.name = name
        self.teacher_id = teacher_id
        self.courses = []

    def assign_course(self, course):
        course.teacher = self
        self.courses.append(course)

    def show_information(self):
        print("Nombre:", self.name)
        print("ID:", self.teacher_id)
        self.show_courses()

    def show_courses(self):
        print("Cursos:")

        for course in self.courses:
            print("-", course.name)
