package com.address.model.dto;

import com.address.model.enums.AddressType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressDto {
        // dto clas for

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long Id;
        private Long empId;
        private String street;
        private Long pinCode;
        private String city;
        private String country;

        @Enumerated(EnumType.STRING)
        private AddressType addressType;



}
