package com.pasteleria.backend.config;

import com.pasteleria.backend.models.*;
import com.pasteleria.backend.repositories.ProductRepository;
import com.pasteleria.backend.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataLoader {

  @Bean
  CommandLineRunner initData(UserRepository users,
                             ProductRepository products,
                             PasswordEncoder encoder) {
    return args -> {
      // ===== Productos =====
      if (products.count() == 0) {
        products.saveAll(List.of(
          p("Torta de Chocolate Clásica",
            "Bizcocho húmedo de cacao 1 kg con ganache de chocolate.",
            "65.00",
            "https://images.unsplash.com/photo-1541782814456-3086f380d070",
            "Tortas", true),
          p("Red Velvet",
            "Torta red velvet con frosting de queso crema.",
            "72.00",
            "https://images.unsplash.com/photo-1551024601-bec78aea704b",
            "Tortas", true),
          p("Cheesecake de Fresa",
            "Base de galleta y coulis de fresa artesanal.",
            "45.00",
            "https://images.unsplash.com/photo-1505253758473-96b7015fcd40",
            "Postres", true),
          p("Tres Leches",
            "Clásico pastel tres leches con merengue flameado.",
            "58.00",
            "https://images.unsplash.com/photo-1625944527730-494d5c8f4d1f",
            "Tortas", true),
          p("Pie de Limón",
            "Relleno cítrico y merengue italiano.",
            "38.00",
            "https://images.unsplash.com/photo-1519681393784-d120267933ba",
            "Postres", true),
          p("Cupcakes Vainilla (6u)",
            "Esponjosos, con buttercream de vainilla.",
            "24.00",
            "https://images.unsplash.com/photo-1534353473418-4cfa6c56fd38",
            "Cupcakes", true),
          p("Cupcakes Chocolate (6u)",
            "Cacao 60% con frosting de chocolate.",
            "26.00",
            "https://images.unsplash.com/photo-1511911063855-2bf39afa5b42",
            "Cupcakes", true),
          p("Brownies (6u)",
            "Brownies húmedos con nueces.",
            "22.00",
            "https://images.unsplash.com/photo-1511389026070-a14ae610a1be",
            "Postres", true),
          p("Alfajores (12u)",
            "Rellenos de manjar blanco y coco.",
            "28.00",
            "https://images.unsplash.com/photo-1542528180-0b3f3e0c2e4d",
            "Galletas", true),
          p("Galletas Decoradas (6u)",
            "Galletas de mantequilla con glaseado real.",
            "25.00",
            "https://images.unsplash.com/photo-1606313564200-e75d5ebc1b6f",
            "Galletas", true),
          p("Tarta de Manzana",
            "Manzana caramelizada y masa sablé.",
            "40.00",
            "https://images.unsplash.com/photo-1541782814456-3086f380d070",
            "Postres", true),
          p("Selva Negra",
            "Bizcocho de chocolate, cerezas y crema.",
            "69.00",
            "https://images.unsplash.com/photo-1563805042-7684c019e1cb",
            "Tortas", true)
        ));
      }

      // ===== Usuarios por rol (ADMIN / DELIVERY / CLIENTE) =====
      if (users.findByEmail("admin@pasteleria.com").isEmpty()) {
        var u = new com.pasteleria.backend.models.User();
        u.setNombre("Administrador");
        u.setEmail("admin@pasteleria.com");
        u.setTelefono("999888777");
        u.setPassword(encoder.encode("admin123"));
        u.setRol(Role.ADMIN);
        u.setActivo(true);
        users.save(u);
      }
      if (users.findByEmail("delivery@pasteleria.com").isEmpty()) {
        var u = new com.pasteleria.backend.models.User();
        u.setNombre("Carlos Delivery");
        u.setEmail("delivery@pasteleria.com");
        u.setTelefono("999777666");
        u.setPassword(encoder.encode("delivery123"));
        u.setRol(Role.DELIVERY);
        u.setActivo(true);
        users.save(u);
      }
      if (users.findByEmail("maria@gmail.com").isEmpty()) {
        var u = new com.pasteleria.backend.models.User();
        u.setNombre("María Cliente");
        u.setEmail("maria@gmail.com");
        u.setTelefono("999666555");
        u.setPassword(encoder.encode("cliente123"));
        u.setRol(Role.CLIENTE);
        u.setActivo(true);
        users.save(u);
      }
    };
  }

  @Bean
  CommandLineRunner fixSchema(JdbcTemplate jdbcTemplate) {
    return args -> {
      try {
        jdbcTemplate.execute("ALTER TABLE orders MODIFY COLUMN metodo_pago VARCHAR(16) NOT NULL");
      } catch (Exception ignored) {}
      try {
        jdbcTemplate.execute("ALTER TABLE orders MODIFY COLUMN estado_pago VARCHAR(16) NOT NULL");
      } catch (Exception ignored) {}
    };
  }

  private Product p(String nombre, String desc, String precio,
                    String imagenUrl, String categoria, boolean disponible) {
    Product pr = new Product();
    pr.setNombre(nombre);
    pr.setDescripcion(desc);
    pr.setPrecio(new BigDecimal(precio));
    pr.setImagenUrl(imagenUrl);
    pr.setCategoria(categoria);
    pr.setDisponible(disponible);
    return pr;
  }
}
