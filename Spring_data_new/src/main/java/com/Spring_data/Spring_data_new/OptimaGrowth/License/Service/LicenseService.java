package com.Spring_data.Spring_data_new.OptimaGrowth.License.Service;

import java.util.Random;

import org.springframework.stereotype.Service;

import com.Spring_data.Spring_data_new.OptimaGrowth.License.Entity.License;

@Service
public class LicenseService {

    //get, post, put, delete

    public License getLicense(String licenseId, String organisationId){
        License license = new License();
        license.setId(new Random().nextInt(1000));
        license.setLicenseId(licenseId);
        license.setDescription("software product");
        license.setLicenseType("full");
        license.setProductName("ostock");
        license.setOrganisationId(organisationId);

        return license;

    
    }

    public String createLicense(License license, String organisationId){
        String responseMsg = null;
        if(license!=null){
            license.setOrganisationId(organisationId);
            responseMsg = String.format("This is post and the object is %s", license.toString());

        }
        return responseMsg;
    }

    public String updateLicense(License license , String organisationId){
          String responsemsg = null;
        if(license!=null){
            license.setOrganisationId(organisationId);
            responsemsg = String.format("This is the put and the object is %s", license.toString());

        }
        return responsemsg;
    }

    public String deleteLicense(String licenseId, String organisationId){
        String responseMsg = null;
        if(licenseId!=null && organisationId!=null){
            responseMsg = String.format("This is the delete and the licence id is %s and organisation id is %s", licenseId, organisationId);

        }
        return responseMsg;
    }




    
}
