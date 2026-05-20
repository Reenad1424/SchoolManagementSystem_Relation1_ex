package org.example.schoolmanagment_relationi_ex.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.schoolmanagment_relationi_ex.Api.ApiResponse;
import org.example.schoolmanagment_relationi_ex.Model.Address;
import org.example.schoolmanagment_relationi_ex.Service.AddressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PostMapping("/add/{teacherId}")
    public ResponseEntity<?> addAddress(@PathVariable Integer teacherId, @RequestBody @Valid Address address) {
        addressService.addAddress(teacherId, address);
        return ResponseEntity.status(201).body(new ApiResponse("Address added successfully"));
    }

    @PutMapping("/update/{teacherId}")
    public ResponseEntity<?> updateAddress(@PathVariable Integer teacherId, @RequestBody @Valid Address address) {
        addressService.updateAddress(teacherId, address);
        return ResponseEntity.status(200).body(new ApiResponse("Address updated successfully"));
    }

    @DeleteMapping("/delete/{teacherId}")
    public ResponseEntity<?> deleteAddress(@PathVariable Integer teacherId) {
        addressService.deleteAddress(teacherId);
        return ResponseEntity.status(200).body(new ApiResponse("Address deleted successfully"));
    }
}
