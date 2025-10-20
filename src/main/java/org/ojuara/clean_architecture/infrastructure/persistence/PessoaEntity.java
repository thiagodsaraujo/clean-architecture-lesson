package org.ojuara.clean_architecture.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.*;
import org.ojuara.clean_architecture.core.enums.EnumTipoPessoa;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "pessoas") // Para não gerar tbl com nome pessoa_entity
public class PessoaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String email;

    private String cpfCnpj;

    @Enumerated(EnumType.STRING)
    private EnumTipoPessoa tipo;

}
