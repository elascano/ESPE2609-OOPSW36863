class ConsolaView:
    def mostrar_mensaje(self, mensaje):
        print(f"\n[INFO]: {mensaje}")

    # Polimorfismo en acción: cada hijo ejecuta su versión de obtener_especificaciones()
    def mostrar_inventario(self, productos):
        print("\n=== INVENTARIO ACTUAL ===")
        if not productos:
            print("No hay productos registrados.")
            return
        for prod in productos:
            print(f"ID: {prod._id} -> {prod.obtener_especificaciones()}")
        print("=========================\n")
