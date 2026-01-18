package com.personal.website.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.personal.website.dto.ProfileRequest;
import com.personal.website.entity.Experience;
import com.personal.website.entity.Skill;
import com.personal.website.entity.User;
import com.personal.website.mapper.ExperienceMapper;
import com.personal.website.mapper.SkillMapper;
import com.personal.website.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProfileService {
    
    private final UserMapper userMapper;
    private final SkillMapper skillMapper;
    private final ExperienceMapper experienceMapper;
    
    public User getProfile() {
        User user = userMapper.selectById(1L);
        if (user != null) {
            user.setPassword(null);
        }
        return user;
    }
    
    @Transactional
    public User updateProfile(ProfileRequest request) {
        User user = userMapper.selectById(1L);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        user.setNickname(request.getNickname());
        user.setAvatar(request.getAvatar());
        user.setEmail(request.getEmail());
        user.setBio(request.getBio());
        user.setGithub(request.getGithub());
        user.setLinkedin(request.getLinkedin());
        user.setTwitter(request.getTwitter());
        user.setUpdatedAt(LocalDateTime.now());
        userMapper.updateById(user);
        log.info("Updated profile for user: id={}", user.getId());
        user.setPassword(null);
        return user;
    }
    
    public List<Skill> getSkills() {
        return skillMapper.selectList(
            new LambdaQueryWrapper<Skill>().orderByAsc(Skill::getSortOrder)
        );
    }
    
    @Transactional
    public Skill createSkill(Skill skill) {
        skill.setCreatedAt(LocalDateTime.now());
        skillMapper.insert(skill);
        log.info("Created skill: id={}, name={}", skill.getId(), skill.getName());
        return skill;
    }
    
    @Transactional
    public Skill updateSkill(Long id, Skill skill) {
        Skill existing = skillMapper.selectById(id);
        if (existing == null) {
            throw new RuntimeException("技能不存在");
        }
        existing.setName(skill.getName());
        existing.setProficiency(skill.getProficiency());
        existing.setIcon(skill.getIcon());
        existing.setCategory(skill.getCategory());
        existing.setSortOrder(skill.getSortOrder());
        skillMapper.updateById(existing);
        log.info("Updated skill: id={}", id);
        return existing;
    }
    
    @Transactional
    public void deleteSkill(Long id) {
        skillMapper.deleteById(id);
        log.info("Deleted skill: id={}", id);
    }
    
    public List<Experience> getExperiences() {
        return experienceMapper.selectList(
            new LambdaQueryWrapper<Experience>().orderByDesc(Experience::getStartDate)
        );
    }
    
    @Transactional
    public Experience createExperience(Experience experience) {
        experience.setCreatedAt(LocalDateTime.now());
        experienceMapper.insert(experience);
        log.info("Created experience: id={}, company={}", experience.getId(), experience.getCompany());
        return experience;
    }
    
    @Transactional
    public Experience updateExperience(Long id, Experience experience) {
        Experience existing = experienceMapper.selectById(id);
        if (existing == null) {
            throw new RuntimeException("经历不存在");
        }
        existing.setCompany(experience.getCompany());
        existing.setPosition(experience.getPosition());
        existing.setDescription(experience.getDescription());
        existing.setStartDate(experience.getStartDate());
        existing.setEndDate(experience.getEndDate());
        existing.setSortOrder(experience.getSortOrder());
        experienceMapper.updateById(existing);
        log.info("Updated experience: id={}", id);
        return existing;
    }
    
    @Transactional
    public void deleteExperience(Long id) {
        experienceMapper.deleteById(id);
        log.info("Deleted experience: id={}", id);
    }
}
