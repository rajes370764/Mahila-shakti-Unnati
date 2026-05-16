package com.mahila.shakti.di;

import com.mahila.shakti.data.local.AppDatabase;
import com.mahila.shakti.data.local.dao.LoanDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class AppModule_ProvideLoanDaoFactory implements Factory<LoanDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideLoanDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public LoanDao get() {
    return provideLoanDao(dbProvider.get());
  }

  public static AppModule_ProvideLoanDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideLoanDaoFactory(dbProvider);
  }

  public static LoanDao provideLoanDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideLoanDao(db));
  }
}
