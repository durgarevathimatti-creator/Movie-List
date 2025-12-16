package com.codegnan.model;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Entity
public class Movie {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long Id;
    private String name;
    private String actor;
    private String actress;
    private String director;
    private double ticketPrice;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate releaseDate;
}
