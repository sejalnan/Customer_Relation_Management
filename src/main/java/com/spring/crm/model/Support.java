package com.spring.crm.model;

import com.spring.crm.enums.TicketStatus;
import jakarta.persistence.*;

@Entity
@Table(name="support")
public class Support {
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private Long sid;

    private String subject;

    private String description ;

    @Enumerated
    private TicketStatus ticketStatus;

//● priority
//● createdAt
//● updatedAt
//● createdByEmployeeId
//● assignedToEmployeeId
}
