package com.projekat.inventory_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;import lombok.AllArgsConstructor;import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class BookCatalogDTO {

    private Integer id;
    @Size(max = 45)
    @NotNull
    private String name;

    @Size(max = 500)
    @NotNull
    private String description;

    @Size(max = 100)
    @Column(name = "coverImg", length = 100)
    private String coverImg;

    @Column(name = "idPublisher")
    private Integer idPublisher;

//    @JsonProperty("authorIds")
//    private Set<AuthorDTO> authors;
}
