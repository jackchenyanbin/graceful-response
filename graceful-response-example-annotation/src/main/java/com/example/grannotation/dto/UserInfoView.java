package com.example.grannotation.dto;

/**
 * 查询返回视图，Controller 直接返回该对象，由 Graceful Response 自动包装。
 */
public class UserInfoView {

    private Long id;

    private String name;

    public UserInfoView() {
    }

    public UserInfoView(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
