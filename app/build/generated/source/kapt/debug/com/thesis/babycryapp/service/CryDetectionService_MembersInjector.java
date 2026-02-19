package com.thesis.babycryapp.service;

import com.thesis.babycryapp.data.repository.RecordingRepository;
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
public final class CryDetectionService_MembersInjector implements MembersInjector<CryDetectionService> {
  private final Provider<RecordingRepository> repositoryProvider;

  public CryDetectionService_MembersInjector(Provider<RecordingRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  public static MembersInjector<CryDetectionService> create(
      Provider<RecordingRepository> repositoryProvider) {
    return new CryDetectionService_MembersInjector(repositoryProvider);
  }

  @Override
  public void injectMembers(CryDetectionService instance) {
    injectRepository(instance, repositoryProvider.get());
  }

  @InjectedFieldSignature("com.thesis.babycryapp.service.CryDetectionService.repository")
  public static void injectRepository(CryDetectionService instance,
      RecordingRepository repository) {
    instance.repository = repository;
  }
}
