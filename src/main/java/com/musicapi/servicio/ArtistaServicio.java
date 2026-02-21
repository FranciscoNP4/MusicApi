package com.musicapi.servicio;

import com.musicapi.model.Artista;
import com.musicapi.repositorio.ArtistaRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArtistaServicio {

    private final ArtistaRepositorio repository;

    public ArtistaServicio(ArtistaRepositorio repository) {
        this.repository = repository;
    }

    public Artista guardar(Artista artista) {
        return repository.guardar(artista);
    }

    public List<Artista> buscarTodos() {
        return repository.buscarTodos();
    }

    public Optional<Artista> buscarPorId(Long id) {
        return repository.buscarPorId(id);
    }

    public void eliminar(Long id) {
        repository.eliminar(id);
    }

    public Artista actualizar(Long id, Artista artista) {
        return repository.actualizar(id, artista);
    }

}
