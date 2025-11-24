package com.hlc.thymeleaf.controlador;

import java.util.ArrayList;
import java.util.List;

import com.hlc.thymeleaf.entidad.*;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Controlador {
	
	@GetMapping("/saluda")
	public String saludo(Model modelo) {
		String nombre = "Manuel";
		modelo.addAttribute("nombre", nombre);
		System.out.println("#####  Entra en /saluda");
		return "saludo";
	}
	
	@GetMapping("/productos")
	public String listarProductos(Model modelo) {
		List<Producto> productos = new ArrayList<Producto>();
		Producto p1 = new Producto("Manzana", 1.50, "Fruta");
		Producto p2 = new Producto("Pera", 1.50, "Fruta");
		Producto p3 = new Producto("Platano", 1.50, "Fruta");
		
		productos.add(p1);
		productos.add(p2);
		productos.add(p3);
		
		
		modelo.addAttribute("listaProductos", productos);
		
		return "lista";
	}
	
	@GetMapping("/productos/{id}")
	public String verDetallesProducto(Model modelo) {
		List<Producto> lista = (List<Producto>)modelo.getAttribute("listaProductos");
		Producto p1 = null;
		for (Producto producto : lista) {
			if(producto.nombre.equals("{id}")) {
				p1 = producto;
			}
		}
		modelo.addAttribute("producto", p1);
		return "verDetalles";
	}
	
}
