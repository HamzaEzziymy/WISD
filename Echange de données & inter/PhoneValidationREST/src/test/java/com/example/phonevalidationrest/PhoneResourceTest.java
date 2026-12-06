package com.example.phonevalidationrest;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PhoneResourceTest {

    private final PhoneResource resource = new PhoneResource();

    @Test
    void acceptsValidMobileNumbers() {
        assertTrue(resource.validate("0612345678"));
        assertTrue(resource.validate("0712345678"));
    }

    @Test
    void rejectsInvalidMobileNumbers() {
        assertFalse(resource.validate(null));
        assertFalse(resource.validate(""));
        assertFalse(resource.validate("0512345678"));
        assertFalse(resource.validate("061234567"));
    }
}
