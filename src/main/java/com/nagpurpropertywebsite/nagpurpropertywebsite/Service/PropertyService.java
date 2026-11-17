package com.nagpurpropertywebsite.nagpurpropertywebsite.Service;

import com.nagpurpropertywebsite.nagpurpropertywebsite.DTO.PropertyDto;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Entity.Admin;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Entity.Enumration.Status;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Entity.Property;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Entity.User;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Repository.AdminRepository;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Repository.PropertyRepository;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Repository.UserRepository;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Security.JwtAuthenticationFilter;
import jakarta.annotation.PreDestroy;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

@Service
public class PropertyService {
    @Autowired
    private PropertyRepository propertyRepository;
//    @Autowired
//    private ImageService imageService;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private FirebaseStorageService firebaseStorageService;

    // Created ONCE when the service is built — reused across all requests.
    // Sized for I/O-bound work (network calls), not CPU cores.
    private final ExecutorService signingPool = Executors.newFixedThreadPool(8);



    public Property createProperty(
            PropertyDto dto,
            List<MultipartFile> imageFiles,
            MultipartFile video,
            MultipartFile layoutMap,
            MultipartFile landMap,
            MultipartFile documentImage) {

        String email = JwtAuthenticationFilter.CURRENT_USER;

        Optional<User> user = userRepository.findByEmail(email);
        Admin admin = adminRepository.findByEmail(email);

        if (user.isEmpty() && admin == null) {
            throw new RuntimeException("User not found");
        }

        Property property = new Property();

        // Basic Details
        property.setTitle(dto.getTitle());
        property.setDescription(dto.getDescription());
        property.setPropertyFor(dto.getPropertyFor());
        property.setPropertyType(dto.getPropertyType());
        property.setPrice(dto.getPrice());
        property.setArea(dto.getArea());

        // Property Details
        property.setBuildUpArea(dto.getBuildUpArea());
        property.setCarpetArea(dto.getCarpetArea());
        property.setPlotArea(dto.getPlotArea());
        property.setRatePerSqft(dto.getRatePerSqft());
        property.setPlotType(dto.getPlotType());
        property.setBrokerage(dto.getBrokerage());
        property.setFacing(dto.getFacing());
        property.setDimension(dto.getDimension());




        // House Details
        property.setBedrooms(dto.getBedrooms());
        property.setBathrooms(dto.getBathrooms());
        property.setFurnishing(dto.getFurnishing());

        // Amenities
        property.setAmenities(dto.getAmenities());

        // Address
        property.setAddress(dto.getAddress());
        property.setLocality(dto.getLocality());
        property.setCity(dto.getCity());
        property.setState(dto.getState());
        property.setPincode(dto.getPincode());

        // Owner Details
        property.setOwnerName(dto.getOwnerName());
        property.setOwnerPhone(dto.getOwnerPhone());
        property.setOwnerEmail(dto.getOwnerEmail());

        // Status
        property.setStatus(Status.PENDING);

        property.setDateTime(dto.getDateTime());

        // Logged In User
        property.setUser(user.orElse(null));

        try {

            // Upload Images
            List<String> imageUrls = new ArrayList<>();

            if (imageFiles != null) {
                for (MultipartFile file : imageFiles) {

                    if (!file.isEmpty()) {
                        String imageUrl = firebaseStorageService.uploadFile(file);
                        imageUrls.add(imageUrl);
                    }
                }
            }

            property.setImages(imageUrls);

            // Upload Video
            if (video != null && !video.isEmpty()) {

                String videoUrl = firebaseStorageService.uploadFile(video);

                property.setVideoUrl(videoUrl);
            }

            // Upload Layout Map
            if (layoutMap != null && !layoutMap.isEmpty()) {

                String layoutMapUrl = firebaseStorageService.uploadFile(layoutMap);

                property.setLayoutMapImg(layoutMapUrl);
            }

            // Upload Land Map
            if (landMap != null && !landMap.isEmpty()) {

                String landMapUrl = firebaseStorageService.uploadFile(landMap);

                property.setLandMapImg(landMapUrl);
            }

            // Upload 7/12 or Registry Document
            if (documentImage != null && !documentImage.isEmpty()) {

                String documentUrl = firebaseStorageService.uploadFile(documentImage);

                property.setSevenTwelyDoucmnetImg(documentUrl);
            }

        } catch (IOException e) {
            throw new RuntimeException("File upload failed.", e);
        }

        return propertyRepository.save(property);
    }



    public Property editProperty(
            Long propertyId,
            PropertyDto dto,
            List<MultipartFile> imageFiles,
            MultipartFile video,
            MultipartFile layoutMap,
            MultipartFile landMap,
            MultipartFile documentImage) {

        String email = JwtAuthenticationFilter.CURRENT_USER;

        Optional<User> user = userRepository.findByEmail(email);
        Admin admin = adminRepository.findByEmail(email);

        if (user.isEmpty() && admin == null) {
            throw new RuntimeException("User not found");
        }

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new EntityNotFoundException("Property not found"));

        // Basic Details
        property.setTitle(dto.getTitle());
        property.setDescription(dto.getDescription());
        property.setPropertyFor(dto.getPropertyFor());
        property.setPropertyType(dto.getPropertyType());
        property.setPrice(dto.getPrice());
        property.setArea(dto.getArea());

        // Property Details
        property.setBuildUpArea(dto.getBuildUpArea());
        property.setCarpetArea(dto.getCarpetArea());
        property.setPlotArea(dto.getPlotArea());
        property.setRatePerSqft(dto.getRatePerSqft());
        property.setPlotType(dto.getPlotType());
        property.setBrokerage(dto.getBrokerage());
        property.setFacing(dto.getFacing());
        property.setDimension(dto.getDimension());

        // House Details
        property.setBedrooms(dto.getBedrooms());
        property.setBathrooms(dto.getBathrooms());
        property.setFurnishing(dto.getFurnishing());

        // Amenities
        property.setAmenities(dto.getAmenities());

        // Address
        property.setAddress(dto.getAddress());
        property.setLocality(dto.getLocality());
        property.setCity(dto.getCity());
        property.setState(dto.getState());
        property.setPincode(dto.getPincode());

        // Owner Details
        property.setOwnerName(dto.getOwnerName());
        property.setOwnerPhone(dto.getOwnerPhone());
        property.setOwnerEmail(dto.getOwnerEmail());

        property.setStatus(Status.PENDING);
        property.setDateTime(dto.getDateTime());
        property.setUser(user.orElse(null));

        try {

            // Images
            if (imageFiles != null && !imageFiles.isEmpty()) {

                List<String> imageUrls = new ArrayList<>();

                for (MultipartFile file : imageFiles) {

                    if (!file.isEmpty()) {
                        imageUrls.add(firebaseStorageService.uploadFile(file));
                    }
                }

                property.setImages(imageUrls);
            }

            // Video
            if (video != null && !video.isEmpty()) {

                String videoUrl = firebaseStorageService.uploadFile(video);

                property.setVideoUrl(videoUrl);
            }

            // Layout Map
            if (layoutMap != null && !layoutMap.isEmpty()) {

                String layoutMapUrl = firebaseStorageService.uploadFile(layoutMap);

                property.setLayoutMapImg(layoutMapUrl);
            }

            // Land Map
            if (landMap != null && !landMap.isEmpty()) {

                String landMapUrl = firebaseStorageService.uploadFile(landMap);

                property.setLandMapImg(landMapUrl);
            }

            // Document
            if (documentImage != null && !documentImage.isEmpty()) {

                String documentUrl = firebaseStorageService.uploadFile(documentImage);

                property.setSevenTwelyDoucmnetImg(documentUrl);
            }

        } catch (IOException e) {
            throw new RuntimeException("File upload failed.", e);
        }

        return propertyRepository.save(property);
    }





    public Property openeditProperty(Long propertyId,
                                     PropertyDto dto,
                                     List<MultipartFile> images,
                                     MultipartFile video,
                                     MultipartFile layoutMap,
                                     MultipartFile landMap,
                                     MultipartFile documentImage) {


        String email = JwtAuthenticationFilter.CURRENT_USER;

        User loggedInUser = null;
        Admin admin = null;

        if (email != null && !email.isBlank()) {
            loggedInUser = userRepository.findByEmail(email).orElse(null);
            admin = adminRepository.findByEmail(email);
        }


        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new EntityNotFoundException("Property not found"));

        // Basic Details
        property.setTitle(dto.getTitle());
        property.setDescription(dto.getDescription());
        property.setPropertyFor(dto.getPropertyFor());
        property.setPropertyType(dto.getPropertyType());
        property.setPrice(dto.getPrice());
        property.setArea(dto.getArea());

        // Property Details
        property.setBuildUpArea(dto.getBuildUpArea());
        property.setCarpetArea(dto.getCarpetArea());
        property.setPlotArea(dto.getPlotArea());
        property.setRatePerSqft(dto.getRatePerSqft());
        property.setPlotType(dto.getPlotType());
        property.setBrokerage(dto.getBrokerage());

        // House Details
        property.setBedrooms(dto.getBedrooms());
        property.setBathrooms(dto.getBathrooms());
        property.setFurnishing(dto.getFurnishing());
        property.setFacing(dto.getFacing());
        property.setDimension(dto.getDimension());

        // Amenities
        property.setAmenities(dto.getAmenities());

        // Address
        property.setAddress(dto.getAddress());
        property.setLocality(dto.getLocality());
        property.setCity(dto.getCity());
        property.setState(dto.getState());
        property.setPincode(dto.getPincode());

        // Owner Details
        property.setOwnerName(dto.getOwnerName());
        property.setOwnerPhone(dto.getOwnerPhone());
        property.setOwnerEmail(dto.getOwnerEmail());
        property.setDateTime(dto.getDateTime());

        property.setStatus(Status.PENDING);
        if (loggedInUser != null) {
            property.setUser(loggedInUser);
        } else if (admin != null) {
            property.setUser(loggedInUser);
        }

        try {

            // Images
            if (images!= null && !images.isEmpty()) {

                List<String> imageUrls = new ArrayList<>();

                for (MultipartFile file : images) {

                    if (!file.isEmpty()) {
                        imageUrls.add(firebaseStorageService.uploadFile(file));
                    }
                }

                property.setImages(imageUrls);
            }

            // Video
            if (video != null && !video.isEmpty()) {

                String videoUrl = firebaseStorageService.uploadFile(video);

                property.setVideoUrl(videoUrl);
            }

            // Layout Map
            if (layoutMap != null && !layoutMap.isEmpty()) {

                String layoutMapUrl = firebaseStorageService.uploadFile(layoutMap);

                property.setLayoutMapImg(layoutMapUrl);
            }

            // Land Map
            if (landMap != null && !landMap.isEmpty()) {

                String landMapUrl = firebaseStorageService.uploadFile(landMap);

                property.setLandMapImg(landMapUrl);
            }

            // Document
            if (documentImage != null && !documentImage.isEmpty()) {

                String documentUrl = firebaseStorageService.uploadFile(documentImage);

                property.setSevenTwelyDoucmnetImg(documentUrl);
            }

        } catch (IOException e) {
            throw new RuntimeException("File upload failed.", e);
        }

        return propertyRepository.save(property);


    }

    @Transactional(readOnly = true)
    public Page<Property> fetchProperties(Pageable pageable) {
        Page<Property> properties = propertyRepository.findAll(pageable);

        // Force-load lazy collections NOW, while the transaction/connection is open.
        properties.getContent().forEach(p -> {
            if (p.getImages() != null) p.getImages().size();
        });

        return properties;
        // transaction closes here -> DB connection released immediately
    }

    public void signUrls(List<Property> content) {
        List<CompletableFuture<Void>> tasks = new ArrayList<>();

        for (Property p : content) {
            // Every image gets its OWN task — not one task per property.
            if (p.getImages() != null && !p.getImages().isEmpty()) {
                List<String> images = p.getImages();

                List<CompletableFuture<String>> imageTasks = images.stream()
                        .filter(Objects::nonNull)
                        .map(url -> CompletableFuture.supplyAsync(
                                () -> getSignedUrlSafely(url), signingPool))
                        .toList();

                tasks.add(CompletableFuture.allOf(imageTasks.toArray(new CompletableFuture[0]))
                        .thenRun(() -> p.setImages(
                                imageTasks.stream().map(CompletableFuture::join).toList())));
            }
            // Single-URL fields — one task each.
            tasks.add(supplyAsyncSafe(p.getVideoUrl(), p::setVideoUrl));
            tasks.add(supplyAsyncSafe(p.getLayoutMapImg(), p::setLayoutMapImg));
            tasks.add(supplyAsyncSafe(p.getLandMapImg(), p::setLandMapImg));
            tasks.add(supplyAsyncSafe(p.getSevenTwelyDoucmnetImg(), p::setSevenTwelyDoucmnetImg));
        }

        // Wait for everything — safe here because no DB connection is being held.
        CompletableFuture.allOf(tasks.toArray(new CompletableFuture[0])).join();
    }

    private CompletableFuture<Void> supplyAsyncSafe(String url, Consumer<String> setter) {
        if (url == null) return CompletableFuture.completedFuture(null);
        return CompletableFuture.supplyAsync(() -> getSignedUrlSafely(url), signingPool)
                .thenAccept(setter);
    }

    private String getSignedUrlSafely(String url) {
        try {
            return firebaseStorageService.generateSignedUrl(url); // your existing S3/whatever signing call
        } catch (Exception e) {
            // don't let one bad URL blow up the whole batch
            return url; // or null, or a placeholder — your call
        }
    }



    // @Transactional(readOnly = true)
    public Page<Property> getAllProperties(Pageable pageable) {
        Page<Property> properties = fetchProperties(pageable);
        signUrls(properties.getContent());
        return properties;
    }

    @PreDestroy
    public void shutdown() {
        signingPool.shutdown();
    }




//    public Property editProperty(Long propertyId, PropertyDto dto, List<MultipartFile> imageFiles) {
//        String email = JwtAuthenticationFilter.CURRENT_USER;
//
//        Optional<User> user = userRepository.findByEmail(email);
//        Admin admin = adminRepository.findByEmail(email);
//
//        if (user.isEmpty() && admin == null) {
//            throw new RuntimeException("User not found");
//        }
//
//        Property property = propertyRepository.findById(propertyId)
//                .orElseThrow(() -> new EntityNotFoundException("Property not found"));
//
//        property.setTitle(dto.getTitle());
//        property.setDescription(dto.getDescription());
//        property.setPropertyFor(dto.getPropertyFor());
//        property.setPropertyType(dto.getPropertyType());
//        property.setPrice(dto.getPrice());
//        property.setArea(dto.getArea());
//        property.setBedrooms(dto.getBedrooms());
//        property.setBathrooms(dto.getBathrooms());
//        property.setFurnishing(dto.getFurnishing());
//        property.setAmenities(dto.getAmenities());
//        property.setAddress(dto.getAddress());
//        property.setLocality(dto.getLocality());
//        property.setCity(dto.getCity());
//        property.setState(dto.getState());
//        property.setPincode(dto.getPincode());
//        property.setStatus(Status.PENDING);
//        property.setOwnerName(dto.getOwnerName());
//        property.setOwnerEmail(dto.getOwnerEmail());
//        property.setOwnerPhone(dto.getOwnerPhone());
//        property.setUser(user.orElse(null));  // only if changed
//
//        // Optional: Replace images if new ones are uploaded
//        if (imageFiles != null && !imageFiles.isEmpty()) {
//            List<String> imageUrls = new ArrayList<>();
//            for (MultipartFile file : imageFiles) {
//                try {
//                    String imageUrl = firebaseStorageService.uploadFile(file);
//                    imageUrls.add(imageUrl);
//                } catch (IOException e) {
//                    throw new RuntimeException("Failed to upload image: " + file.getOriginalFilename(), e);
//                }
//            }
//            property.setImages(imageUrls);
//        }
//
//        return propertyRepository.save(property);
//    }



//    public List<Property> getAllProperties() {
//
//        List<Property> properties = propertyRepository.findAll();
//
//        for (Property property : properties) {
//
//            // Images
//            if (property.getImages() != null) {
//
//                List<String> signedImages = property.getImages().stream()
//                        .filter(Objects::nonNull)
//                        .map(this::getSignedUrlSafely)
//                        .toList();
//
//                property.setImages(signedImages);
//            }
//
//            // Video
//            property.setVideoUrl(getSignedUrlSafely(property.getVideoUrl()));
//
//            // Layout Map
//            property.setLayoutMapImg(getSignedUrlSafely(property.getLayoutMapImg()));
//
//            // Land Map
//            property.setLandMapImg(getSignedUrlSafely(property.getLandMapImg()));
//
//            // 7/12 Document
//            property.setSevenTwelyDoucmnetImg(
//                    getSignedUrlSafely(property.getSevenTwelyDoucmnetImg()));
//        }
//
//        return properties;
//    }


//    private String getSignedUrlSafely(String path) {
//
//        if (path == null || path.isBlank()) {
//            return null;
//        }
//
//        try {
//
//            // Already a complete URL
//            if (path.startsWith("http")) {
//                return path;
//            }
//
//            return firebaseStorageService.attachSignedUrls(path);
//
//        } catch (Exception e) {
//
//            System.out.println("File not found : " + path);
//
//            return null;
//        }
//    }

    public Property createProperty1(PropertyDto dto, List<MultipartFile> images) {

        Property property = new Property();
        property.setTitle(dto.getTitle());
        property.setDescription(dto.getDescription());
        property.setPropertyFor(dto.getPropertyFor());
        property.setPropertyType(dto.getPropertyType());
        property.setPrice(dto.getPrice());
        property.setArea(dto.getArea());
        property.setBedrooms(dto.getBedrooms());
        property.setBathrooms(dto.getBathrooms());
        property.setFurnishing(dto.getFurnishing());
        property.setAmenities(dto.getAmenities());
        property.setAddress(dto.getAddress());
        property.setLocality(dto.getLocality());
        property.setCity(dto.getCity());
        property.setState(dto.getState());
        property.setPincode(dto.getPincode());
        property.setStatus(Status.PENDING);
        property.setFacing(dto.getFacing());
        property.setDimension(dto.getDimension());
        property.setDateTime(dto.getDateTime());

        List<String> imageUrls = new ArrayList<>();
        for (MultipartFile file : images) {
            try {
                String imageUrl = firebaseStorageService.uploadFile(file);
                imageUrls.add(imageUrl);
            } catch (IOException e) {
                throw new RuntimeException("Failed to upload image: " + file.getOriginalFilename(), e);
            }
        }

        property.setImages(imageUrls);
        return propertyRepository.save(property);
    }



    public List<Property> getPropertiesByCurrentUser(String email) {

        List<Property> properties = propertyRepository.findByUserEmail(email);

        properties.forEach(property -> {
            property.setImages(processImages(property.getImages()));
            property.setVideoUrl(getSignedUrlSafely(property.getVideoUrl()));
            property.setLayoutMapImg(getSignedUrlSafely(property.getLayoutMapImg()));
            property.setLandMapImg(getSignedUrlSafely(property.getLandMapImg()));
            property.setSevenTwelyDoucmnetImg(getSignedUrlSafely(property.getSevenTwelyDoucmnetImg()));
        });

        return properties;
    }


    @Transactional(readOnly = true)
    public Optional<Property> getPropertyById(Long id) {

        Optional<Property> optionalProperty = propertyRepository.findById(id);

        optionalProperty.ifPresent(property -> {
            if (property.getImages() != null) {
                property.getImages().size(); // force-load lazy collection while tx is open
            }
        });

        return optionalProperty;
    }

    public Optional<Property> getPropertyWithSignedUrls(Long id) {
        Optional<Property> optionalProperty = getPropertyById(id);

        optionalProperty.ifPresent(this::signSingleProperty);

        return optionalProperty;
    }

    private void signSingleProperty(Property property) {
        List<CompletableFuture<Void>> tasks = new ArrayList<>();

        // Images — one task per image, not sequential
        if (property.getImages() != null && !property.getImages().isEmpty()) {
            List<String> images = property.getImages();

            List<CompletableFuture<String>> imageTasks = images.stream()
                    .filter(Objects::nonNull)
                    .map(url -> CompletableFuture.supplyAsync(
                            () -> getSignedUrlSafely(url), signingPool))
                    .toList();

            tasks.add(CompletableFuture.allOf(imageTasks.toArray(new CompletableFuture[0]))
                    .thenRun(() -> property.setImages(
                            imageTasks.stream().map(CompletableFuture::join).toList())));
        }

        // Single-URL fields — one task each, run in parallel with images and each other
        tasks.add(supplyAsyncSafe(property.getVideoUrl(), property::setVideoUrl));
        tasks.add(supplyAsyncSafe(property.getLayoutMapImg(), property::setLayoutMapImg));
        tasks.add(supplyAsyncSafe(property.getLandMapImg(), property::setLandMapImg));
        tasks.add(supplyAsyncSafe(property.getSevenTwelyDoucmnetImg(), property::setSevenTwelyDoucmnetImg));

        CompletableFuture.allOf(tasks.toArray(new CompletableFuture[0])).join();
    }




//    public Optional<Property> getPropertyById(Long id) {
//
//        Optional<Property> optionalProperty = propertyRepository.findById(id);
//
//        optionalProperty.ifPresent(property -> {
//
//            // Images
//            property.setImages(processImages(property.getImages()));
//
//            // Video
//            property.setVideoUrl(getSignedUrlSafely(property.getVideoUrl()));
//
//            // Layout Map
//            property.setLayoutMapImg(getSignedUrlSafely(property.getLayoutMapImg()));
//
//            // Land Map
//            property.setLandMapImg(getSignedUrlSafely(property.getLandMapImg()));
//
//            // 7/12 / Registry Document
//            property.setSevenTwelyDoucmnetImg(
//                    getSignedUrlSafely(property.getSevenTwelyDoucmnetImg())
//            );
//        });
//
//        return optionalProperty;
//    }




    public Property updateStatus(Long id, Status status) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Property not found"));

        property.setStatus(status);
        return propertyRepository.save(property);
    }

    // ---------------------------------------------------------------
    // FETCH — ACCEPTED PROPERTIES ONLY (paginated)
    // ---------------------------------------------------------------
    @Transactional(readOnly = true)
    public Page<Property> fetchAcceptedProperties(Pageable pageable) {
        Page<Property> properties = propertyRepository.findByStatus(Status.ACCEPTED, pageable);

        properties.getContent().forEach(p -> {
            if (p.getImages() != null) p.getImages().size(); // force-load lazy collection
        });

        return properties;
        // transaction closes here -> DB connection released immediately
    }

   // @Transactional(readOnly = true)
    public Page<Property> getAcceptedProperties(Pageable pageable) {

        Page<Property> properties = fetchAcceptedProperties(pageable);
        signUrls(properties.getContent());
        return properties;
    }

//    private void signImages(Property property, List<String> imagesSnapshot) {
//        if (imagesSnapshot.isEmpty()) return;
//
//        List<String> updatedImages = imagesSnapshot.parallelStream()
//                .map(image -> {
//                    try {
//                        if (image != null && image.startsWith("http")) {
//                            return image;
//                        } else if (image != null && !image.isEmpty()) {
//                            return firebaseStorageService.attachSignedUrls(image);
//                        }
//                        return null;
//                    } catch (Exception e) {
//                        System.out.println("Image not found: " + image);
//                        return "https://via.placeholder.com/300";
//                    }
//                })
//                .filter(Objects::nonNull)
//                .toList();
//
//        property.setImages(updatedImages);
//    }


//    public List<Property> getAcceptedProperties() {
//
//        List<Property> properties = propertyRepository.findByStatus(Status.ACCEPTED);
//
//        for (Property property : properties) {
//
//            List<String> updatedImages = new ArrayList<>();
//
//            if (property.getImages() != null) {
//
//                for (String image : property.getImages()) {
//
//                    try {
//
//                        if (image != null && image.startsWith("http")) {
//                            updatedImages.add(image);
//                        }
//                        else if (image != null && !image.isEmpty()) {
//                            String signedUrl = firebaseStorageService.attachSignedUrls(image);
//                            updatedImages.add(signedUrl);
//                        }
//
//                    } catch (Exception e) {
//                        System.out.println("Image not found: " + image);
//
//                        // fallback image (optional)
//                        updatedImages.add("https://via.placeholder.com/300");
//                    }
//                }
//            }
//
//            property.setImages(updatedImages);
//        }
//
//        return properties;
//    }

    public void deleteProperty(Long propertyId) {

        String email = JwtAuthenticationFilter.CURRENT_USER;

        Optional<User> user = userRepository.findByEmail(email);
        Admin admin = adminRepository.findByEmail(email);

        if (user.isEmpty() && admin == null) {
            throw new RuntimeException("User not authorized");
        }

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        // Optional: allow only owner or admin
        if (admin == null && property.getUser() != null &&
                !property.getUser().getEmail().equals(email)) {
            throw new RuntimeException("You are not allowed to delete this property");
        }

        propertyRepository.delete(property);
    }


//helper method

    private List<String> processImages(List<String> images) {

        List<String> updatedImages = new ArrayList<>();

        if (images != null) {
            for (String image : images) {
                try {
                    if (image != null && image.startsWith("http")) {
                        updatedImages.add(image);
                    } else if (image != null && !image.isEmpty()) {
                        updatedImages.add(firebaseStorageService.attachSignedUrls(image));
                    }
                } catch (Exception e) {
                    System.out.println("Image not found: " + image);
                    updatedImages.add("https://via.placeholder.com/300");
                }
            }
        }

        return updatedImages;
    }

    public List<Property> getPropertiesByUserId(Long userId) {
        return propertyRepository.findByUserId(userId);

    }

    public Property createPublicProperty(
            PropertyDto dto,
            List<MultipartFile> imageFiles,
            MultipartFile video,
            MultipartFile layoutMap,
            MultipartFile landMap,
            MultipartFile documentImage) {

        Property property = new Property();

        // Basic Details
        property.setTitle(dto.getTitle());
        property.setDescription(dto.getDescription());
        property.setPropertyFor(dto.getPropertyFor());
        property.setPropertyType(dto.getPropertyType());
        property.setPrice(dto.getPrice());
        property.setArea(dto.getArea());

        // Property Details
        property.setBuildUpArea(dto.getBuildUpArea());
        property.setCarpetArea(dto.getCarpetArea());
        property.setPlotArea(dto.getPlotArea());
        property.setRatePerSqft(dto.getRatePerSqft());
        property.setPlotType(dto.getPlotType());
        property.setBrokerage(dto.getBrokerage());
        property.setFacing(dto.getFacing());
        property.setDimension(dto.getDimension());

        // House Details
        property.setBedrooms(dto.getBedrooms());
        property.setBathrooms(dto.getBathrooms());
        property.setFurnishing(dto.getFurnishing());

        // Amenities
        property.setAmenities(dto.getAmenities());

        // Address
        property.setAddress(dto.getAddress());
        property.setLocality(dto.getLocality());
        property.setCity(dto.getCity());
        property.setState(dto.getState());
        property.setPincode(dto.getPincode());

        // Owner Details
        property.setOwnerName(dto.getOwnerName());
        property.setOwnerPhone(dto.getOwnerPhone());
        property.setOwnerEmail(dto.getOwnerEmail());

        // Default Status
        property.setStatus(Status.PENDING);
        property.setDateTime(dto.getDateTime());

        // No logged-in user
        property.setUser(null);

        try {

            // Upload Images
            List<String> imageUrls = new ArrayList<>();

            if (imageFiles != null) {
                for (MultipartFile file : imageFiles) {
                    if (!file.isEmpty()) {
                        imageUrls.add(firebaseStorageService.uploadFile(file));
                    }
                }
            }
            property.setImages(imageUrls);

            // Upload Video
            if (video != null && !video.isEmpty()) {
                property.setVideoUrl(firebaseStorageService.uploadFile(video));
            }

            // Upload Layout Map
            if (layoutMap != null && !layoutMap.isEmpty()) {
                property.setLayoutMapImg(firebaseStorageService.uploadFile(layoutMap));
            }

            // Upload Land Map
            if (landMap != null && !landMap.isEmpty()) {
                property.setLandMapImg(firebaseStorageService.uploadFile(landMap));
            }

            // Upload Document
            if (documentImage != null && !documentImage.isEmpty()) {
                property.setSevenTwelyDoucmnetImg(firebaseStorageService.uploadFile(documentImage));
            }

        } catch (IOException e) {
            throw new RuntimeException("File upload failed.", e);
        }

        return propertyRepository.save(property);
    }


//    public List<Property> getAllProperties() {
//        return propertyRepository.findAll();
//    }




//    public List<Property> getAllProperties() {
//
//        List<Property> properties = propertyRepository.findAll();
//
//        for (Property property : properties) {
//
//            List<String> updatedImages = new ArrayList<>();
//
//            if (property.getImages() != null) {
//
//                for (String image : property.getImages()) {
//
//                    try {
//
//                        // If already a full URL → use directly
//                        if (image != null && image.startsWith("http")) {
//                            updatedImages.add(image);
//                        }
//                        // Otherwise generate signed URL
//                        else if (image != null && !image.isEmpty()) {
//                            String signedUrl = firebaseStorageService.attachSignedUrls(image);
//                            updatedImages.add(signedUrl);
//                        }
//
//                    } catch (Exception e) {
//                        // Prevent API crash
//                        System.out.println("Image not found: " + image);
//
//                        // Optional fallback image
//                        updatedImages.add("https://via.placeholder.com/300");
//                    }
//                }
//            }
//
//            property.setImages(updatedImages);
//        }
//
//        return properties;
//    }



    //    public Optional<Property> getPropertyById(Long id) {
//
//        Optional<Property> optionalProperty = propertyRepository.findById(id);
//
//        optionalProperty.ifPresent(property ->
//                property.setImages(processImages(property.getImages()))
//        );
//
//        return optionalProperty;
//    }




    //    public List<Property> getAcceptedProperties() {
//        return propertyRepository.findByStatus(Status.ACCEPTED);
//    }


//    public List<Property> getPropertiesByCurrentUser(String email) {
//        return propertyRepository.findByUserEmail(email);
//
//    }
//



//    public List<Property> getPropertiesByCurrentUser(String email) {
//
//        List<Property> properties = propertyRepository.findByUserEmail(email);
//
//        for (Property property : properties) {
//            property.setImages(processImages(property.getImages()));
//
//        }
//
//        property.setImages(processImages(property.getImages()));
//
//        property.setVideoUrl(processFile(property.getVideoUrl()));
//
//        property.setLayoutMapImg(processFile(property.getLayoutMapImg()));
//
//        property.setLandMapImg(processFile(property.getLandMapImg()));
//
//        property.setSevenTwelyDoucmnetImg(
//                processFile(property.getSevenTwelyDoucmnetImg()));
//        return properties;
//    }


    //    public Property createProperty(PropertyDto dto, List<MultipartFile> imageFiles) {
//        String email = JwtAuthenticationFilter.CURRENT_USER;
//
//        Optional<User> user = userRepository.findByEmail(email);
//        Admin admin = adminRepository.findByEmail(email);
//
//        if (user.isEmpty() && admin == null) {
//            throw new RuntimeException("User not found");
//        }
//
//        Property property = new Property();
//        property.setTitle(dto.getTitle());
//        property.setDescription(dto.getDescription());
//        property.setPropertyFor(dto.getPropertyFor());
//        property.setPropertyType(dto.getPropertyType());
//        property.setPrice(dto.getPrice());
//        property.setArea(dto.getArea());
//        property.setBedrooms(dto.getBedrooms());
//        property.setBathrooms(dto.getBathrooms());
//        property.setFurnishing(dto.getFurnishing());
//        property.setAmenities(dto.getAmenities());
//        property.setAddress(dto.getAddress());
//        property.setLocality(dto.getLocality());
//        property.setCity(dto.getCity());
//        property.setState(dto.getState());
//        property.setPincode(dto.getPincode());
//        property.setStatus(Status.PENDING);
//        property.setUser(user.orElse(null));  // Regular user, set user
//
//
//        List<String> imageUrls = new ArrayList<>();
//        for (MultipartFile file : imageFiles) {
//            try {
//                String imageUrl = firebaseStorageService.uploadFile(file);
//                imageUrls.add(imageUrl);
//            } catch (IOException e) {
//                throw new RuntimeException("Failed to upload image: " + file.getOriginalFilename(), e);
//            }
//        }
//
//
//        property.setImages(imageUrls);
//        return propertyRepository.save(property);
//    }

}
