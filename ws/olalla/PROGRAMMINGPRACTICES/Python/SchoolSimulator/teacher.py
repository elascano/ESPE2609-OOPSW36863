class Teacher:
    def __init__(self, name, teacher_id):
        self.name = name
        self.teacher_id = teacher_id
        self.courses = []

    def assign_course(self, course):
        course.teacher = self
        self.courses.append(course)

    def show_courses(self):
        print("Cursos del profesor:", self.name)

        for course in self.courses:
            print(course.name)