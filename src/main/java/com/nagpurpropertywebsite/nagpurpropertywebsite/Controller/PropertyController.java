package com.nagpurpropertywebsite.nagpurpropertywebsite.Controller;

import com.nagpurpropertywebsite.nagpurpropertywebsite.DTO.PropertyDto;
import com.nagpurpropertywebsite.nagpurpropertywebsite.DTO.PropertyStatusUpdateDto;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Entity.Property;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Service.PropertyService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class PropertyController {
    @Autowired
  private PropertyService propertyService;

//    @PostMapping(value = "/addProperty",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    @PreAuthorize("hasAnyRole('Admin', 'User')")
//    public ResponseEntity<Property> createProperty(
//            @RequestPart("property") PropertyDto propertyDTO,
//            @RequestPart(value = "images", required = false) List<MultipartFile> images
//    ) {
//        Property saved = propertyService.createProperty(propertyDTO, images);
//        return ResponseEntity.ok(saved);
//    }

    @PostMapping(value = "/addProperty", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('Admin','User')")
    public ResponseEntity<Property> createProperty(

            @RequestPart("property") PropertyDto propertyDTO,

            @RequestPart(value = "images", required = false)
            List<MultipartFile> images,

            @RequestPart(value = "video", required = false)
            MultipartFile video,

            @RequestPart(value = "layoutMap", required = false)
            MultipartFile layoutMap,

            @RequestPart(value = "landMap", required = false)
            MultipartFile landMap,

            @RequestPart(value = "documentImage", required = false)
            MultipartFile documentImage

    ) {

        Property saved = propertyService.createProperty(
                propertyDTO,
                images,
                video,
                layoutMap,
                landMap,
                documentImage);

        return ResponseEntity.ok(saved);
    }



    @PostMapping(value = "/public/addProperty", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Property> createPublicProperty(

            @RequestPart("property") PropertyDto propertyDTO,

            @RequestPart(value = "images", required = false)
            List<MultipartFile> images,

            @RequestPart(value = "video", required = false)
            MultipartFile video,

            @RequestPart(value = "layoutMap", required = false)
            MultipartFile layoutMap,

            @RequestPart(value = "landMap", required = false)
            MultipartFile landMap,

            @RequestPart(value = "documentImage", required = false)
            MultipartFile documentImage
    ) {

        Property saved = propertyService.createPublicProperty(
                propertyDTO,
                images,
                video,
                layoutMap,
                landMap,
                documentImage);

        return ResponseEntity.ok(saved);
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<List<Property>> getPropertiesByUserId(@PathVariable Long userId) {

        List<Property> properties = propertyService.getPropertiesByUserId(userId);

        return ResponseEntity.ok(properties);
    }




//    @PutMapping(value = "/editProperty/{propertyId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    @PreAuthorize("hasAnyRole('Admin', 'User')")
//    public ResponseEntity<Property> editProperty(
//            @PathVariable Long propertyId,
//            @RequestPart("property") PropertyDto propertyDTO,
//            @RequestPart(value = "images", required = false) List<MultipartFile> images
//    ) {
//        Property updated = propertyService.editProperty(propertyId, propertyDTO, images);
//        return ResponseEntity.ok(updated);
//    }


    @PutMapping(value = "/editProperty/{propertyId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('Admin','User')")
    public ResponseEntity<Property> editProperty(

            @PathVariable Long propertyId,

            @RequestPart("property") PropertyDto propertyDTO,

            @RequestPart(value = "images", required = false)
            List<MultipartFile> images,

            @RequestPart(value = "video", required = false)
            MultipartFile video,

            @RequestPart(value = "layoutMap", required = false)
            MultipartFile layoutMap,

            @RequestPart(value = "landMap", required = false)
            MultipartFile landMap,

            @RequestPart(value = "documentImage", required = false)
            MultipartFile documentImage

    ) {

        Property updated = propertyService.editProperty(
                propertyId,
                propertyDTO,
                images,
                video,
                layoutMap,
                landMap,
                documentImage);

        return ResponseEntity.ok(updated);
    }



    //open edit api

    @PutMapping(value = "/open-editProperty/{propertyId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Property> OpeneditProperty(

            @PathVariable Long propertyId,

            @RequestPart("property") PropertyDto propertyDTO,

            @RequestPart(value = "images", required = false)
            List<MultipartFile> images,

            @RequestPart(value = "video", required = false)
            MultipartFile video,

            @RequestPart(value = "layoutMap", required = false)
            MultipartFile layoutMap,

            @RequestPart(value = "landMap", required = false)
            MultipartFile landMap,

            @RequestPart(value = "documentImage", required = false)
            MultipartFile documentImage

    ) {

        Property updated = propertyService.openeditProperty(
                propertyId,
                propertyDTO,
                images,
                video,
                layoutMap,
                landMap,
                documentImage);

        return ResponseEntity.ok(updated);
    }



    @DeleteMapping("/deleteProperty/{id}")
    @PreAuthorize("hasAnyRole('Admin', 'User')")
    public ResponseEntity<String> deleteProperty(@PathVariable Long id) {
        propertyService.deleteProperty(id);
        return ResponseEntity.ok("Property deleted successfully");
    }


    @GetMapping("/properties")
    //@PreAuthorize("hasAnyRole('Admin', 'User')")
    public ResponseEntity<Page<Property>> getAllProperties(@PageableDefault(size = 20,sort = "id")Pageable pageable) {
        Page<Property> properties = propertyService.getAllProperties(pageable);
        return ResponseEntity.ok(properties);
    }

    @GetMapping("/properties/accepted")
    public ResponseEntity<Page<Property>> getAcceptedProperties(@PageableDefault(size = 20,sort = "id")Pageable pageable) {
        Page<Property> properties = propertyService.getAcceptedProperties(pageable);
        return ResponseEntity.ok(properties);
    }

    @GetMapping("/userproperties")
    @PreAuthorize("hasAnyRole('Admin', 'User')")
    public ResponseEntity<List<Property>> getPropertiesForCurrentUser(Authentication authentication) {
        String email = authentication.getName();
        List<Property> properties = propertyService.getPropertiesByCurrentUser(email);
        return ResponseEntity.ok(properties);
    }
    @GetMapping("/property/{id}")
  //  @PreAuthorize("hasAnyRole('Admin', 'User')")
    public ResponseEntity<Property> getPropertyById(@PathVariable Long id){
        return propertyService.getPropertyWithSignedUrls(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
//        Optional<Property> property=propertyService.getPropertyById(id);
//        return ResponseEntity.ok(property);
    }

    @PatchMapping("/updateStatus/{id}")
    @PreAuthorize("hasAnyRole('Admin', 'User')")
    public ResponseEntity<?> updatePropertyStatus(@PathVariable Long id,
                                                  @RequestBody PropertyStatusUpdateDto statusDto) {
        try {
            Property updated = propertyService.updateStatus(id, statusDto.getStatus());
            return ResponseEntity.ok(updated);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }



}
