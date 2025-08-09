package com.example.banksim.repository;

import jakarta.persistence.*;

@Entity
@Table(name = "Bills")
public class Bills {

    public Bills(Long id, String IBAN, String UAHcard, String UAHcardCVV, String USDcard, String USDcardCVV, String EURcard, String EURcardCVV) {
        this.id = id;
        this.IBAN = IBAN;
        this.UAHcard = UAHcard;
        this.UAHcardCVV = UAHcardCVV;
        this.USDcard = USDcard;
        this.USDcardCVV = USDcardCVV;
        this.EURcard = EURcard;
        this.EURcardCVV = EURcardCVV;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "IBAN")
    private String IBAN;

    @Column(name = "UAHcard")
    private String UAHcard;
    @Column(name = "UAHcardCVV")
    private String UAHcardCVV;
    @Column(name = "UAHcardBalance")
    private Float UAHcardBalance;

    @Column(name = "USDcard")
    private String USDcard;
    @Column(name = "USDcardCVV")
    private String USDcardCVV;
    @Column(name = "USDCardBalance")
    private Float USDcardBalance;

    @Column(name = "EURcard")
    private String EURcard;
    @Column(name = "EURcardCVV")
    private String EURcardCVV;
    @Column(name = "EURCardBalance")
    private Float EURcardBalance;
}
