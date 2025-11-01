package com.shikhar.musicstreaming.configuration;

import com.shikhar.musicstreaming.entity.Songs;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import javax.persistence.criteria.Expression;
import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class SongSpecification {

    public static Specification<Songs> getSongSpecification(String title, String artist, String genre) {
        return (root, query, cb) -> {
            Predicate predicate = cb.conjunction();

            if (StringUtils.hasText(title)) {
                predicate = cb.and(predicate,
                        cb.like(cb.lower(root.get("title")), "%" + title.toLowerCase() + "%"));
            }

            if (StringUtils.hasText(genre)) {
                predicate = cb.and(predicate,
                        cb.like(cb.lower(root.get("genre")), "%" + genre.toLowerCase() + "%"));
            }

            if (StringUtils.hasText(artist)) {
                Expression<String> delimiter = cb.literal(",");
                Expression<String> arrayAsString =
                        cb.function("array_to_string", String.class, root.get("artists"), delimiter);

                predicate = cb.and(predicate,
                        cb.like(cb.lower(arrayAsString), "%" + artist.toLowerCase() + "%"));
            }

            return predicate;
        };
    }
}
