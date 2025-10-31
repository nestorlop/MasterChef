package com.masterchef.MasterChef.model.dto.Response;
import lombok.Data;
import com.masterchef.MasterChef.model.entity.enums.ChefType;
import java.util.List;
@Data
public class RecetaResponse {
    private String id;
    private Long consecutivo;
    private String titulo;
    private List<String> ingredientes;
    private List<String> pasos;
    private String chef;
    private ChefType tipo;
    private Integer temporada;
}
