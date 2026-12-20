package com.example.operations_service.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.util.UUID;

@Embeddable//this class attributes can be used in other class
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class SettlementPaymentId  {

    private UUID settlementId;

    private UUID paymentId;
}
//mostly base entity is not used with embeddable class,because base entity is to be extended by entity and not embedded by it
