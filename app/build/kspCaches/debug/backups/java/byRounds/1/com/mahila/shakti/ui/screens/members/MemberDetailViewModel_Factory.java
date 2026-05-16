package com.mahila.shakti.ui.screens.members;

import com.mahila.shakti.data.repository.LoanRepository;
import com.mahila.shakti.data.repository.MemberRepository;
import com.mahila.shakti.data.repository.SavingsRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class MemberDetailViewModel_Factory implements Factory<MemberDetailViewModel> {
  private final Provider<MemberRepository> memberRepoProvider;

  private final Provider<SavingsRepository> savingsRepoProvider;

  private final Provider<LoanRepository> loanRepoProvider;

  public MemberDetailViewModel_Factory(Provider<MemberRepository> memberRepoProvider,
      Provider<SavingsRepository> savingsRepoProvider, Provider<LoanRepository> loanRepoProvider) {
    this.memberRepoProvider = memberRepoProvider;
    this.savingsRepoProvider = savingsRepoProvider;
    this.loanRepoProvider = loanRepoProvider;
  }

  @Override
  public MemberDetailViewModel get() {
    return newInstance(memberRepoProvider.get(), savingsRepoProvider.get(), loanRepoProvider.get());
  }

  public static MemberDetailViewModel_Factory create(Provider<MemberRepository> memberRepoProvider,
      Provider<SavingsRepository> savingsRepoProvider, Provider<LoanRepository> loanRepoProvider) {
    return new MemberDetailViewModel_Factory(memberRepoProvider, savingsRepoProvider, loanRepoProvider);
  }

  public static MemberDetailViewModel newInstance(MemberRepository memberRepo,
      SavingsRepository savingsRepo, LoanRepository loanRepo) {
    return new MemberDetailViewModel(memberRepo, savingsRepo, loanRepo);
  }
}
