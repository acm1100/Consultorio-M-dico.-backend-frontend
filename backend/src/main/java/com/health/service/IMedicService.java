package com.health.service;

import com.health.model.Medic;

import java.util.List;

public interface IMedicService extends IGenericService<Medic, Integer>{
    List<Medic> findBySpecialtyId(Integer specialtyId) throws Exception;
}
