package com.thesis.babycryapp.data.local;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class UploadCountStore_Factory implements Factory<UploadCountStore> {
  private final Provider<Context> contextProvider;

  public UploadCountStore_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public UploadCountStore get() {
    return newInstance(contextProvider.get());
  }

  public static UploadCountStore_Factory create(Provider<Context> contextProvider) {
    return new UploadCountStore_Factory(contextProvider);
  }

  public static UploadCountStore newInstance(Context context) {
    return new UploadCountStore(context);
  }
}
