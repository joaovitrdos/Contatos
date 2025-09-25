package com.contatos.Contatos.Repository;


import com.contatos.Contatos.Entity.ContatoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContatoRepository extends JpaRepository<ContatoEntity, Long>  {
}
