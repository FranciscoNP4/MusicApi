package com.musicapi.repositorio;
import com.musicapi.model.Artista;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ArtistaRepositorio {

    private List<Artista> artistas = new ArrayList<>();
    private Long contadorId = 1L;

    public Artista guardar(Artista artista) {
        artista.setArtistaId(contadorId++);
        artistas.add(artista);
        return artista;
    }

    public List<Artista> buscarTodos() {
        return artistas;
    }

    public Optional<Artista> buscarPorId(Long id) {
        return artistas.stream()
                .filter(a -> a.getArtistaId().equals(id))
                .findFirst();
    }

    public void eliminar(Long id) {
        artistas.removeIf(a -> a.getArtistaId().equals(id));
    }

    public Artista actualizar(Long id, Artista artistaActualizado) {

        Optional<Artista> artistaOptional = buscarPorId(id);

        if (artistaOptional.isPresent()) {
            Artista artista = artistaOptional.get();
            artista.setNombre(artistaActualizado.getNombre());
            artista.setSolista(artistaActualizado.getSolista());
            artista.setGeneroPrincipal(artistaActualizado.getGeneroPrincipal());
            return artista;
        }

        return null;
    }
}
