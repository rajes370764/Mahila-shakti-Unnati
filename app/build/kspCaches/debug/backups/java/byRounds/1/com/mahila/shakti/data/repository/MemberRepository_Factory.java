package com.mahila.shakti.data.repository;

import com.mahila.shakti.data.local.dao.MemberDao;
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
public final class MemberRepository_Factory implements Factory<MemberRepository> {
  private final Provider<MemberDao> daoProvider;

  public MemberRepository_Factory(Provider<MemberDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public MemberRepository get() {
    return newInstance(daoProvider.get());
  }

  public static MemberRepository_Factory create(Provider<MemberDao> daoProvider) {
    return new MemberRepository_Factory(daoProvider);
  }

  public static MemberRepository newInstance(MemberDao dao) {
    return new MemberRepository(dao);
  }
}
