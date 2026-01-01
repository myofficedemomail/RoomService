package com.proj.roomservice.util;

import java.time.Year;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.proj.roomservice.entity.DBSequence;
import com.proj.roomservice.repository.DBSequenceRepository;

@Component
public class SequenceUtil {

	private static final Logger log = LoggerFactory.getLogger(SequenceUtil.class);

	private static final String PREFIX = "ISSUE/";

	private final DBSequenceRepository repository;

	public SequenceUtil(DBSequenceRepository repository) {
		this.repository = repository;
	}

	@Transactional
	public String generateIssueId() {

		int year = Year.now().getValue();
		String sequenceKey = "ISSUE_" + year;

		DBSequence seq = repository.findById(sequenceKey).orElseGet(() -> {
			return new DBSequence(sequenceKey, 0L);
		});

		long next = seq.getValue() + 1;
		seq.setValue(next);
		repository.save(seq);

		String issueId = PREFIX + year + "-" + String.format("%05d", next);

		return issueId;
	}
}
