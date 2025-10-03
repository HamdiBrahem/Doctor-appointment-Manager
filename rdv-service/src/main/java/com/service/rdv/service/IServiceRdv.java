package com.service.rdv.service;

import com.service.rdv.entities.Rdv;

import java.util.List;

public interface IServiceRdv {
    public Rdv addRdv(Rdv rdv);
    public List<Rdv> getAllRdvs();

    public List<Rdv> findRdvsByIds(int id1, int id2);
    public Rdv getRdvById(int id);

    public List<Rdv> findRdvsByDate(String date);
}
