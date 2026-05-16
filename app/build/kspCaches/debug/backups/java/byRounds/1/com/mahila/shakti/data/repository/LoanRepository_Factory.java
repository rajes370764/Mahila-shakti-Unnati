package com.mahila.shakti.data.repository;

import com.mahila.shakti.data.local.dao.LoanDao;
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
public final class LoanRepository_Factory implements Factory<LoanRepository> {
  private final Provider<LoanDao> daoProvider;

  private final Provider<MemberDao> memberDaoProvider;

  public LoanRepository_Factory(Provider<LoanDao> daoProvider,
      Provider<MemberDao> memberDaoProvider) {
    this.daoProvider = daoProvider;
    this.memberDaoProvider = memberDaoProvider;
  }

  @Override
  public LoanRepository get() {
    return newInstance(daoProvider.get(), memberDaoProvider.get());
  }

  public static LoanRepository_Factory create(Provider<LoanDao> daoProvider,
      Provider<MemberDao> memberDaoProvider) {
    return new LoanRepository_Factory(daoProvider, memberDaoProvider);
  }

  public static LoanRepository newInstance(LoanDao dao, MemberDao memberDao) {
    return new LoanRepository(dao, memberDao);
  }
}
