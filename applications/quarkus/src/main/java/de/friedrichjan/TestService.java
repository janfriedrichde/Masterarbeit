package de.friedrichjan;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;

@ApplicationScoped
public class TestService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    private final SecureRandom random = new SecureRandom();
    private static final int ITERATIONS = 600_000;

    public TestService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Transactional
    public ProductDto fetchProduct(long id) {
        return productMapper.map(productRepository.findByIdOptional(id).orElseThrow());
    }

    public record PasswordResponse(String hashedPassword, String salt, long millis) {}

    public PasswordResponse hashPassword(String password) {
        try {
            long millis = System.currentTimeMillis();
            byte[] salt = new byte[16];
            random.nextBytes(salt);
            KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, 256);
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] hash = factory.generateSecret(spec).getEncoded();
            return new PasswordResponse(Base64.getEncoder().encodeToString(hash),
                                        Base64.getEncoder().encodeToString(salt),
                                        System.currentTimeMillis() - millis);
        }
        catch (java.security.NoSuchAlgorithmException | java.security.spec.InvalidKeySpecException e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }

    public long fib(int n) {
        if (n <= 1) {
            return n;
        }
        return fib(n - 1) + fib(n - 2);
    }

}
