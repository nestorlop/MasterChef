package com.masterchef.MasterChef.mapper;

import com.masterchef.MasterChef.model.dto.Request.RecipeRequest;
import com.masterchef.MasterChef.model.dto.Response.RecipeResponse;
import com.masterchef.MasterChef.model.entity.Recipe;
import com.masterchef.MasterChef.model.entity.enums.ChefType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ReceipeMapper {
    
    ReceipeMapper INSTANCE = Mappers.getMapper(ReceipeMapper.class);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "consecutivo", ignore = true)
    Recipe toEntity(RecipeRequest request, ChefType tipo);
    
    RecipeResponse toResponse(Recipe receta);
}