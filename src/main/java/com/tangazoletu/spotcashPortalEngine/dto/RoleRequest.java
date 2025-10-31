package com.tangazoletu.spotcashPortalEngine.dto;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.math.BigInteger;

public class RoleRequest {
    @NotNull
    private String action;
    private String cell;

    public String getCell() {
        return cell;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }

    @Size(max = 255)
    private String title;
    private String permission;
    private MultipartFile file;

    public String getAction() {

        return action;
    }

    public void setAction(String action) {

        this.action = action;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {

        this.title = title;
    }

    public String getPermission() {

        return permission;
    }

    public void setPermission(String permission) {

        this.permission = permission;
    }

    public MultipartFile getFile() {

        return file;
    }

    public void setFile(MultipartFile file) {

        this.file = file;
    }
}
