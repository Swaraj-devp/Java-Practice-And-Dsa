package com.nt.Entity;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AuditLog {

	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id ;
	
	
	private String message;

    private LocalDateTime timestamp;
	
}
