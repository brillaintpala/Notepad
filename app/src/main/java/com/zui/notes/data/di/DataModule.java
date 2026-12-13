package com.zui.notes.data.di;

import android.content.Context;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.repository.DbRepositoryImpl;
import com.zui.notes.data.repository.OldDbRepository;
import com.zui.notes.data.repository.OldDbRepositoryImpl;
import com.zui.notes.data.repository.RemoteRepository;
import com.zui.notes.data.repository.RemoteRepositoryImpl;
import com.zui.notes.data.source.db.NoteDatabase;
import com.zui.notes.data.source.db.dao.NoteDao;
import com.zui.notes.data.source.db.dao.OldNoteDao;
import com.zui.notes.data.source.remote.RemoteService;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.time.Duration;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: DataModule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0004H\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u0004H\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0010H\u0007¨\u0006\u001f"}, d2 = {"Lcom/zui/notes/data/di/DataModule;", "", "()V", "provideAppDatabase", "Lcom/zui/notes/data/source/db/NoteDatabase;", "context", "Landroid/content/Context;", "provideDbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "dao", "Lcom/zui/notes/data/source/db/dao/NoteDao;", "provideHttpLoggingInterceptor", "Lokhttp3/logging/HttpLoggingInterceptor;", "provideNoteDao", "appDatabase", "provideOkHttpClient", "Lokhttp3/OkHttpClient;", "logger", "provideOldDbRepository", "Lcom/zui/notes/data/repository/OldDbRepository;", "Lcom/zui/notes/data/source/db/dao/OldNoteDao;", "provideOldNoteDao", "provideRemoteRepository", "Lcom/zui/notes/data/repository/RemoteRepository;", "service", "Lcom/zui/notes/data/source/remote/RemoteService;", "provideRemoteService", "retrofit", "Lretrofit2/Retrofit;", "provideRetrofit", "client", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Module
public final class DataModule {
    public static final DataModule INSTANCE = new DataModule();

    private DataModule() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Provides
    @Singleton
    public final HttpLoggingInterceptor provideHttpLoggingInterceptor() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(null, 1, 0 == true ? 1 : 0);
        httpLoggingInterceptor.level(HttpLoggingInterceptor.Level.BODY);
        return httpLoggingInterceptor;
    }

    @Provides
    @Singleton
    public final OkHttpClient provideOkHttpClient(HttpLoggingInterceptor logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().addInterceptor(logger);
        Duration durationOfSeconds = Duration.ofSeconds(5L);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds, "ofSeconds(5)");
        OkHttpClient.Builder timeout = builderAddInterceptor.readTimeout(durationOfSeconds);
        Duration durationOfSeconds2 = Duration.ofSeconds(5L);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds2, "ofSeconds(5)");
        return timeout.connectTimeout(durationOfSeconds2).build();
    }

    @Provides
    @Singleton
    public final Retrofit provideRetrofit(OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl("https://ota.lenovo.com/").client(client).addConverterFactory(GsonConverterFactory.create()).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "Builder()\n            .b…e())\n            .build()");
        return retrofitBuild;
    }

    @Provides
    @Singleton
    public final RemoteService provideRemoteService(Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(RemoteService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "retrofit.create(RemoteService::class.java)");
        return (RemoteService) objCreate;
    }

    @Provides
    @Singleton
    public final RemoteRepository provideRemoteRepository(RemoteService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        return new RemoteRepositoryImpl(service);
    }

    @Provides
    @Singleton
    public final NoteDatabase provideAppDatabase(@ApplicationContext Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return NoteDatabase.INSTANCE.getInstance(context);
    }

    @Provides
    public final NoteDao provideNoteDao(NoteDatabase appDatabase) {
        Intrinsics.checkNotNullParameter(appDatabase, "appDatabase");
        return appDatabase.noteDao();
    }

    @Provides
    public final OldNoteDao provideOldNoteDao(NoteDatabase appDatabase) {
        Intrinsics.checkNotNullParameter(appDatabase, "appDatabase");
        return appDatabase.oldNoteDao();
    }

    @Provides
    @Singleton
    public final DbRepository provideDbRepository(NoteDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        return new DbRepositoryImpl(dao);
    }

    @Provides
    @Singleton
    public final OldDbRepository provideOldDbRepository(OldNoteDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        return new OldDbRepositoryImpl(dao);
    }
}
