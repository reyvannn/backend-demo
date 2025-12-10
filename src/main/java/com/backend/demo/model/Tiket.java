package com.backend.demo.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Tiket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Column(name = "id_penumpang")
    @NotNull(message = "ID penumpang tidak boleh kosong")
    private Long idPenumpang;

    @Column(name = "id_travel")
    @NotNull(message = "ID travel tidak boleh kosong")
    private Long idTravel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_penumpang", insertable = false, updatable = false)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Penumpang penumpang;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_travel", insertable = false, updatable = false)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Travel travel;

    private LocalDateTime jadwal;
}