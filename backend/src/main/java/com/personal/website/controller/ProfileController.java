package com.personal.website.controller;

import com.personal.website.common.Result;
import com.personal.website.dto.ProfileRequest;
import com.personal.website.entity.Experience;
import com.personal.website.entity.Skill;
import com.personal.website.entity.User;
import com.personal.website.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProfileController {
    
    private final ProfileService profileService;
    
    @GetMapping("/profile")
    public Result<User> getProfile() {
        return Result.success(profileService.getProfile());
    }
    
    @PutMapping("/profile")
    public Result<User> updateProfile(@RequestBody ProfileRequest request) {
        return Result.success(profileService.updateProfile(request));
    }
    
    @GetMapping("/skills")
    public Result<List<Skill>> getSkills() {
        return Result.success(profileService.getSkills());
    }
    
    @PostMapping("/skills")
    public Result<Skill> createSkill(@RequestBody Skill skill) {
        return Result.success(profileService.createSkill(skill));
    }
    
    @PutMapping("/skills/{id}")
    public Result<Skill> updateSkill(@PathVariable Long id, @RequestBody Skill skill) {
        return Result.success(profileService.updateSkill(id, skill));
    }
    
    @DeleteMapping("/skills/{id}")
    public Result<Void> deleteSkill(@PathVariable Long id) {
        profileService.deleteSkill(id);
        return Result.success();
    }
    
    @GetMapping("/experiences")
    public Result<List<Experience>> getExperiences() {
        return Result.success(profileService.getExperiences());
    }
    
    @PostMapping("/experiences")
    public Result<Experience> createExperience(@RequestBody Experience experience) {
        return Result.success(profileService.createExperience(experience));
    }
    
    @PutMapping("/experiences/{id}")
    public Result<Experience> updateExperience(@PathVariable Long id, @RequestBody Experience experience) {
        return Result.success(profileService.updateExperience(id, experience));
    }
    
    @DeleteMapping("/experiences/{id}")
    public Result<Void> deleteExperience(@PathVariable Long id) {
        profileService.deleteExperience(id);
        return Result.success();
    }
}
