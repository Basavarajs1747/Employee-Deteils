package com.address.model.dto;

import lombok.Data;

import java.util.List;

@Data


public class AddressRequest {
    private Long  empId;
    private List<AddressRequestDto> addressRequestDtoList;

    public Long getEmpId() {
        return empId;
    }

    public void setEmpId(Long empId) {
        this.empId = empId;
    }

    public List<AddressRequestDto> getAddressRequestDtoList() {
        return addressRequestDtoList;
    }

    public void setAddressRequestDtoList(List<AddressRequestDto> addressRequestDtoList) {
        this.addressRequestDtoList = addressRequestDtoList;
    }
}
