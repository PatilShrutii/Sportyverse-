package com.sportyverse.model;

import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@MappedSuperclass
@Data
@NoArgsConstructor
public class BaseEntity {

	@CreationTimestamp
	protected Timestamp createdAt;
	@UpdateTimestamp
	protected Timestamp updatedAt ;
}
