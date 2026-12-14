from operations import Operations


def main():

    ops = Operations()
    ops.load_json()
    bandera = True

    while bandera:

        print("\n===== SISTEMA UNIVERSITARIO =====")
        print("1. Registrar estudiante")
        print("2. Registrar profesor")
        print("3. Crear curso")
        print("4. Inscribir estudiante en curso")
        print("5. Asignar profesor a curso")
        print("6. Mostrar estudiantes")
        print("7. Mostrar profesores")
        print("8. Mostrar cursos")
        print("9. Buscar estudiante por ID")
        print("10. Exportar CSV")
        print("0. Salir")

        try:
            option = int(input("Seleccione una opción: "))
        except ValueError:
            print("Debe ingresar un número.")
            continue

        if option == 1:
            name = input("Ingrese el nombre: ")
            try:
                age = int(input("Ingrese la edad: "))
            except ValueError:
                print("La edad debe ser un número.")
                continue
            student_id = input("Ingrese el ID: ")
            ops.add_student(name, age, student_id)

        elif option == 2:
            name = input("Ingrese el nombre: ")
            teacher_id = input("Ingrese el ID: ")
            ops.add_teacher(name, teacher_id)

        elif option == 3:
            name = input("Ingrese el nombre del curso: ")
            ops.add_course(name)

        elif option == 4:
            student_id = input("ID del estudiante: ")
            course_name = input("Nombre del curso: ")
            ops.enroll_student(student_id, course_name)

        elif option == 5:
            teacher_id = input("ID del profesor: ")
            course_name = input("Nombre del curso: ")
            ops.assign_teacher(teacher_id, course_name)

        elif option == 6:
            ops.show_students()

        elif option == 7:
            ops.show_teachers()

        elif option == 8:
            ops.show_courses()

        elif option == 9:
            student_id = input("Ingrese el ID del estudiante a buscar: ")
            ops.search_student(student_id)

        elif option == 10:
            ops.export_csv()

        elif option == 0:
            bandera = False
            print("Saliendo del sistema...")

        else:
            print("Opción inválida.")


if __name__ == "__main__":
    main()
