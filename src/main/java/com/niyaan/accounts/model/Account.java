package com.niyaan.accounts.model;

public record Account(
        Long id,
        String name,
        String company,
        Address address
) {}
