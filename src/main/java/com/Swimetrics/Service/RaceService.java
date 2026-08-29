package com.Swimetrics.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Swimetrics.Repo.Racerepo;
import com.Swimetrics.model.Race;

@Service
public class RaceService {
    
    private Racerepo racerepo;

    public RaceService(Racerepo racerepo) {
        this.racerepo = racerepo;
    }

    public Race addRace(Race race) 
    {
        return racerepo.save(race);
    }

    public void delete(int id)
    {
        racerepo.deleteById(id);
    }

    public Race find(int id)
    {
        return racerepo.findById(id).orElse(null);
    }

    public Race update(Race race)
    {
        return racerepo.save(race);
    }

    public List<Race> findAll()
    {
        return racerepo.findAll();
    }

    public List<Race> findSwimmerByid(int id)
    {
        return racerepo.findSwimmerByid(id);
    }
}
