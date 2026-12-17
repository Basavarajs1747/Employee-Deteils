package com.address.service.impl;

import com.address.model.dto.AddressDto;
import com.address.model.dto.AddressRequest;
import com.address.model.dto.AddressRequestDto;
import com.address.model.entity.Address;
import com.address.repository.AddressRepository;
import com.address.service.AddressService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;

    private final ModelMapper modelmapper;

    public AddressServiceImpl(AddressRepository addressRepository,
                              ModelMapper modelMapper) {
        this.addressRepository = addressRepository;
        this.modelmapper = modelMapper;


    }


    @Override
    public AddressDto saveAddress(AddressRequest addressRequest) {
        // TODO: check if employee exists

        List<Address> listTosave = new ArrayList<>();
        for (AddressRequestDto addressRequestDto : addressRequest.getAddressRequestDtoList()) {

            Address address = new Address();
            address.setStreet(addressRequestDto.getStreet());
            address.setPinCode(addressRequestDto.getPincode());
            address.setCity(addressRequestDto.getCity());
            address.setCountry(addressRequestDto.getCountry());
            address.setAddressType(addressRequestDto.getAddressType());
            address.setEmpId(addressRequest.getEmpId());
            listTosave.add(address);
        }

        List<Address> saveAddress = addressRepository.saveAll(listTosave);
        return saveAddress.stream().map(address -> modelmapper.map(address, AddressDto.class)).toList().get(0);
    }
    @Override
    public AddressDto updateAdress(AddressRequest addressRequest) {
        return null;
    }

    @Override
    public AddressDto getSingleAddress(Long id) {
        return null;
    }

    @Override
    public List<AddressDto> getAllAddress() {
        return List.of();
    }
}


