package com.workintech.s17d2.rest;

import com.workintech.s17d2.model.*;
import com.workintech.s17d2.tax.Taxable;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/developers")
public class DeveloperController {

    public Map<Integer, Developer> developers;
    private Taxable taxable;

    @Autowired
    public DeveloperController(Taxable taxable){
        this.taxable = taxable;
    }

    @PostConstruct
    public void init(){
        // Uygulama ayağa kalktığında verilerin tutulacağı sepeti oluşturur.
        developers = new HashMap<>();
    }

    @GetMapping
    public List<Developer> getAllDevelopers(){
        // Tüm yazılımcıları liste halinde döner.
        return new ArrayList<>(developers.values());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Developer saveDeveloper(@RequestBody Developer developer){
        double netSalary = calculateNetSalary(developer);
        Developer savedDeveloper = createDeveloperByExperience(developer, netSalary);
        developers.put(savedDeveloper.getId(), savedDeveloper);
        return savedDeveloper;
    }

    @GetMapping("/{id}")
    public Developer getById(@PathVariable int id){
        // Belirli bir ID'ye sahip yazılımcıyı bulur.
        return developers.get(id);
    }

    @PutMapping("/{id}")
    public Developer update(@PathVariable int id, @RequestBody Developer developer){
        // Mevcut yazılımcı verisini günceller.
        developer.setId(id);
        double netSalary = calculateNetSalary(developer);
        Developer updatedDeveloper = createDeveloperByExperience(developer, netSalary);
        developers.put(id, updatedDeveloper);
        return updatedDeveloper;
    }

    @DeleteMapping("/{id}")
    public Developer delete(@PathVariable int id){
        // Belirtilen yazılımcıyı listeden siler.
        return developers.remove(id);
    }

    // YARDIMCI METOTLAR (Kod tekrarını önlemek için)

    private double calculateNetSalary(Developer developer) {
        double salary = developer.getSalary();
        if (developer.getExperience() == Experience.JUNIOR) {
            return salary - (salary * taxable.getSimpleTaxRate() / 100);
        } else if (developer.getExperience() == Experience.MID) {
            return salary - (salary * taxable.getMiddleTaxRate() / 100);
        } else {
            return salary - (salary * taxable.getUpperTaxRate() / 100);
        }
    }

    private Developer createDeveloperByExperience(Developer developer, double netSalary) {
        if (developer.getExperience() == Experience.JUNIOR) {
            return new JuniorDeveloper(developer.getId(), developer.getName(), netSalary);
        } else if (developer.getExperience() == Experience.MID) {
            return new MidDeveloper(developer.getId(), developer.getName(), netSalary);
        } else {
            return new SeniorDeveloper(developer.getId(), developer.getName(), netSalary);
        }
    }
}