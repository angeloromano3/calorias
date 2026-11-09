package br.com.fiap.calorias.repository;

import br.com.fiap.calorias.model.Alimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AlimentoRepository extends JpaRepository<Alimento, Long> {

    // JPQL: consulta escrita à mão, usando o nome da classe/atributos (não da tabela)
    @Query("SELECT a FROM Alimento a WHERE a.nome = :nome")
    Optional<Alimento> buscarPorNome(@Param("nome") String nome);

    @Query("SELECT a FROM Alimento a WHERE a.totalCalorias BETWEEN :minimo AND :maximo ORDER BY a.totalCalorias DESC")
    List<Alimento> listarAlimentosPorFaixaDeCalorias(
            @Param("minimo") Double minimo,
            @Param("maximo") Double maximo
    );

    // Query derivada: "find By TotalCalorias LessThan" vira WHERE total_calorias < ?
    List<Alimento> findByTotalCaloriasLessThan(Double caloria);

}