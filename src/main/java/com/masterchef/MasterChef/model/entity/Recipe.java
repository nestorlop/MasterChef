package com.masterchef.MasterChef.model.entity;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import com.masterchef.MasterChef.model.entity.enums.ChefType;
import java.util.List;

@Document(collection = "recetas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Recipe {

    @Id
    private String id;
    
    @Field("consecutivo")
    private Long consecutivo;
    
    @Field("titulo")
    private String titulo;
    
    @Field("ingredientes")
    private List<String> ingredientes;
    
    @Field("pasos")
    private List<String> pasos;
    
    @Field("chef")
    private String chef;
    
    @Field("tipo")
    private ChefType tipo;
    
    @Field("temporada")
    private Integer temporada;
}

