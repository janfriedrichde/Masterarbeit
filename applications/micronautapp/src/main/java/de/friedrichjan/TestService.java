package de.friedrichjan;

import io.micronaut.serde.annotation.Serdeable;
import jakarta.inject.Singleton;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;

@Singleton
@RequiredArgsConstructor
public class TestService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    private final SecureRandom random = new SecureRandom();

    @Transactional
    public ProductDto fetchProduct(long id) {
        return productMapper.map(productRepository.findById(id).orElseThrow());
    }

    @Serdeable // required for serialization in Micronaut
    public record PasswordResponse(String hashedPassword, long millis) {}

    @SneakyThrows
    public PasswordResponse hashPassword(String password) {
        long millis = System.currentTimeMillis();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        int iterations = 600_000;
        KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, iterations, 256);
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] hash = factory.generateSecret(spec).getEncoded();
        return new PasswordResponse(Base64.getEncoder().encodeToString(hash), System.currentTimeMillis() - millis);
    }

    public long fib(int n) {
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

}
