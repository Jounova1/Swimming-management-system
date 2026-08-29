package com.Swimetrics.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Swimetrics.Repo.Swimmerrepo;
import com.Swimetrics.model.Swimmer;

@Service
public class SwimmerService
{
    private Swimmerrepo swimmerrepo;

    public SwimmerService (Swimmerrepo swimmerrepo)
    {
        this.swimmerrepo=swimmerrepo;
    }

    public Swimmer add(Swimmer swimmer)
    {
        return swimmerrepo.save(swimmer);
    }

    public void delete (int id)
    {
        swimmerrepo.deleteById(id);
    }

    public Swimmer find (int id)
    {
        return swimmerrepo.findById(id).orElse(null);
    }

    public List<Swimmer> findAll()
        {
            return swimmerrepo.findAll();
        }
    
    public Swimmer update(Swimmer swimmer)
    {
        return swimmerrepo.save(swimmer);
    }

    public List <Swimmer> search (String Keyword )
    {
        return swimmerrepo.findByFirstnameContainingIgnoreCaseOrTeamContainingIgnoreCaseOrSpecializationContainingIgnoreCase(Keyword, Keyword, Keyword);
    }
}