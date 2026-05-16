package com.mahila.shakti.di;

import com.mahila.shakti.data.local.AppDatabase;
import com.mahila.shakti.data.local.dao.MemberDao;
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
public final class AppModule_ProvideMemberDaoFactory implements Factory<MemberDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideMemberDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public MemberDao get() {
    return provideMemberDao(dbProvider.get());
  }

  public static AppModule_ProvideMemberDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideMemberDaoFactory(dbProvider);
  }

  public static MemberDao provideMemberDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideMemberDao(db));
  }
}
