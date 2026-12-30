package com.thinklab.infrastructure.adapter.out.persistence.repository;

import com.mongodb.client.model.IndexModel;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.thinklab.kit.data.DeclaredIndexes;
import io.micronaut.context.annotation.Property;
import jakarta.inject.Singleton;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * The indexes of the collection, which the kit creates at startup (kit ADR-012). The same report sent twice is one report, the newest ones
 * of a license are what the list asks for, and an old one is forgotten after {@code thinklab.license-registry.report-retention-days}.
 */
@Singleton
public class UsageReportIndexes implements DeclaredIndexes {

    private final long retentionDays;

    public UsageReportIndexes(@Property(name = "thinklab.license-registry.report-retention-days", defaultValue = "400") long retentionDays) {
        this.retentionDays = retentionDays;
    }

    @Override
    public String collection() {
        return UsageReportMongoRepositoryAdapter.COLLECTION_NAME;
    }

    @Override
    public List<IndexModel> indexes() {
        return List.of(
                new IndexModel(Indexes.ascending("organisationId", "licenseId", "measuredAt"),
                        new IndexOptions().name("organisationId_1_licenseId_1_measuredAt_1").unique(true)),
                new IndexModel(Indexes.compoundIndex(Indexes.ascending("organisationId", "licenseId"), Indexes.descending("measuredAt")),
                        new IndexOptions().name("organisationId_1_licenseId_1_measuredAt_-1")),
                new IndexModel(Indexes.ascending("measuredAt"), new IndexOptions().name("measuredAt_1").expireAfter(retentionDays, TimeUnit.DAYS)));
    }
}
