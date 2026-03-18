package org.example.examen_springmvc_sergioarjona.entities;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "items")
public class Item {

    @Id
    private String mongoId;       // Identificador MongoDB (generado automáticamente)

    @Indexed(unique = true)
    @NotNull
    private Integer id;           // Identificador único interno para la aplicación

    @NotBlank
    private String title;         // Nombre del artículo

    @NotNull
    @Min(0)
    private Double price;         // Precio

    @NotBlank
    private String category;      // Categoría

    private String description;   // Descripción (puede incluir HTML)


    @NotNull
    @Min(1)
    @Max(10)
    private Double rate;          // Valoración media (1-10)

    @NotNull
    @Min(0)
    private Integer count;        // Stock (unidades disponibles)

    private String color;         // Color del producto

    private String manufacturer;  // Fabricante

    private String EAN;           // Código de barras

    private String image;         // URL de la imagen

}

