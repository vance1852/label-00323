package com.personal.website.dto;

import lombok.Data;

@Data
public class ProfileRequest {
    private String nickname;
    private String avatar;
    private String email;
    private String bio;
    private String github;
    private String linkedin;
    private String twitter;
}
