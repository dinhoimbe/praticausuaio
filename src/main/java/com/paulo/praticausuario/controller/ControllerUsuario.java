package com.paulo.praticausuario.controller;

import com.paulo.praticausuario.dto.DtoUsuario;
import com.paulo.praticausuario.service.ServiceUsuario;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ControllerUsuario {

    private ServiceUsuario serviceUsuario;

    public ControllerUsuario(ServiceUsuario serviceUsuario) {

        this.serviceUsuario = serviceUsuario;
    }

    @GetMapping("/usuarios")
    public List<DtoUsuario> obtenerUsuarios() {

        return serviceUsuario.obtenerUsuarios();
    }

    /* @GetMapping
    public Optional<List<DtoUsuario>> obtenerUsuarios() {
    return service.obtenerUsuarios();
    }*/

    @PostMapping("/usuarios/lote")
    public List<DtoUsuario> crearUsuarios(@RequestBody List<DtoUsuario> dtos) {
        return serviceUsuario.crearUsuarios(dtos);
    }


    @DeleteMapping("/usuarios/{id}")
    public void eleminiarUsuario(@PathVariable Long id){
            serviceUsuario.eliminarUsuario(id     );
    }

    @PutMapping("/usuarios/{id}")
    public DtoUsuario updateUsuario(@PathVariable Long id, @RequestBody DtoUsuario dto){
        return serviceUsuario.actualizarUsuario(id, dto);

    }






}
