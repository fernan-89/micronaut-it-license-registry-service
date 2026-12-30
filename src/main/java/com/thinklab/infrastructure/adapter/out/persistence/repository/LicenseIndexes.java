package com.thinklab.infrastructure.adapter.out.persistence.repository;

import com.mongodb.client.model.IndexModel;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.thinklab.kit.data.DeclaredIndexes;
import jakarta.inject.Singleton;

import java.util.List;

/**
 * The indexes of the collection, which the kit creates at startup (kit ADR-012). The unique one is what refuses a repeated product when two
 * requests arrive together.
 */
@Singleton
public class LicenseIndexes implements DeclaredIndexes {

    @Override
    public String collection() {
        return LicenseMongoRepositoryAdapter.COLLECTION_NAME;
    }

    @Override
    public List<IndexModel> indexes() {
        return List.of(
                new IndexModel(Indexes.ascending("organisationId", "product"), new IndexOptions().name("organisationId_1_product_1").unique(true)));
    }
}
