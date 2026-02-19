package com.thesis.babycryapp.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.thesis.babycryapp.data.repository.RecordingRepository;
import dagger.internal.DaggerGenerated;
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
public final class UploadWorker_Factory {
  private final Provider<RecordingRepository> repositoryProvider;

  public UploadWorker_Factory(Provider<RecordingRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  public UploadWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, repositoryProvider.get());
  }

  public static UploadWorker_Factory create(Provider<RecordingRepository> repositoryProvider) {
    return new UploadWorker_Factory(repositoryProvider);
  }

  public static UploadWorker newInstance(Context context, WorkerParameters params,
      RecordingRepository repository) {
    return new UploadWorker(context, params, repository);
  }
}
