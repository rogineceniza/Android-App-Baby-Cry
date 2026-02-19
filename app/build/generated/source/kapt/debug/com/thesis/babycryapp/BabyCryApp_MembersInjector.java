package com.thesis.babycryapp;

import androidx.hilt.work.HiltWorkerFactory;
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
public final class BabyCryApp_MembersInjector implements MembersInjector<BabyCryApp> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public BabyCryApp_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<BabyCryApp> create(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new BabyCryApp_MembersInjector(workerFactoryProvider);
  }

  @Override
  public void injectMembers(BabyCryApp instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.thesis.babycryapp.BabyCryApp.workerFactory")
  public static void injectWorkerFactory(BabyCryApp instance, HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
