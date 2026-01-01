package com.proj.roomservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "db_sequence")
public class DBSequence {

    @Id
    @Column(name = "seq_key")
    private String key;

    @Column(name = "seq_value")
    private Long value;

    public DBSequence() {}

    public DBSequence(String key, Long value) {
        this.key = key;
        this.value = value;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Long getValue() {
        return value;
    }

    public void setValue(Long value) {
        this.value = value;
    }
}
