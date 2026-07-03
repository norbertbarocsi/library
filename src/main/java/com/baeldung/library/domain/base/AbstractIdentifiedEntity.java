package com.baeldung.library.domain.base;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

import org.hibernate.annotations.UuidGenerator;

/**
 * Base {@link MappedSuperclass} for all identifiable JPA entities, providing a {@link UUID} identifier generated using {@link UuidGenerator.Style#AUTO}
 *
 * @author norbert.barocsi
 * @since 0.1.0
 */
@MappedSuperclass
public abstract class AbstractIdentifiedEntity implements IIdentifiedEntity<UUID> {

    /**
     * Unique identifier
     */
    @Id
    @UuidGenerator(style = UuidGenerator.Style.AUTO)
    @Column(name = "X_ID", updatable = false, nullable = false)
    private UUID id;

    @Override
    public UUID getId() {
        return id;
    }

    @Override
    public void setId(UUID id) {
        this.id = id;
    }

}
