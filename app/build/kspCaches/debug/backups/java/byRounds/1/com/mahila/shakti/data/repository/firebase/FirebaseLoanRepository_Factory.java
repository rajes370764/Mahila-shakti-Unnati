package com.mahila.shakti.data.repository.firebase;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class FirebaseLoanRepository_Factory implements Factory<FirebaseLoanRepository> {
  @Override
  public FirebaseLoanRepository get() {
    return newInstance();
  }

  public static FirebaseLoanRepository_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static FirebaseLoanRepository newInstance() {
    return new FirebaseLoanRepository();
  }

  private static final class InstanceHolder {
    private static final FirebaseLoanRepository_Factory INSTANCE = new FirebaseLoanRepository_Factory();
  }
}
