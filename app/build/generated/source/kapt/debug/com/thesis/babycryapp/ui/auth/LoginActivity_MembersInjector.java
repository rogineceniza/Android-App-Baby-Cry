package com.thesis.babycryapp.ui.auth;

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
public final class LoginActivity_MembersInjector implements MembersInjector<LoginActivity> {
  private final Provider<GoogleDriveHelper> driveHelperProvider;

  public LoginActivity_MembersInjector(Provider<GoogleDriveHelper> driveHelperProvider) {
    this.driveHelperProvider = driveHelperProvider;
  }

  public static MembersInjector<LoginActivity> create(
      Provider<GoogleDriveHelper> driveHelperProvider) {
    return new LoginActivity_MembersInjector(driveHelperProvider);
  }

  @Override
  public void injectMembers(LoginActivity instance) {
    injectDriveHelper(instance, driveHelperProvider.get());
  }

  @InjectedFieldSignature("com.thesis.babycryapp.ui.auth.LoginActivity.driveHelper")
  public static void injectDriveHelper(LoginActivity instance, GoogleDriveHelper driveHelper) {
    instance.driveHelper = driveHelper;
  }
}
