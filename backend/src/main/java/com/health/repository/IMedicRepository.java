package com.health.repository;

import com.health.model.Medic;

import java.util.List;

public interface IMedicRepository extends IGenericRepository<Medic, Integer>{
    List<Medic> findBySpecialtyIdSpecialty(Integer specialtyId);
}
