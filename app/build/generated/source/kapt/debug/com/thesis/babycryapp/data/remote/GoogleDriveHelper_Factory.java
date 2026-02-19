package com.thesis.babycryapp.data.remote;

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
public final class GoogleDriveHelper_Factory implements Factory<GoogleDriveHelper> {
  private final Provider<Context> contextProvider;

  public GoogleDriveHelper_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public GoogleDriveHelper get() {
    return newInstance(contextProvider.get());
  }

  public static GoogleDriveHelper_Factory create(Provider<Context> contextProvider) {
    return new GoogleDriveHelper_Factory(contextProvider);
  }

  public static GoogleDriveHelper newInstance(Context context) {
    return new GoogleDriveHelper(context);
  }
}
