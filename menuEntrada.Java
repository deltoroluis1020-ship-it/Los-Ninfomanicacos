class menuEntrada {
  constructor() {
    this.platillos = [
      {
        id: 1,
        nombre: "Guacamole con Totopos",
        descripcion: "Aguacate fresco machacado con tomate, cebolla y cilantro.",
        precio: 85.00
      },
      {
        id: 2,
        nombre: "Ceviche de Pescado",
        descripcion: "Pescado marinado en jugo de limón con cebolla morada y pepino.",
        precio: 120.00
      },
      {
        id: 3,
        nombre: "Empanadas de Queso",
        descripcion: "Tres empanadas fritas rellenas de queso fundido, con salsa verde.",
        precio: 95.00
      },
      {
        id: 4,
        nombre: "Crema de Elote",
        descripcion: "Suave y dulce crema de granos de elote tierno con queso panela.",
        precio: 75.00
      },
      {
        id: 5,
        nombre: "Sandwich",
        descripcion: "Pan artesanal tostado con tomate picado, ajo, albahaca y aceite de oliva.",
        precio: 110.00
      }
    ];
  }
  mostrarMenu() {
    console.log("--- MENÚ DE ENTRADAS ---\n");
    this.platillos.forEach(platillo => {
      console.log(`${platillo.id}. ${platillo.nombre} | $${platillo.precio.toFixed(2)}`);
      console.log(`${platillo.descripcion}`);
      console.log("   --------------------------------------------------");
    });
  }

  tomarOrden() {
    this.mostrarMenu();
    let entradaUsuario = prompt("Por favor, mira la consola e introduce el ID del platillo que deseas ordenar (1-5):");
    let idSeleccionado = parseInt(entradaUsuario);

    let platilloElegido = this.platillos.find(platillo => platillo.id === idSeleccionado);

    if (platilloElegido) {
      console.log(`\n¡Excelente elección! Has ordenado: ${platilloElegido.nombre}`);
      console.log(`El costo es de $${platilloElegido.precio.toFixed(2)}`);
    } else {
      console.log(`\n❌ Error: El ID "${entradaUsuario}" no es válido. Por favor, recarga y elige un número del 1 al 5.`);
    }
  }
}

const miRestaurante = new MenuEntradas();

miRestaurante.tomarOrden();