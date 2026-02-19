package com.thesis.babycryapp.ui.main;

import com.thesis.babycryapp.data.remote.GoogleDriveHelper;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<GoogleDriveHelper> driveHelperProvider;

  public MainActivity_MembersInjector(Provider<GoogleDriveHelper> driveHelperProvider) {
    this.driveHelperProvider = driveHelperProvider;
  }

  public static MembersInjector<MainActivity> create(
      Provider<GoogleDriveHelper> driveHelperProvider) {
    return new MainActivity_MembersInjector(driveHelperProvider);
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectDriveHelper(instance, driveHelperProvider.get());
  }

  @InjectedFieldSignature("com.thesis.babycryapp.ui.main.MainActivity.driveHelper")
  public static void injectDriveHelper(MainActivity instance, GoogleDriveHelper driveHelper) {
    instance.driveHelper = driveHelper;
  }
}
