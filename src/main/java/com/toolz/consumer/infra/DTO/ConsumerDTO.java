package com.toolz.consumer.infra.DTO;

import java.util.ArrayList;

public record ConsumerDTO(String name, String email, String age, ArrayList<BookDTO> books) {
}

