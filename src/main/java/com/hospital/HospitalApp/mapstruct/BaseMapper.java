package com.hospital.HospitalApp.mapstruct;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

public interface BaseMapper<E, D, IU> {
	E toEntityCreate(IU dto);

	E toEntity(D dto);

	D toDto(E entity);

	List<D> toDtoList(List<E> entityList);

	List<E> toEntityList(List<D> dtoList);

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	void updateFromDto(IU dto, @MappingTarget E entity);

}
