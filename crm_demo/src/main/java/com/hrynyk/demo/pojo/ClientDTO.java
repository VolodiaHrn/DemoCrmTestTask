package com.hrynyk.demo.pojo;

import java.io.Serializable;


public class ClientDTO implements Serializable {
    private Long id;
    private String companyName;
    private String industryName;
    private String address;

    public ClientDTO() {
    }

    public ClientDTO(Long id, String companyName, String industryName, String address) {
        this.id = id;
        this.companyName = companyName;
        this.industryName = industryName;
        this.address = address;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getIndustryName() {
        return industryName;
    }

    public void setIndustryName(String industryName) {
        this.industryName = industryName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
