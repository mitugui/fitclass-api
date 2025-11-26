package com.tadinhos.fitclass.domain.gym.dto;

import com.tadinhos.fitclass.domain.address.dto.DataAddressResponse;
import com.tadinhos.fitclass.domain.gym.Gym;

public record DataGymResponse(
        Long id,
        String name,
        String cnpj,
        String phoneNumber,
        DataAddressResponse address) {
    public DataGymResponse(Gym gym) {
        this(
                gym.getId(),
                gym.getName(),
                gym.getCnpj(),
                gym.getPhoneNumber(),
                new DataAddressResponse(gym.getAddress())
        );
    }
}
