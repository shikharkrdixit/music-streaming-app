package com.shikhar.musicstreaming.entity;


import com.vladmihalcea.hibernate.type.array.StringArrayType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;
import org.hibernate.annotations.TypeDef;

import javax.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@TypeDef(name = "string-array", typeClass = StringArrayType.class)
public class Songs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    /*@Convert(converter = ListStringConverterHelper.class)
    private List<String> artists;*/

    @Type(type = "string-array")
    @Column(
            name = "artists",
            columnDefinition = "text[]"
    )
    private String[] artists;

    private String genre;

}
