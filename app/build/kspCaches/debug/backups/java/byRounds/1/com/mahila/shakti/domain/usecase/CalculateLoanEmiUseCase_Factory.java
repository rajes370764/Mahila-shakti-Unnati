package com.mahila.shakti.domain.usecase;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class CalculateLoanEmiUseCase_Factory implements Factory<CalculateLoanEmiUseCase> {
  @Override
  public CalculateLoanEmiUseCase get() {
    return newInstance();
  }

  public static CalculateLoanEmiUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CalculateLoanEmiUseCase newInstance() {
    return new CalculateLoanEmiUseCase();
  }

  private static final class InstanceHolder {
    private static final CalculateLoanEmiUseCase_Factory INSTANCE = new CalculateLoanEmiUseCase_Factory();
  }
}
