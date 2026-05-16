package com.mahila.shakti.ui.screens.savings;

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
public final class SavingsViewModel_Factory implements Factory<SavingsViewModel> {
  private final Provider<MemberRepository> memberRepoProvider;

  private final Provider<SavingsRepository> savingsRepoProvider;

  public SavingsViewModel_Factory(Provider<MemberRepository> memberRepoProvider,
      Provider<SavingsRepository> savingsRepoProvider) {
    this.memberRepoProvider = memberRepoProvider;
    this.savingsRepoProvider = savingsRepoProvider;
  }

  @Override
  public SavingsViewModel get() {
    return newInstance(memberRepoProvider.get(), savingsRepoProvider.get());
  }

  public static SavingsViewModel_Factory create(Provider<MemberRepository> memberRepoProvider,
      Provider<SavingsRepository> savingsRepoProvider) {
    return new SavingsViewModel_Factory(memberRepoProvider, savingsRepoProvider);
  }

  public static SavingsViewModel newInstance(MemberRepository memberRepo,
      SavingsRepository savingsRepo) {
    return new SavingsViewModel(memberRepo, savingsRepo);
  }
}
