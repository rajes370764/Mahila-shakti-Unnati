package com.mahila.shakti.data.repository;

import com.mahila.shakti.data.local.dao.SavingsDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class SavingsRepository_Factory implements Factory<SavingsRepository> {
  private final Provider<SavingsDao> daoProvider;

  public SavingsRepository_Factory(Provider<SavingsDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public SavingsRepository get() {
    return newInstance(daoProvider.get());
  }

  public static SavingsRepository_Factory create(Provider<SavingsDao> daoProvider) {
    return new SavingsRepository_Factory(daoProvider);
  }

  public static SavingsRepository newInstance(SavingsDao dao) {
    return new SavingsRepository(dao);
  }
}
