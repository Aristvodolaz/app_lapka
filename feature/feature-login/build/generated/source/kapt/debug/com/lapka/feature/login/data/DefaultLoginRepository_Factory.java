package com.lapka.feature.login.data;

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
    "cast"
})
public final class DefaultLoginRepository_Factory implements Factory<DefaultLoginRepository> {
  @Override
  public DefaultLoginRepository get() {
    return newInstance();
  }

  public static DefaultLoginRepository_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static DefaultLoginRepository newInstance() {
    return new DefaultLoginRepository();
  }

  private static final class InstanceHolder {
    private static final DefaultLoginRepository_Factory INSTANCE = new DefaultLoginRepository_Factory();
  }
}
