package com.masterchef.MasterChef;

import com.masterchef.MasterChef.model.entity.Recipe;
import com.masterchef.MasterChef.model.entity.enums.ChefType;
import com.masterchef.MasterChef.model.dto.Request.RecipeRequest;
import com.masterchef.MasterChef.model.dto.Response.RecipeResponse;
import com.masterchef.MasterChef.repository.RecipeRepository;
import com.masterchef.MasterChef.mapper.ReceipeMapper;
import com.masterchef.MasterChef.Service.RecipeService;
import com.masterchef.MasterChef.exception.RecipeNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RecipeServiceTest {

    @Mock
    private RecipeRepository recipeRepository;

    @Mock
    private ReceipeMapper recipeMapper;

    @InjectMocks
    private RecipeService recipeService;

    @Test
    void whenCreateRecipe_thenReturnRecipeResponse() {

        RecipeRequest request = new RecipeRequest();
        request.setTitulo("Pasta Carbonara");
        request.setIngredientes(Arrays.asList("pasta", "huevo", "panceta"));
        request.setPasos(Arrays.asList("Cocer pasta", "Preparar salsa"));
        request.setChef("Chef Mario");
        
        Recipe recipe = new Recipe();
        recipe.setId("1");
        recipe.setConsecutivo(1L);
        recipe.setTitulo("Pasta Carbonara");
        
        RecipeResponse response = new RecipeResponse();
        response.setId("1");
        response.setConsecutivo(1L);
        response.setTitulo("Pasta Carbonara");

        when(recipeMapper.toEntity(request, ChefType.CHEF)).thenReturn(recipe);
        when(recipeRepository.findTopByOrderByConsecutivoDesc()).thenReturn(Optional.empty());
        when(recipeRepository.save(any(Recipe.class))).thenReturn(recipe);
        when(recipeMapper.toResponse(recipe)).thenReturn(response);
        RecipeResponse result = recipeService.createRecipe(request, ChefType.CHEF);
        assertNotNull(result);
        assertEquals("Pasta Carbonara", result.getTitulo());
        verify(recipeRepository, times(1)).save(any(Recipe.class));
    }


    @Test
    void whenGetByIngredient_thenReturnRecipes() {

        String ingrediente = "pasta";
        Recipe recipe1 = new Recipe();
        recipe1.setId("1");
        recipe1.setTitulo("Pasta Carbonara");
        recipe1.setIngredientes(Arrays.asList("pasta", "huevo", "panceta"));
        
        Recipe recipe2 = new Recipe();
        recipe2.setId("2");
        recipe2.setTitulo("Lasagna");
        recipe2.setIngredientes(Arrays.asList("pasta", "carne", "queso"));

        List<Recipe> recipes = Arrays.asList(recipe1, recipe2);
        
        RecipeResponse response1 = new RecipeResponse();
        response1.setId("1");
        response1.setTitulo("Pasta Carbonara");
        
        RecipeResponse response2 = new RecipeResponse();
        response2.setId("2");
        response2.setTitulo("Lasagna");

        when(recipeRepository.findByIngredienteContaining(ingrediente)).thenReturn(recipes);
        when(recipeMapper.toResponse(recipe1)).thenReturn(response1);
        when(recipeMapper.toResponse(recipe2)).thenReturn(response2);

        List<RecipeResponse> results = recipeService.getRecipesByIngrediente(ingrediente);

        assertNotNull(results);
        assertEquals(2, results.size());
        assertEquals("Pasta Carbonara", results.get(0).getTitulo());
        verify(recipeRepository, times(1)).findByIngredienteContaining(ingrediente);
    }

    @Test
    void whenGetNonExistentRecipe_thenThrowException() {
        String recipeId = "999";
        when(recipeRepository.findById(recipeId)).thenReturn(Optional.empty());

        assertThrows(RecipeNotFoundException.class, () -> {
            recipeService.getRecipeById(recipeId);
        });
        
        verify(recipeRepository, times(1)).findById(recipeId);
    }
    @Test
    void whenCreateRecipeDuplicateKey_thenThrowConflictException() {
        RecipeRequest request = new RecipeRequest();
        request.setTitulo("Tiramisú");
        Recipe recipe = new Recipe();
        recipe.setTitulo("Tiramisú");

        when(recipeMapper.toEntity(request, ChefType.CHEF)).thenReturn(recipe);
        when(recipeRepository.findTopByOrderByConsecutivoDesc()).thenReturn(Optional.empty());
        when(recipeRepository.save(any())).thenThrow(new org.springframework.dao.DuplicateKeyException("Duplicate"));

        assertThrows(com.masterchef.MasterChef.exception.ConflictException.class, () ->
            recipeService.createRecipe(request, ChefType.CHEF)
        );

        verify(recipeRepository, times(1)).save(any());
    }

    @Test
    void whenCreateRecipeParticipantWithoutTemporada_thenThrowValidationException() {
        RecipeRequest request = new RecipeRequest();
        request.setTitulo("Receta participante");

        assertThrows(com.masterchef.MasterChef.exception.ValidationException.class, () ->
            recipeService.createRecipe(request, ChefType.PARTICIPANT)
        );
    }

    @Test
    void whenDeleteRecipeExists_thenDeletesSuccessfully() {
        String id = "123";
        when(recipeRepository.existsById(id)).thenReturn(true);

        recipeService.deleteRecipe(id);

        verify(recipeRepository).deleteById(id);
    }

    @Test
    void whenDeleteRecipeNotFound_thenThrowRecipeNotFoundException() {
        String id = "999";
        when(recipeRepository.existsById(id)).thenReturn(false);

        assertThrows(RecipeNotFoundException.class, () -> recipeService.deleteRecipe(id));
    }
    @Test
    void whenUpdateRecipe_thenUpdatesSuccessfully() {
        String id = "1";
        RecipeRequest request = new RecipeRequest();
        request.setTitulo("Nuevo título");
        request.setIngredientes(List.of("ingrediente1"));
        request.setPasos(List.of("paso1"));
        request.setChef("Chef Actualizado");
        request.setTemporada(2);

        Recipe existing = new Recipe();
        existing.setId(id);
        existing.setTipo(ChefType.CHEF);

        Recipe updated = new Recipe();
        updated.setId(id);
        updated.setTitulo("Nuevo título");

        RecipeResponse response = new RecipeResponse();
        response.setId(id);
        response.setTitulo("Nuevo título");

        when(recipeRepository.findById(id)).thenReturn(Optional.of(existing));
        when(recipeRepository.save(any(Recipe.class))).thenReturn(updated);
        when(recipeMapper.toResponse(updated)).thenReturn(response);

        RecipeResponse result = recipeService.updateRecipe(id, request);

        assertNotNull(result);
        assertEquals("Nuevo título", result.getTitulo());
        verify(recipeRepository).save(any());
    }

    @Test
    void whenUpdateRecipeNotFound_thenThrowException() {
        when(recipeRepository.findById("999")).thenReturn(Optional.empty());

        assertThrows(RecipeNotFoundException.class, () ->
            recipeService.updateRecipe("999", new RecipeRequest())
        );
    }
    @Test
    void whenGetAllRecipes_thenReturnList() {
        Recipe r1 = new Recipe(); r1.setId("1");
        Recipe r2 = new Recipe(); r2.setId("2");
        when(recipeRepository.findAll()).thenReturn(List.of(r1, r2));
        when(recipeMapper.toResponse(any())).thenReturn(new RecipeResponse());

        List<RecipeResponse> responses = recipeService.getAllRecipes();

        assertEquals(2, responses.size());
        verify(recipeRepository).findAll();
    }
    @Test
    void whenGetRecipeByConsecutivo_thenReturnRecipe() {
        Long consecutivo = 10L;
        Recipe recipe = new Recipe();
        recipe.setConsecutivo(consecutivo);
        RecipeResponse response = new RecipeResponse();
        response.setConsecutivo(consecutivo);

        when(recipeRepository.findByConsecutivo(consecutivo)).thenReturn(Optional.of(recipe));
        when(recipeMapper.toResponse(recipe)).thenReturn(response);

        RecipeResponse result = recipeService.getRecipeByConsecutivo(consecutivo);

        assertEquals(consecutivo, result.getConsecutivo());
    }

    @Test
    void whenGetRecipeByConsecutivoNotFound_thenThrowException() {
        when(recipeRepository.findByConsecutivo(99L)).thenReturn(Optional.empty());

        assertThrows(RecipeNotFoundException.class, () ->
            recipeService.getRecipeByConsecutivo(99L)
        );
    }
    @Test
    void whenGetRecipesByTipo_thenReturnList() {
        Recipe recipe = new Recipe();
        when(recipeRepository.findByTipo(ChefType.CHEF)).thenReturn(List.of(recipe));
        when(recipeMapper.toResponse(recipe)).thenReturn(new RecipeResponse());

        List<RecipeResponse> result = recipeService.getRecipesByTipo(ChefType.CHEF);

        assertEquals(1, result.size());
        verify(recipeRepository).findByTipo(ChefType.CHEF);
    }

    @Test
    void whenGetRecipesByTemporada_thenReturnList() {
        Recipe recipe = new Recipe();
        when(recipeRepository.findByTemporada(5)).thenReturn(List.of(recipe));
        when(recipeMapper.toResponse(recipe)).thenReturn(new RecipeResponse());

        List<RecipeResponse> result = recipeService.getRecipesByTemporada(5);

        assertEquals(1, result.size());
        verify(recipeRepository).findByTemporada(5);
    }




}