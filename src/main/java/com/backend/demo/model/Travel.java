package com.backend.demo.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class Travel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Column(name = "nama_travel")
    @NotBlank(message = "Nama travel tidak boleh kosong")
    private String namaTravel;


    @Column(name = "no_telp")
    @NotBlank(message = "Nomor telepon tidak boleh kosong")
    private String nomorTelepon;

    private String alamat;

    @Column(name = "no_polisi")
    @NotBlank(message = "Nomor polisi tidak boleh kosong")
    private String nomorPolisi;

    @Column(name = "jenis_bus")
    private String jenisBus;
}