package com.application.fraud.domain.response;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class FraudResponse {

    private Long customerId;
    private Boolean isFraudster;
    private Date createdDate;
    private Date lastModifiedDate;

}
