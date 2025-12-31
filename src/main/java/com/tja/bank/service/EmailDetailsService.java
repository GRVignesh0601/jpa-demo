package com.tja.bank.service;

import com.tja.bank.dto.EmailDetails;

public interface EmailDetailsService {
    void sendEmailDetails(EmailDetails emailDetails);
    void sendEmailWithAttachment(EmailDetails emailDetails);
}
