package com.thesis.babycryapp.di;

import com.thesis.babycryapp.data.local.AppDatabase;
import com.thesis.babycryapp.data.local.RecordingDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class AppModule_ProvideRecordingDaoFactory implements Factory<RecordingDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideRecordingDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public RecordingDao get() {
    return provideRecordingDao(dbProvider.get());
  }

  public static AppModule_ProvideRecordingDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideRecordingDaoFactory(dbProvider);
  }

  public static RecordingDao provideRecordingDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideRecordingDao(db));
  }
}
