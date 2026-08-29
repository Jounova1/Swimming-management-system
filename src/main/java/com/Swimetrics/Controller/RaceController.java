package com.Swimetrics.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.Swimetrics.Service.RaceService;
import com.Swimetrics.model.Race;

@Controller
@RequestMapping("/History")
public class RaceController {
    
private RaceService raceService;

    public RaceController(RaceService raceService) {
        this.raceService = raceService;
    }

    @GetMapping("/")
    public String showHistory() {
        return "History";
    }

    @GetMapping("/{id}")
    public String swimmerhistory(@PathVariable("id")int id , Model model )
    {
        List <Race> races =raceService.findSwimmerByid(id);
        
        model.addAttribute("races", races);

        return "History";
    }
     
    @PostMapping("/addRace")
    public String add (@ModelAttribute("race") Race race)
    {
         raceService.addRace(race);

         return "redirect:/History";
    }

    @PostMapping("/deleteRace/{id}")
    public String delete(@PathVariable("id")int id)
    {
        raceService.delete(id);

        return "redirect:/History";
    }







}
