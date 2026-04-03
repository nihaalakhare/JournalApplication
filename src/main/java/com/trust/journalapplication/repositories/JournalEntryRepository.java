package com.trust.journalapplication.repositories;

import com.trust.journalapplication.entities.JournalEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface JournalEntryRepository extends JpaRepository<JournalEntry, String> {

}
