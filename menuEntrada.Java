const menuEntrada = [
  {
    id: 1,
    nombre: "Guacamole con Totopos",
    descripcion: "Aguacate fresco machacado con tomate, cebolla, cilantro y un toque de limón, servido con crujientes totopos de maíz.",
    precio: 85.00
  },
  {
    id: 2,
    nombre: "Ceviche de Pescado",
    descripcion: "Pescado marinado en jugo de limón con cebolla morada, pepino, cilantro y chile serrano.",
    precio: 120.00
  },
  {
    id: 3,
    nombre: "Empanadas de Queso",
    descripcion: "Tres empanadas fritas rellenas de queso fundido, acompañadas de salsa verde casera.",
    precio: 95.00
  },
  {
    id: 4,
    nombre: "Crema de Elote",
    descripcion: "Suave y dulce crema de granos de elote tierno, decorada con queso panela y chile en polvo.",
    precio: 75.00
  },
  {
    id: 5,
    nombre: "Sandwich",
    descripcion: "Rebanadas de pan artesanal tostado, cubiertas con tomate picado, ajo, albahaca fresca y aceite de oliva.",
    precio: 110.00
  }
];

function mostrarMenu(menu) {
  console.log("--- MENÚ DE ENTRADAS --- \n");
  
  menu.forEach(platillo => {
    console.log(`${platillo.id}. ${platillo.nombre} | $${platillo.precio.toFixed(2)}`);
    console.log(`${platillo.descripcion}`);
    console.log("   --------------------------------------------------");
  });
}
mostrarMenu(menuEntradas);