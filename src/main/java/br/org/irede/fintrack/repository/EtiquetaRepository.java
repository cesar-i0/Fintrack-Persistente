package br.org.irede.fintrack.repository;

import br.org.irede.fintrack.model.Etiqueta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtiquetaRepository extends JpaRepository<Etiqueta, Long> {
    
}
