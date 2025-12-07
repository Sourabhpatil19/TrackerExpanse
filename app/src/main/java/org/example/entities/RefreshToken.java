package org.example.entities;

import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Data
@Builder
@JsonNaming(PropertyNamingStrategy.class)
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tokens")
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String token;

    private Instant expiaryDate;

    @OneToOne
    @JoinColumn(
            name = "id",
          referencedColumnName = "user_id"

    )
   private UserInfo userInfo;
}
