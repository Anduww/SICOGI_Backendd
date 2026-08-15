package com.sicogi.controller;

import com.sicogi.model.Item;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Controlador REST para el módulo de gestión de elementos de SICOGI.
 * Proporciona endpoints para operaciones CRUD de acuerdo con la historia de usuario.
 * 
 * @author Wilmer Andrés Madroñero López
 */
@RestController
@RequestMapping("/api/v1/items")
@CrossOrigin(origins = "*")
public class ItemController {

    private final List<Item> listaItems = new ArrayList<>();

    public ItemController() {
        listaItems.add(new Item("1", "Elemento Base A", "Registro inicial de control", 10));
        listaItems.add(new Item("2", "Elemento Base B", "Registro de prueba de módulo", 25));
    }

    @GetMapping
    public List<Item> obtenerTodos() {
        return listaItems;
    }

    @PostMapping
    public Item crearItem(@RequestBody Item nuevoItem) {
        listaItems.add(nuevoItem);
        return nuevoItem;
    }
}
