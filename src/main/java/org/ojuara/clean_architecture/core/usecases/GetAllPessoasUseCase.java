package org.ojuara.clean_architecture.core.usecases;

import org.ojuara.clean_architecture.core.entities.Pessoa;

import java.util.List;

public interface GetAllPessoasUseCase {

    public List<Pessoa> execute();
}
