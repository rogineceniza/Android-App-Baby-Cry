package com.thesis.babycryapp.data.repository;

import android.content.Context;
import com.google.gson.Gson;
import com.thesis.babycryapp.data.local.RecordingDao;
import com.thesis.babycryapp.data.remote.GoogleDriveHelper;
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
public final class RecordingRepository_Factory implements Factory<RecordingRepository> {
  private final Provider<Context> contextProvider;

  private final Provider<RecordingDao> recordingDaoProvider;

  private final Provider<GoogleDriveHelper> driveHelperProvider;

  private final Provider<Gson> gsonProvider;

  public RecordingRepository_Factory(Provider<Context> contextProvider,
      Provider<RecordingDao> recordingDaoProvider, Provider<GoogleDriveHelper> driveHelperProvider,
      Provider<Gson> gsonProvider) {
    this.contextProvider = contextProvider;
    this.recordingDaoProvider = recordingDaoProvider;
    this.driveHelperProvider = driveHelperProvider;
    this.gsonProvider = gsonProvider;
  }

  @Override
  public RecordingRepository get() {
    return newInstance(contextProvider.get(), recordingDaoProvider.get(), driveHelperProvider.get(), gsonProvider.get());
  }

  public static RecordingRepository_Factory create(Provider<Context> contextProvider,
      Provider<RecordingDao> recordingDaoProvider, Provider<GoogleDriveHelper> driveHelperProvider,
      Provider<Gson> gsonProvider) {
    return new RecordingRepository_Factory(contextProvider, recordingDaoProvider, driveHelperProvider, gsonProvider);
  }

  public static RecordingRepository newInstance(Context context, RecordingDao recordingDao,
      GoogleDriveHelper driveHelper, Gson gson) {
    return new RecordingRepository(context, recordingDao, driveHelper, gson);
  }
}
