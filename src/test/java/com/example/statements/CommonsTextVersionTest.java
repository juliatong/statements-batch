package com.example.statements;

import static org.assertj.core.api.Assertions.assertThat;

import org.apache.commons.text.StringSubstitutor;
import org.junit.jupiter.api.Test;

class CommonsTextVersionTest {

    @Test
    void loadsPatchedCommonsTextVersion() {
        assertThat(StringSubstitutor.class.getPackage().getImplementationVersion())
                .as("Commons Text runtime version for CVE-2022-42889")
                .isEqualTo("1.10.0");
    }
}
