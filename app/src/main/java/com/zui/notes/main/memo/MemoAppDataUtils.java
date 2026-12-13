package com.zui.notes.main.memo;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import com.alibaba.android.arouter.launcher.ARouter;
import com.zui.notes.common.ARouterPath;
import com.zui.notes.data.entity.MemoNote;
import com.zui.notes.main.R;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.FileHelper;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ScreenUtils;
import com.zui.notes.utils.ToastUtils;
import com.zui.notes.utils.UriUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MemoAppDataUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u00020\u0006J\u0006\u00104\u001a\u000200J\b\u00105\u001a\u0004\u0018\u00010*J\u000e\u00106\u001a\u0002002\u0006\u00101\u001a\u000202J\u000e\u00107\u001a\u00020\u00172\u0006\u00101\u001a\u000202J\u000e\u00108\u001a\u00020\u00172\u0006\u00101\u001a\u000202J\u000e\u00109\u001a\u0002002\u0006\u00101\u001a\u000202R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006:"}, d2 = {"Lcom/zui/notes/main/memo/MemoAppDataUtils;", "", "()V", "CHECKUSERID", "", "IMAGEPATH", "", "MEMO_DATA_IMPORT_FAIL", "MEMO_DATA_IMPORT_FIRST", "MEMO_DATA_IMPORT_SUCCESS", "MEMO_DATA_IMPORT_TIPS_DIALOG_FLAG", "MEMO_NOTE_IMPORT_FIRST", "MEMO_NOTE_IMPORT_INDEX", "MEMO_NOTE_LIST", "MEMO_NOTIFICATION_CHANNEL_ID", "MEMO_NOTIFICATION_CHANNEL_NAME", "MEMO_NOTIFICATION_ID", "OLDDIRPATH", "OLDFOLDER", "OLD_NOTE_NAME", "SMALL_WIDTH", "TEXTMAX", "isNeedDataImport", "", "()Z", "setNeedDataImport", "(Z)V", "isNeedQueryData", "setNeedQueryData", "memoNoteArrayList", "", "Lcom/zui/notes/data/entity/MemoNote;", "getMemoNoteArrayList", "()Ljava/util/List;", "setMemoNoteArrayList", "(Ljava/util/List;)V", "memoNoteIndex", "getMemoNoteIndex", "()I", "setMemoNoteIndex", "(I)V", "notesDataImportDialog", "Landroid/app/AlertDialog;", "getNotesDataImportDialog", "()Landroid/app/AlertDialog;", "setNotesDataImportDialog", "(Landroid/app/AlertDialog;)V", "compressImage", "", "context", "Landroid/content/Context;", "path", "dismissTipsDialog", "getImportDialog", "initDataImportTipsDialog", "isPrimaryUser", "isStyluspenExists", "showDataImportTipsDialog", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MemoAppDataUtils {
    private static final int CHECKUSERID = 100000;
    public static final String IMAGEPATH = "images";
    public static final int MEMO_DATA_IMPORT_FAIL = 2;
    public static final int MEMO_DATA_IMPORT_FIRST = 0;
    public static final int MEMO_DATA_IMPORT_SUCCESS = 1;
    public static final String MEMO_DATA_IMPORT_TIPS_DIALOG_FLAG = "data_import_flag";
    public static final int MEMO_NOTE_IMPORT_FIRST = 0;
    public static final String MEMO_NOTE_IMPORT_INDEX = "memo_note_import_index";
    public static final String MEMO_NOTE_LIST = "memoNote_List";
    public static final String MEMO_NOTIFICATION_CHANNEL_ID = "1";
    public static final String MEMO_NOTIFICATION_CHANNEL_NAME = "memoDataChannel";
    public static final int MEMO_NOTIFICATION_ID = 1;
    public static final String OLDDIRPATH = "/styluspen/files/K-LePenCanvas2Ent/";
    public static final String OLDFOLDER = "K-LePenCanvas2Ent";
    private static final String OLD_NOTE_NAME = "styluspen";
    public static final int SMALL_WIDTH = 400;
    public static final int TEXTMAX = 20000;
    private static boolean isNeedQueryData;
    private static int memoNoteIndex;
    private static AlertDialog notesDataImportDialog;
    public static final MemoAppDataUtils INSTANCE = new MemoAppDataUtils();
    private static boolean isNeedDataImport = true;
    private static List<? extends MemoNote> memoNoteArrayList = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initDataImportTipsDialog$lambda-0, reason: not valid java name */
    public static final boolean m231initDataImportTipsDialog$lambda0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return i == 4;
    }

    private MemoAppDataUtils() {
    }

    public final boolean isNeedQueryData() {
        return isNeedQueryData;
    }

    public final void setNeedQueryData(boolean z) {
        isNeedQueryData = z;
    }

    public final boolean isNeedDataImport() {
        return isNeedDataImport;
    }

    public final void setNeedDataImport(boolean z) {
        isNeedDataImport = z;
    }

    public final AlertDialog getNotesDataImportDialog() {
        return notesDataImportDialog;
    }

    public final void setNotesDataImportDialog(AlertDialog alertDialog) {
        notesDataImportDialog = alertDialog;
    }

    public final List<MemoNote> getMemoNoteArrayList() {
        return memoNoteArrayList;
    }

    public final void setMemoNoteArrayList(List<? extends MemoNote> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        memoNoteArrayList = list;
    }

    public final int getMemoNoteIndex() {
        return memoNoteIndex;
    }

    public final void setMemoNoteIndex(int i) {
        memoNoteIndex = i;
    }

    public final void showDataImportTipsDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int intFromSharedPreferences = Utils.getIntFromSharedPreferences(MEMO_DATA_IMPORT_TIPS_DIALOG_FLAG, 0);
        Logger.i("dataImportFlag " + intFromSharedPreferences);
        if (!isStyluspenExists(context) || intFromSharedPreferences == 1 || !isNeedDataImport || !isPrimaryUser(context) || !ScreenUtils.isPad(context)) {
            dismissTipsDialog();
        } else if (intFromSharedPreferences == 0) {
            initDataImportTipsDialog(context);
        } else {
            ARouter.getInstance().build(ARouterPath.MAIN_MEMO).navigation();
        }
    }

    public final boolean isPrimaryUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).uid / CHECKUSERID == 0;
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public final boolean isStyluspenExists(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(new StringBuilder().append(context.getDataDir().toString()).append(File.separator).append(OLD_NOTE_NAME).toString()).exists();
    }

    public final void dismissTipsDialog() {
        AlertDialog alertDialog = notesDataImportDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            AlertDialog alertDialog2 = notesDataImportDialog;
            if (alertDialog2 != null) {
                alertDialog2.dismiss();
            }
            notesDataImportDialog = null;
        }
    }

    public final void initDataImportTipsDialog(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AlertDialog alertDialog = notesDataImportDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dialog_notes_data_import_tips, (ViewGroup) null);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setView(viewInflate).setCancelable(false).setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.zui.notes.main.memo.MemoAppDataUtils$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return MemoAppDataUtils.m231initDataImportTipsDialog$lambda0(dialogInterface, i, keyEvent);
            }
        }).create();
        notesDataImportDialog = alertDialogCreate;
        if (alertDialogCreate != null) {
            alertDialogCreate.show();
        }
        AlertDialog alertDialog2 = notesDataImportDialog;
        Window window = alertDialog2 != null ? alertDialog2.getWindow() : null;
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        ((Button) viewInflate.findViewById(R.id.dialog_data_import_button)).setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.memo.MemoAppDataUtils$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MemoAppDataUtils.m232initDataImportTipsDialog$lambda1(context, view);
            }
        });
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (attributes != null) {
            attributes.width = 996;
        }
        if (attributes != null) {
            attributes.height = -2;
        }
        if (window == null) {
            return;
        }
        window.setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initDataImportTipsDialog$lambda-1, reason: not valid java name */
    public static final void m232initDataImportTipsDialog$lambda1(Context context, View view) {
        Intrinsics.checkNotNullParameter(context, "$context");
        ToastUtils.showToast(context, R.string.memo_data_importing);
        INSTANCE.dismissTipsDialog();
        ARouter.getInstance().build(ARouterPath.MAIN_MEMO).navigation();
    }

    public final void compressImage(Context context, String path) {
        Bitmap bitmapDecodeSampledBitmapFromUri;
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(StringsKt.trim((CharSequence) path).toString());
        Uri uriFromPath = UriUtils.getUriFromPath(context, path);
        Logger.i("compressImage uri: " + uriFromPath + "  path: " + path + "  imageFile: " + file);
        try {
            bitmapDecodeSampledBitmapFromUri = ImageUtils.decodeSampledBitmapFromUri(context, uriFromPath, ImageUtils.getImageSpanMaxWidth(context, uriFromPath), true);
        } catch (FileNotFoundException e) {
            Logger.e("compressImage FileNotFoundException e = " + e.getMessage());
            bitmapDecodeSampledBitmapFromUri = null;
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getPath());
        Logger.i("compressImage newBitmap.bytecount = " + (bitmapDecodeSampledBitmapFromUri != null ? Integer.valueOf(bitmapDecodeSampledBitmapFromUri.getByteCount()) : null) + "  originBitmap.bytecount = " + (bitmapDecodeFile != null ? Integer.valueOf(bitmapDecodeFile.getByteCount()) : null) + ' ');
        if (bitmapDecodeFile != null && bitmapDecodeSampledBitmapFromUri != null && bitmapDecodeSampledBitmapFromUri.getWidth() < bitmapDecodeFile.getWidth()) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapDecodeSampledBitmapFromUri.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                Logger.i("compressImage SaveBigPicturePath success = " + FileHelper.writeFileFromIS(file, new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), false) + " imageFile : " + file);
            } catch (Exception e2) {
                Logger.e("compressImage SaveBigPicturePath e = " + e2.getMessage());
            }
        }
        if (bitmapDecodeSampledBitmapFromUri != null) {
            bitmapDecodeSampledBitmapFromUri.recycle();
        }
        if (bitmapDecodeFile != null) {
            bitmapDecodeFile.recycle();
        }
    }

    public final AlertDialog getImportDialog() {
        return notesDataImportDialog;
    }
}
