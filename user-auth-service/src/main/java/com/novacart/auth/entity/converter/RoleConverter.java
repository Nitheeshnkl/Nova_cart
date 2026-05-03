package com.novacart.auth.entity.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import com.novacart.auth.enums.ERole;

@Converter(autoApply = true)
public class RoleConverter implements AttributeConverter<ERole, String> {

    @Override
    public String convertToDatabaseColumn(ERole status) {
        if(status == null){
            return null;
        }
        return status.getLabel();
    }

    @Override
    public ERole convertToEntityAttribute(String label) {
        if(label == null){
            return null;
        }
        return switch(label) {
            case "ROLE_ADMIN" -> ERole.ROLE_ADMIN;
            case "ROLE_USER" -> ERole.ROLE_USER;
            default -> throw new IllegalArgumentException("Unknown role: " + label);
        };
    }
}
