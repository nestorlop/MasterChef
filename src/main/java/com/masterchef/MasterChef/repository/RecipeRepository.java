package com.masterchef.MasterChef.repository;

import com.masterchef.MasterChef.model.entity.Recipe;
import com.masterchef.MasterChef.model.entity.enums.ChefType;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecipeRepository extends MongoRepository<Recipe, String> {
    
    List<Recipe> findByTipo(ChefType tipo);

    List<Recipe> findByTemporada(Integer temporada);
    
    @Query("{ 'ingredientes': { $regex: ?0, $options: 'i' } }")
    List<Recipe> findByIngredienteContaining(String ingrediente);
    
    Optional<Recipe> findByConsecutivo(Long consecutivo);
    
    Optional<Recipe> findTopByOrderByConsecutivoDesc();
}