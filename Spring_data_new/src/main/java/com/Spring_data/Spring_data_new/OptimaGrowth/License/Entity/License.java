package com.Spring_data.Spring_data_new.OptimaGrowth.License.Entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @ToString
public class License {
    private int id;
    private String licenseId;
    private String description;
    private String organisationId;
    private String productName;
    private String licenseType;
    
}
