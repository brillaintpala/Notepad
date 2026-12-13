package com.zui.notes.main.ui;

import android.app.Application;
import android.content.Context;
import com.lenovo.api.stylusdraw.DoodleConfiguration;
import com.lenovo.api.stylusdraw.utils.PenSoundUtils;
import com.lenovo.lsf.lenovoid.LenovoIDApi;
import com.myscript.iink.Engine;
import com.ted.android.core.SmsParserEngine;
import com.zui.notes.common.utils.CommonPrefsUtils;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.ConfigManager;
import com.zui.notes.main.sdk.MyCertificate;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.main.utils.CoroutinesHelper;
import com.zui.notes.sync.account.IAccount;
import com.zui.notes.sync.backup.ICloudService;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ResUtils;
import com.zui.notes.utils.ScreenUtils;
import com.zui.opendeviceidlibrary.OpenDeviceId;
import java.io.File;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes2.dex */
public class MainApplication extends Application {
    private static final String TAG = "NotesApplication";
    public static Engine engine;
    private static MainApplication mInstance;

    @Inject
    public IAccount account;

    @Inject
    public ICloudService cloudService;

    @Inject
    public IDataSync dataSync;

    public static MainApplication getInstance() {
        return mInstance;
    }

    public static Engine getEngine() {
        Engine engine2 = engine;
        if (engine2 != null && engine2.isClosed()) {
            initStylusDrawSdk(getInstance());
        }
        return engine;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        Logger.v("onCreate::");
        mInstance = this;
        ApplicationContext.context = this;
        Logger.v("NotesApplication onCreate::");
        initTedSdk();
        initStylusDrawSdk(this);
        dataMigrate();
        LenovoIDApi.removeLog(true);
        if (ConfigManager.getInstance(this).getInternetAccess()) {
            Logger.i("onCreate: 执行Application");
            this.account.init(this);
            this.dataSync.init();
            this.cloudService.init(getApplicationContext());
        }
        PenSoundUtils.getInstance().initPlayer(this);
        saveOAID();
    }

    private void saveOAID() {
        new OpenDeviceId().init(this, new OpenDeviceId.CallBack<String>() { // from class: com.zui.notes.main.ui.MainApplication.1
            @Override // com.zui.opendeviceidlibrary.OpenDeviceId.CallBack
            public void serviceConnected(String str, OpenDeviceId openDeviceId) {
                CommonPrefsUtils.getInstance(MainApplication.this.getApplicationContext()).setOaid(openDeviceId.getOAID());
                Logger.d("OAID===" + openDeviceId.getOAID());
            }
        });
    }

    private static void initStylusDrawSdk(Context context) {
        engine = Engine.create(MyCertificate.getBytes());
        DoodleConfiguration.initDoodleConfig(engine.getConfiguration(), "zip://" + context.getPackageCodePath() + "!/assets/conf", context.getFilesDir().getPath() + File.separator + "tmp", 0.8f);
        int screenWidth2 = ScreenUtils.getScreenWidth2(context);
        if (screenWidth2 < ScreenUtils.getScreenHeight2(context)) {
            screenWidth2 = ScreenUtils.getScreenHeight(context);
        }
        DoodleConfiguration.setViewMaxWidth(screenWidth2 - ((ResUtils.getDimensionPixelSize(R.dimen.notes_horizontal_margin) + ResUtils.getDimensionPixelSize(R.dimen.notes_horizontal_margin_end)) + (ResUtils.getDimensionPixelSize(R.dimen.dp_2) * 2)));
        Logger.d("DoodleConfiguration.viewMaxWidth:: " + DoodleConfiguration.getViewMaxWidth());
    }

    private void initTedSdk() {
        CoroutinesHelper.INSTANCE.launch(new Runnable() { // from class: com.zui.notes.main.ui.MainApplication$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m250lambda$initTedSdk$0$comzuinotesmainuiMainApplication();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initTedSdk$0$com-zui-notes-main-ui-MainApplication, reason: not valid java name */
    /* synthetic */ void m250lambda$initTedSdk$0$comzuinotesmainuiMainApplication() {
        try {
            SmsParserEngine.getInstance(getApplicationContext()).setCardParsersType(0);
            SmsParserEngine.getInstance(getApplicationContext()).initSync();
            SmsParserEngine.getInstance(getApplicationContext()).setParseTypes(464);
        } catch (Exception e) {
            Logger.e("initTedSdk error :: " + e);
        }
    }

    private void dataMigrate() {
        ConfigManager configManager = ConfigManager.getInstance(this);
        Boolean oldCtaDialogShow = configManager.getOldCtaDialogShow();
        if (oldCtaDialogShow == null || !oldCtaDialogShow.booleanValue()) {
            return;
        }
        Logger.d("dataUpgrade:: old cta data is agree");
        configManager.deleteOldCtaDialogShow();
        configManager.setCtaDialogShow(2);
    }
}
