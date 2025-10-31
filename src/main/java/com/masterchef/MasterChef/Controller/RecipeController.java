package com.masterchef.MasterChef.Controller;

import com.masterchef.MasterChef.model.entity.enums.ChefType;
import com.masterchef.MasterChef.model.dto.Request.RecipeRequest;
import com.masterchef.MasterChef.model.dto.Response.RecipeResponse;
import com.masterchef.MasterChef.Service.RecipeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
@RequiredArgsConstructor
@Tag(name = "Recipes", description = "API de gestión de recetas Master Chef")
public class RecipeController {
    
    private final RecipeService recipeService;
    
    @PostMapping("/televidente")
    @Operation(summary = "Registrar receta de televidente")
    public ResponseEntity<RecipeResponse> createTelevidente(@Valid @RequestBody RecipeRequest request) {
        return ResponseEntity.ok(recipeService.createRecipe(request, ChefType.VIEWER));
    }
    
    @PostMapping("/participante")
    @Operation(summary = "Registrar receta de participante")
    public ResponseEntity<RecipeResponse> createParticipante(@Valid @RequestBody RecipeRequest request) {
        return ResponseEntity.ok(recipeService.createRecipe(request, ChefType.PARTICIPANT));
    }
    
    @PostMapping("/chef")
    @Operation(summary = "Registrar receta de chef")
    public ResponseEntity<RecipeResponse> createChef(@Valid @RequestBody RecipeRequest request) {
        return ResponseEntity.ok(recipeService.createRecipe(request, ChefType.CHEF));
    }
    
    @GetMapping
    @Operation(summary = "Obtener todas las recetas")
    public ResponseEntity<List<RecipeResponse>> getAllRecipes() {
        return ResponseEntity.ok(recipeService.getAllRecipes());
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtener receta por ID")
    public ResponseEntity<RecipeResponse> getRecipeById(@PathVariable String id) {
        return ResponseEntity.ok(recipeService.getRecipeById(id));
    }
    
    @GetMapping("/consecutivo/{consecutivo}")
    @Operation(summary = "Obtener receta por consecutivo")
    public ResponseEntity<RecipeResponse> getRecipeByConsecutivo(@PathVariable Long consecutivo) {
        return ResponseEntity.ok(recipeService.getRecipeByConsecutivo(consecutivo));
    }
    
    @GetMapping("/tipo/{tipo}")
    @Operation(summary = "Obtener recetas por tipo")
    public ResponseEntity<List<RecipeResponse>> getRecipesByTipo(@PathVariable ChefType tipo) {
        return ResponseEntity.ok(recipeService.getRecipesByTipo(tipo));
    }
    
    @GetMapping("/temporada/{temporada}")
    @Operation(summary = "Obtener recetas por temporada")
    public ResponseEntity<List<RecipeResponse>> getRecipesByTemporada(@PathVariable Integer temporada) {
        return ResponseEntity.ok(recipeService.getRecipesByTemporada(temporada));
    }
    
    @GetMapping("/ingrediente/{ingrediente}")
    @Operation(summary = "Buscar recetas por ingrediente")
    public ResponseEntity<List<RecipeResponse>> getRecipesByIngrediente(@PathVariable String ingrediente) {
        return ResponseEntity.ok(recipeService.getRecipesByIngrediente(ingrediente));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar receta")
    public ResponseEntity<RecipeResponse> updateRecipe(@PathVariable String id, @Valid @RequestBody RecipeRequest request) {
        return ResponseEntity.ok(recipeService.updateRecipe(id, request));
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar receta")
    public ResponseEntity<Void> deleteRecipe(@PathVariable String id) {
        recipeService.deleteRecipe(id);
        return ResponseEntity.noContent().build();
    }
}