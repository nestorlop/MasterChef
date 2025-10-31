package com.masterchef.MasterChef;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.masterchef.MasterChef.Controller.RecipeController;
import com.masterchef.MasterChef.Service.RecipeService;
import com.masterchef.MasterChef.model.dto.Request.RecipeRequest;
import com.masterchef.MasterChef.model.dto.Response.RecipeResponse;
import com.masterchef.MasterChef.model.entity.enums.ChefType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RecipeController.class)
class RecipeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RecipeService recipeService;

    @Autowired
    private ObjectMapper objectMapper;

    private RecipeRequest recipeRequest;
    private RecipeResponse recipeResponse;

    @BeforeEach
    void setUp() {
        recipeRequest = new RecipeRequest();
        recipeRequest.setTitulo("Arroz con pollo");
        recipeRequest.setIngredientes(List.of("Arroz", "Pollo", "Verduras"));
        recipeRequest.setPasos(List.of("Cocinar arroz", "Preparar pollo", "Mezclar"));
        recipeRequest.setChef("Chef Juan");
        recipeRequest.setTemporada(1); 

        recipeResponse = new RecipeResponse();
        recipeResponse.setId("1");
        recipeResponse.setTitulo("Arroz con pollo");
        recipeResponse.setConsecutivo(1L);
    }

    @Test
    void createViewer_shouldReturnRecipe() throws Exception {
        Mockito.when(recipeService.createRecipe(any(), eq(ChefType.VIEWER))).thenReturn(recipeResponse);

        mockMvc.perform(post("/api/recipes/viewer")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(recipeRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Arroz con pollo"));
    }

    @Test
    void createParticipant_shouldReturnRecipe() throws Exception {
        Mockito.when(recipeService.createRecipe(any(), eq(ChefType.PARTICIPANT))).thenReturn(recipeResponse);

        mockMvc.perform(post("/api/recipes/participant")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(recipeRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Arroz con pollo"));
    }

    @Test
    void createChef_shouldReturnRecipe() throws Exception {
        Mockito.when(recipeService.createRecipe(any(), eq(ChefType.CHEF))).thenReturn(recipeResponse);

        mockMvc.perform(post("/api/recipes/chef")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(recipeRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Arroz con pollo"));
    }

    @Test
    void getAllRecipes_shouldReturnList() throws Exception {
        Mockito.when(recipeService.getAllRecipes()).thenReturn(List.of(recipeResponse));

        mockMvc.perform(get("/api/recipes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].titulo").value("Arroz con pollo"));
    }

    @Test
    void getRecipeById_shouldReturnRecipe() throws Exception {
        Mockito.when(recipeService.getRecipeById("1")).thenReturn(recipeResponse);

        mockMvc.perform(get("/api/recipes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Arroz con pollo"));
    }

    @Test
    void getRecipeByConsecutivo_shouldReturnRecipe() throws Exception {
        Mockito.when(recipeService.getRecipeByConsecutivo(1L)).thenReturn(recipeResponse);

        mockMvc.perform(get("/api/recipes/consecutivo/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Arroz con pollo"));
    }

    @Test
    void getRecipesByTipo_shouldReturnList() throws Exception {
        Mockito.when(recipeService.getRecipesByTipo(ChefType.CHEF)).thenReturn(List.of(recipeResponse));

        mockMvc.perform(get("/api/recipes/tipo/CHEF"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].titulo").value("Arroz con pollo"));
    }

    @Test
    void getRecipesByTemporada_shouldReturnList() throws Exception {
        Mockito.when(recipeService.getRecipesByTemporada(1)).thenReturn(List.of(recipeResponse));

        mockMvc.perform(get("/api/recipes/temporada/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].titulo").value("Arroz con pollo"));
    }

    @Test
    void getRecipesByIngrediente_shouldReturnList() throws Exception {
        Mockito.when(recipeService.getRecipesByIngrediente("Arroz")).thenReturn(List.of(recipeResponse));

        mockMvc.perform(get("/api/recipes/ingrediente/Arroz"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].titulo").value("Arroz con pollo"));
    }
    @Test
    void updateRecipe_shouldReturnUpdatedRecipe() throws Exception {
        Mockito.when(recipeService.updateRecipe(eq("1"), any())).thenReturn(recipeResponse);

        mockMvc.perform(put("/api/recipes/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(recipeRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Arroz con pollo"));
    }

    @Test
    void deleteRecipe_shouldReturnNoContent() throws Exception {
        mockMvc.perform(delete("/api/recipes/1"))
                .andExpect(status().isNoContent());
        Mockito.verify(recipeService, Mockito.times(1)).deleteRecipe("1");
    }
}
