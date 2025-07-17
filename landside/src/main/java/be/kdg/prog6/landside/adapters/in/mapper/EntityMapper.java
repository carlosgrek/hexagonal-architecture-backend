package be.kdg.prog6.landside.adapters.in.mapper;

public interface EntityMapper<D, DTO> {
    DTO toDTO(D entity);
}
