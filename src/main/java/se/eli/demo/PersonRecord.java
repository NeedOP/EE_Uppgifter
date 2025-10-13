package se.eli.demo;

import javax.validation.constraints.NotBlank;

public record PersonRecord(@NotBlank String name) {

}
