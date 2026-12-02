package com.ada.biblioteca.service;

import com.ada.biblioteca.domain.CategoriaLivro;
import org.springframework.stereotype.Service;

/**
 * Motor de cálculo de multa por atraso na devolução de livros.
 *
 * <p><b>ATIVIDADE EM TDD (Seção 11 da Especificação):</b>
 * Construa esta classe utilizando ciclos <b>Red → Green → Refactor</b> atingindo
 * 100% de Line Coverage e 100% de Branch Coverage no JaCoCo.
 *
 * <p>Regras de negócio:
 * <ol>
 *     <li>Validações: {@code diasAtraso < 0}, {@code categoria == null} ou {@code valorReposicao <= 0}
 *         devem lançar {@link IllegalArgumentException};</li>
 *     <li>Carência: até 2 dias de atraso ({@code diasAtraso <= 2}) a multa é {@code R$ 0,00};</li>
 *     <li>Tarifa diária (acima de 2 dias): {@code COMUM = R$ 2,00/dia}, {@code TECNICO = R$ 4,00/dia},
 *         {@code RARO = R$ 10,00/dia};</li>
 *     <li>Desconto estudante: 50% de desconto se {@code leitorEstudante == true} e {@code categoria != RARO};</li>
 *     <li>Teto máximo: a multa nunca pode ultrapassar 100% do {@code valorReposicao} do livro;</li>
 *     <li>Arredondamento: resultado arredondado para 2 casas decimais.</li>
 * </ol>
 */
@Service
public class CalculadoraMultaAtrasoService {

    public double calcularMulta(
            long diasAtraso,
            CategoriaLivro categoria,
            double valorReposicao,
            boolean leitorEstudante
    ) {
        throw new UnsupportedOperationException(
                "TODO: Implementar usando TDD (Red -> Green -> Refactor) conforme a Seção 11 da especificação."
        );
    }
}
