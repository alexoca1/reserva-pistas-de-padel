package com.padel.reservas.config;

import com.padel.reservas.repositories.RefreshTokenRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class LimpiezaTokensJobTest {

    @Mock
    private RefreshTokenRepository refreshTokenRepository;

    @InjectMocks
    private LimpiezaTokensJob limpiezaTokensJob;

    @Test
    void limpiarTokensExpirados_invocaDeleteAllByExpiryDateBefore() {
        Instant antes = Instant.now();
        limpiezaTokensJob.limpiarTokensExpirados();
        Instant despues = Instant.now();

        ArgumentCaptor<Instant> captor = ArgumentCaptor.forClass(Instant.class);
        verify(refreshTokenRepository).deleteAllByExpiryDateBefore(captor.capture());

        Instant usado = captor.getValue();
        assertFalse(usado.isBefore(antes.minusSeconds(2)));
        assertFalse(usado.isAfter(despues.plusSeconds(2)));
    }
}
