package com.masterchef.MasterChef.Service;

import com.masterchef.MasterChef.model.dto.Request.RecipeRequest;
import com.masterchef.MasterChef.model.dto.Response.RecipeResponse; 
import com.masterchef.MasterChef.model.entity.Recipe;
import com.masterchef.MasterChef.model.entity.enums.ChefType;
import com.masterchef.MasterChef.repository.RecipeRepository;
import com.masterchef.MasterChef.mapper.ReceipeMapper;
import com.masterchef.MasterChef.exception.RecipeNotFoundException;
import com.masterchef.MasterChef.exception.ValidationException;
import com.masterchef.MasterChef.exception.ConflictException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class RecipeService {
    
    private final RecipeRepository recipeRepository;
    private final ReceipeMapper recipeMapper;
    
    public RecipeResponse createRecipe(RecipeRequest request, ChefType type) {
        try {
            // Validar temporada para participantes
            if (type == ChefType.PARTICIPANT && request.getTemporada() == null) {
                throw new ValidationException("La temporada es obligatoria para participantes");
            }

            Recipe recipe = recipeMapper.toEntity(request, type);
            recipe.setConsecutivo(generarConsecutivo());
            
            log.info("Creando receta: {}", recipe.getTitulo());
            Recipe savedRecipe = recipeRepository.save(recipe);
            return recipeMapper.toResponse(savedRecipe);
            
        } catch (DuplicateKeyException e) {
            log.error("Error de duplicado al crear receta: {}", e.getMessage());
            throw new ConflictException("Ya existe una receta con ese consecutivo");
        }
    }
    
    private Long generarConsecutivo() {
        return recipeRepository.findTopByOrderByConsecutivoDesc()
                .map(recipe -> recipe.getConsecutivo() + 1)
                .orElse(1L);
    }
    
    public List<RecipeResponse> getAllRecipes() {
        log.debug("Obteniendo todas las recetas");
        return recipeRepository.findAll().stream()
                .map(recipeMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    public RecipeResponse getRecipeById(String id) {
        log.debug("Buscando receta por ID: {}", id);
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new RecipeNotFoundException(id));
        return recipeMapper.toResponse(recipe);
    }

    public RecipeResponse getRecipeByConsecutivo(Long consecutivo) {
        log.debug("Buscando receta por consecutivo: {}", consecutivo);
        Recipe recipe = recipeRepository.findByConsecutivo(consecutivo)
                .orElseThrow(() -> new RecipeNotFoundException(consecutivo));
        return recipeMapper.toResponse(recipe);
    }

    public List<RecipeResponse> getRecipesByTipo(ChefType tipo) {
        log.debug("Buscando recetas por tipo: {}", tipo);
        return recipeRepository.findByTipo(tipo).stream()
                .map(recipeMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<RecipeResponse> getRecipesByTemporada(Integer temporada) {
        log.debug("Buscando recetas por temporada: {}", temporada);
        return recipeRepository.findByTemporada(temporada).stream()
                .map(recipeMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<RecipeResponse> getRecipesByIngrediente(String ingrediente) {
        log.debug("Buscando recetas por ingrediente: {}", ingrediente);
        return recipeRepository.findByIngredienteContaining(ingrediente).stream()
                .map(recipeMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    public void deleteRecipe(String id) {
        log.info("Eliminando receta con ID: {}", id);
        if (!recipeRepository.existsById(id)) {
            throw new RecipeNotFoundException(id);
        }
        recipeRepository.deleteById(id);
    }

    public RecipeResponse updateRecipe(String id, RecipeRequest request) {
        log.info("Actualizando receta con ID: {}", id);
        Recipe existingRecipe = recipeRepository.findById(id)
                .orElseThrow(() -> new RecipeNotFoundException(id));
        
        existingRecipe.setTitulo(request.getTitulo());
        existingRecipe.setIngredientes(request.getIngredientes());
        existingRecipe.setPasos(request.getPasos());
        existingRecipe.setChef(request.getChef());

        if (existingRecipe.getTipo() == ChefType.PARTICIPANT) {
            existingRecipe.setTemporada(request.getTemporada());
        }

        Recipe updatedRecipe = recipeRepository.save(existingRecipe);
        return recipeMapper.toResponse(updatedRecipe);
    }
}