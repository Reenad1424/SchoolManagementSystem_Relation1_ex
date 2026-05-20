package org.example.schoolmanagment_relationi_ex.Service;

import lombok.RequiredArgsConstructor;
import org.example.schoolmanagment_relationi_ex.Api.ApiException;
import org.example.schoolmanagment_relationi_ex.Model.Address;
import org.example.schoolmanagment_relationi_ex.Model.Teacher;
import org.example.schoolmanagment_relationi_ex.Repository.AddressRepository;
import org.example.schoolmanagment_relationi_ex.Repository.TeacherRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;

    public void addAddress(Integer teacherId, Address address) {
        Teacher teacher = teacherRepository.findTeacherById(teacherId);
        if (teacher == null) throw new ApiException("Teacher not found");

        address.setTeacher(teacher);
        addressRepository.save(address);
    }

    public void updateAddress(Integer teacherId, Address address) {
        Address oldAddress = addressRepository.findAddressById(teacherId);
        if (oldAddress == null) throw new ApiException("Address not found");

        oldAddress.setArea(address.getArea());
        oldAddress.setStreet(address.getStreet());
        oldAddress.setBuildingNumber(address.getBuildingNumber());
        addressRepository.save(oldAddress);
    }

    public void deleteAddress(Integer teacherId) {
        Address address = addressRepository.findAddressById(teacherId);
        if (address == null) throw new ApiException("Address not found");
        addressRepository.delete(address);
    }
}
