package com.masterchef.MasterChef.model.dto.Request;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class RecipeRequest {
    
    @NotBlank(message = "El título es obligatorio")
    private String titulo;
    
    @NotEmpty(message = "Los ingredientes son obligatorios")
    private List<String> ingredientes;
    
    @NotEmpty(message = "Los pasos son obligatorios")
    private List<String> pasos;
    
    @NotBlank(message = "El nombre del chef es obligatorio")
    private String chef;
    
    private Integer temporada;
}