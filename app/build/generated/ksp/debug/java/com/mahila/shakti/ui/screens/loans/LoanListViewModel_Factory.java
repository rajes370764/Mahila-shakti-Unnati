package com.mahila.shakti.ui.screens.loans;

import com.mahila.shakti.data.repository.LoanRepository;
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
public final class LoanListViewModel_Factory implements Factory<LoanListViewModel> {
  private final Provider<LoanRepository> loanRepoProvider;

  public LoanListViewModel_Factory(Provider<LoanRepository> loanRepoProvider) {
    this.loanRepoProvider = loanRepoProvider;
  }

  @Override
  public LoanListViewModel get() {
    return newInstance(loanRepoProvider.get());
  }

  public static LoanListViewModel_Factory create(Provider<LoanRepository> loanRepoProvider) {
    return new LoanListViewModel_Factory(loanRepoProvider);
  }

  public static LoanListViewModel newInstance(LoanRepository loanRepo) {
    return new LoanListViewModel(loanRepo);
  }
}
