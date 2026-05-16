package com.mahila.shakti.ui.screens.loans;

import com.mahila.shakti.data.repository.LoanRepository;
import com.mahila.shakti.data.repository.MemberRepository;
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
public final class AddLoanViewModel_Factory implements Factory<AddLoanViewModel> {
  private final Provider<MemberRepository> memberRepoProvider;

  private final Provider<LoanRepository> loanRepoProvider;

  public AddLoanViewModel_Factory(Provider<MemberRepository> memberRepoProvider,
      Provider<LoanRepository> loanRepoProvider) {
    this.memberRepoProvider = memberRepoProvider;
    this.loanRepoProvider = loanRepoProvider;
  }

  @Override
  public AddLoanViewModel get() {
    return newInstance(memberRepoProvider.get(), loanRepoProvider.get());
  }

  public static AddLoanViewModel_Factory create(Provider<MemberRepository> memberRepoProvider,
      Provider<LoanRepository> loanRepoProvider) {
    return new AddLoanViewModel_Factory(memberRepoProvider, loanRepoProvider);
  }

  public static AddLoanViewModel newInstance(MemberRepository memberRepo, LoanRepository loanRepo) {
    return new AddLoanViewModel(memberRepo, loanRepo);
  }
}
