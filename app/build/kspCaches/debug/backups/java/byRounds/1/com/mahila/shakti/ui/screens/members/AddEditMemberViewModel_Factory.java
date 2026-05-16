package com.mahila.shakti.ui.screens.members;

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
public final class AddEditMemberViewModel_Factory implements Factory<AddEditMemberViewModel> {
  private final Provider<MemberRepository> memberRepoProvider;

  public AddEditMemberViewModel_Factory(Provider<MemberRepository> memberRepoProvider) {
    this.memberRepoProvider = memberRepoProvider;
  }

  @Override
  public AddEditMemberViewModel get() {
    return newInstance(memberRepoProvider.get());
  }

  public static AddEditMemberViewModel_Factory create(
      Provider<MemberRepository> memberRepoProvider) {
    return new AddEditMemberViewModel_Factory(memberRepoProvider);
  }

  public static AddEditMemberViewModel newInstance(MemberRepository memberRepo) {
    return new AddEditMemberViewModel(memberRepo);
  }
}
