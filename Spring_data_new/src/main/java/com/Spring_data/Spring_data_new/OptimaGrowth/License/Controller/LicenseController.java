package com.Spring_data.Spring_data_new.OptimaGrowth.License.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Spring_data.Spring_data_new.OptimaGrowth.License.Entity.License;
import com.Spring_data.Spring_data_new.OptimaGrowth.License.Service.LicenseService;

@RestController
@RequestMapping(value ="v1/organisation/(organisationId)/license") //auto serializedeserialize req/resp json
public class LicenseController {

    @Autowired 
    private LicenseService licenseService;

    //get post, put delete

    @GetMapping(value ="{licenseId}/organisation/{organisationId}")
    public ResponseEntity<License> getLicense(@PathVariable("licenseId") String licenseId, @PathVariable("organisationId") String OrganisationId){
        return ResponseEntity.ok(licenseService.getLicense(licenseId, OrganisationId));
    }

    @PostMapping
    public ResponseEntity<String> createLicense( @RequestBody License request,@PathVariable("organisation")String organisationId){
        return ResponseEntity.ok(licenseService.createLicense( request,organisationId));
    }

    @PutMapping
     // public String updateLicense(License license , String organisationId){
    public ResponseEntity<String> updateLicense(@RequestBody License request,@PathVariable("organisation")String organisationId){
        return ResponseEntity.ok(licenseService.updateLicense( request,organisationId));
    }

    @DeleteMapping(value = "{licenseId}/organisation/{organisationId}")
    public ResponseEntity<String> deleteMapping(@PathVariable("licenseId") String licenseId, @PathVariable("organisationId") String organisationId){
        return ResponseEntity.ok(licenseService.deleteLicense(licenseId, organisationId));
    }

    
}
