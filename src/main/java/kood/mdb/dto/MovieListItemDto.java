package kood.mdb.dto;

public record MovieListItemDto(
        Long id,
        String title,
        Integer releaseYear,
        Integer duration) {
}
