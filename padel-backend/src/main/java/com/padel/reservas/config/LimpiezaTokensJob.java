package com.padel.reservas.config;

import com.padel.reservas.repositories.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Slf4j
@Component
@RequiredArgsConstructor
public class LimpiezaTokensJob {

    private final RefreshTokenRepository refreshTokenRepository;

    @Scheduled(cron = "0 0 3 * * *")
    @Transactional
    public void limpiarTokensExpirados() {
        Instant limite = LocalDateTime.now().atZone(ZoneId.systemDefault()).toInstant();
        log.info("[CRON] Ejecutando limpieza de refresh tokens expirados anteriores a {}", limite);
        refreshTokenRepository.deleteAllByExpiryDateBefore(limite);
    }
}
