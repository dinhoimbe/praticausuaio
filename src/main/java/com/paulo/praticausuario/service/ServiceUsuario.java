package com.paulo.praticausuario.service;


import com.paulo.praticausuario.dto.DtoUsuario;
import com.paulo.praticausuario.model.EntityUsuario;
import com.paulo.praticausuario.repository.RepositoryUsuario;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ServiceUsuario {

    private final RepositoryUsuario usuario;

    public ServiceUsuario(RepositoryUsuario usuario) {
        this.usuario = usuario;
    }


    public List<DtoUsuario> crearUsuarios(List<DtoUsuario> dtos) {
        List<DtoUsuario> resultado = new ArrayList<>();

        for (DtoUsuario dto : dtos) {
            EntityUsuario entity = new EntityUsuario(dto.getEdad(), dto.getNombre());
            usuario.save(entity);
            resultado.add(dto);
        }

        return resultado;
    }

    public List<DtoUsuario> obtenerUsuarios() {
        List<EntityUsuario> entities = usuario.findAll();

        List<DtoUsuario> dtos = new ArrayList<>();

        for (EntityUsuario entity : entities) {
            DtoUsuario dto = new DtoUsuario(
                    entity.getNombre(),
                    entity.getEdad()
            );
            dtos.add(dto);
        }

        return dtos;
    }

    public void eliminarUsuario(Long id) {
        usuario.deleteById(id);
    }

    public DtoUsuario actualizarUsuario(Long id, DtoUsuario dto) {
        EntityUsuario entity = usuario.findById(id).orElse(null);

        if (entity == null) {
            return null;
        }

        entity.setNombre(dto.getNombre());
        entity.setEdad(dto.getEdad());

        usuario.save(entity);

        return new DtoUsuario(entity.getNombre(), entity.getEdad());
    }

}
