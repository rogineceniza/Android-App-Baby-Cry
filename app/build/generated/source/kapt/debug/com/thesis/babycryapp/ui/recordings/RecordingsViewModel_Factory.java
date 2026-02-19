package com.thesis.babycryapp.ui.recordings;

import com.thesis.babycryapp.data.repository.RecordingRepository;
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
    "cast"
})
public final class RecordingsViewModel_Factory implements Factory<RecordingsViewModel> {
  private final Provider<RecordingRepository> repositoryProvider;

  public RecordingsViewModel_Factory(Provider<RecordingRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public RecordingsViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static RecordingsViewModel_Factory create(
      Provider<RecordingRepository> repositoryProvider) {
    return new RecordingsViewModel_Factory(repositoryProvider);
  }

  public static RecordingsViewModel newInstance(RecordingRepository repository) {
    return new RecordingsViewModel(repository);
  }
}
