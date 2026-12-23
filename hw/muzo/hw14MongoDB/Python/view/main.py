# @author Lesly Muzo
from model import crud_operations as crud

FIELDS=("id","name","age","job","salary")
def number(prompt,kind=int):
    try: return kind(input(prompt))
    except ValueError: print("Invalid number"); return None

def main():
    while True:
        print("\n--- COSMETOLOGY EMPLOYEES ---")
        print("1 Create | 2 List | 3 Search | 4 Update | 5 Delete | 0 Exit")
        op=input("Option: ").strip()
        try:
            if op=="1":
                i=number("Id: "); age=number("Age: "); salary=number("Salary: ",float)
                if None not in (i,age,salary):
                    print("Created" if crud.create_employee({"id":i,"name":input("Name: "),"age":age,"job":input("Job: "),"salary":salary}) else "ID already exists")
            elif op=="2":
                for item in crud.get_all_employees(): print(item)
            elif op=="3":
                field=input("Field (id/name/age/job/salary): ")
                if field not in FIELDS: print("Invalid field"); continue
                value=input("Value: ")
                if field in ("id","age"): value=int(value)
                elif field=="salary": value=float(value)
                print(crud.find_employees(field,value))
            elif op=="4":
                i=number("Employee id: ")
                field=input("Field (name/age/job/salary): ")
                if i is None or field not in FIELDS[1:]: print("Invalid data"); continue
                value=input("New value: ")
                if field=="age": value=int(value)
                elif field=="salary": value=float(value)
                print("Updated" if crud.update_employee(i,{field:value}) else "Not found")
            elif op=="5":
                i=number("Employee id: ")
                if i is not None: print("Deleted" if crud.delete_employee(i) else "Not found")
            elif op=="0": break
            else: print("Invalid option")
        except Exception as e: print("Error:",e)

if __name__=="__main__": main()
