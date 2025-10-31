package com.masterchef.MasterChef.exception;

public class RecipeNotFoundException extends MasterChefException {
    public RecipeNotFoundException(String id) {
        super("Recipe not found with ID: " + id,
              "RECIPE_NOT_FOUND", 404);
    }
    
    public RecipeNotFoundException(Long consecutivo) {
        super("Recipe not found with consecutive: " + consecutivo, 
              "RECIPE_NOT_FOUND", 404);
    }
}