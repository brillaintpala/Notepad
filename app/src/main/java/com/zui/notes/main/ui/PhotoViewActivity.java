package com.zui.notes.main.ui;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCallback;
import com.zui.notes.common.base.BaseJavaActivity;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.databinding.ActivityPhotoViewBinding;
import com.zui.notes.main.ui.edit.ImageEditHelper;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.main.utils.FloatingViewUtils;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.utils.FileHelper;
import com.zui.notes.utils.IOUtils;
import com.zui.notes.utils.ImageResizer;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ModeNightUtils;
import com.zui.notes.utils.PermissionLauncher;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Objects;
import uk.co.senab.photoview.PhotoViewAttacher;
import zui.app.ActionDialog;

/* JADX INFO: loaded from: classes2.dex */
public class PhotoViewActivity extends BaseJavaActivity<ActivityPhotoViewBinding> {
    private boolean isDarkMode;
    private ImageView mImageView;
    private String mPath;
    private PhotoViewAttacher mPhotoViewAttacher;
    private PermissionLauncher permissionLauncher = new PermissionLauncher(this);

    @Override // com.zui.notes.common.base.BaseJavaActivity
    public void initData() {
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    public void initViews() {
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity, zui.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        this.isDarkMode = ModeNightUtils.isModeNight();
        if (FloatingViewUtils.isEditActivity) {
            getWindow().addFlags(2621440);
            if (DeviceUtils.isNightMode()) {
                getDelegate().setLocalNightMode(2);
            }
        }
        super.onCreate(bundle);
        hideStatusBar();
        setNavigationBar(R.color.photo_view_activity_main_color);
        setDarkNavigationIcon(false);
        setDarkStatusIcon(true);
        ImageView imageView = ((ActivityPhotoViewBinding) this.binding).ivImage;
        this.mImageView = imageView;
        imageView.setClickable(true);
        String stringExtra = getIntent().getStringExtra(Constants.CLICK_PHOTO_PATH);
        this.mPath = stringExtra;
        setPreviewImage(stringExtra);
        setupPhotoAttacher();
    }

    @Override // zui.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    private void setupPhotoAttacher() {
        PhotoViewAttacher photoViewAttacher = new PhotoViewAttacher(this.mImageView);
        this.mPhotoViewAttacher = photoViewAttacher;
        photoViewAttacher.setOnViewTapListener(new PhotoViewAttacher.OnViewTapListener() { // from class: com.zui.notes.main.ui.PhotoViewActivity$$ExternalSyntheticLambda3
            @Override // uk.co.senab.photoview.PhotoViewAttacher.OnViewTapListener
            public final void onViewTap(View view, float f, float f2) {
                this.f$0.m251lambda$setupPhotoAttacher$0$comzuinotesmainuiPhotoViewActivity(view, f, f2);
            }
        });
        this.mPhotoViewAttacher.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.zui.notes.main.ui.PhotoViewActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f$0.m252lambda$setupPhotoAttacher$1$comzuinotesmainuiPhotoViewActivity(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupPhotoAttacher$0$com-zui-notes-main-ui-PhotoViewActivity, reason: not valid java name */
    /* synthetic */ void m251lambda$setupPhotoAttacher$0$comzuinotesmainuiPhotoViewActivity(View view, float f, float f2) {
        finish();
        overridePendingTransition(0, R.anim.center_zoom_out);
    }

    /* JADX INFO: renamed from: lambda$setupPhotoAttacher$1$com-zui-notes-main-ui-PhotoViewActivity, reason: not valid java name */
    /* synthetic */ boolean m252lambda$setupPhotoAttacher$1$comzuinotesmainuiPhotoViewActivity(View view) {
        showSaveDialog();
        return true;
    }

    private void showSaveDialog() {
        if (isFinishing()) {
            return;
        }
        ActionDialog.Builder builder = new ActionDialog.Builder(this);
        builder.setOptionItems(new String[]{getString(R.string.save_share_photo)}, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.ui.PhotoViewActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m254lambda$showSaveDialog$3$comzuinotesmainuiPhotoViewActivity(dialogInterface, i);
            }
        }).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null);
        ActionDialog actionDialogCreate = builder.create();
        if (isPhone()) {
            ((Window) Objects.requireNonNull(actionDialogCreate.getWindow())).setGravity(80);
        } else {
            ((Window) Objects.requireNonNull(actionDialogCreate.getWindow())).setGravity(17);
        }
        actionDialogCreate.show();
    }

    /* JADX INFO: renamed from: lambda$showSaveDialog$3$com-zui-notes-main-ui-PhotoViewActivity, reason: not valid java name */
    /* synthetic */ void m254lambda$showSaveDialog$3$comzuinotesmainuiPhotoViewActivity(DialogInterface dialogInterface, int i) {
        if (i == 0) {
            if (PermissionLauncher.INSTANCE.isPermissionsGranted(this, PermissionLauncher.INSTANCE.getPermissionsImage())) {
                if (DeviceUtils.isExternalStorageDirectoryOutSd(this)) {
                    Toast.makeText(this, R.string.save_outsd_failed, 0).show();
                    return;
                } else {
                    ImageEditHelper.saveImage(this, this.mPath, this.mImageView);
                    return;
                }
            }
            this.permissionLauncher.launch(PermissionLauncher.INSTANCE.getPermissionsImage(), new ActivityResultCallback() { // from class: com.zui.notes.main.ui.PhotoViewActivity$$ExternalSyntheticLambda2
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    this.f$0.m253lambda$showSaveDialog$2$comzuinotesmainuiPhotoViewActivity((PermissionLauncher.Result) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$showSaveDialog$2$com-zui-notes-main-ui-PhotoViewActivity, reason: not valid java name */
    /* synthetic */ void m253lambda$showSaveDialog$2$comzuinotesmainuiPhotoViewActivity(PermissionLauncher.Result result) {
        if (result.isGrantedAll()) {
            ImageEditHelper.saveImage(this, this.mPath, this.mImageView);
        }
    }

    private static boolean isPhone() {
        return DeviceUtils.isPhone();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
        overridePendingTransition(0, R.anim.center_zoom_out);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            overridePendingTransition(0, R.anim.center_zoom_out);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mPhotoViewAttacher.cleanup();
        getDelegate().setLocalNightMode(this.isDarkMode ? 2 : 1);
    }

    private void setPreviewImage(String str) throws Throwable {
        WindowManager windowManager = getWindowManager();
        if (windowManager == null) {
            Logger.e("windowManager is null");
            return;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (defaultDisplay == null) {
            Logger.e("defaultDisplay is null");
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        FileInputStream fileInputStream = null;
        try {
            try {
                Bitmap bitmapDecodeSampledBitmapFromUri = ImageUtils.decodeSampledBitmapFromUri(this, Uri.fromFile(FileHelper.getFileByPath(str)), displayMetrics.widthPixels, false);
                if (bitmapDecodeSampledBitmapFromUri != null) {
                    Logger.d("getPreview :: image size = " + (bitmapDecodeSampledBitmapFromUri.getByteCount() / 1048576) + "MB");
                    Logger.d("getPreview :: image Allocation size = " + (bitmapDecodeSampledBitmapFromUri.getAllocationByteCount() / 1048576) + "MB");
                } else {
                    Logger.i("getPreview :: image bmp is null");
                    FileInputStream fileInputStream2 = new FileInputStream(str);
                    try {
                        bitmapDecodeSampledBitmapFromUri = ImageResizer.decodeBitmapFromFileDescriptorForWidth(str, fileInputStream2.getFD(), displayMetrics.widthPixels, displayMetrics.heightPixels, false);
                        fileInputStream2.close();
                        fileInputStream = fileInputStream2;
                    } catch (FileNotFoundException e) {
                        e = e;
                        fileInputStream = fileInputStream2;
                        onBackPressed();
                        e.printStackTrace();
                        IOUtils.closeQuietly(fileInputStream);
                        return;
                    } catch (IOException e2) {
                        e = e2;
                        fileInputStream = fileInputStream2;
                        e.printStackTrace();
                        IOUtils.closeQuietly(fileInputStream);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        IOUtils.closeQuietly(fileInputStream);
                        throw th;
                    }
                }
                this.mImageView.setImageBitmap(bitmapDecodeSampledBitmapFromUri);
                IOUtils.closeQuietly(fileInputStream);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e3) {
            e = e3;
        } catch (IOException e4) {
            e = e4;
        }
    }

    public void hideStatusBar() {
        Window window = getWindow();
        window.setFlags(1024, 1024);
        View decorView = window.getDecorView();
        if (decorView != null) {
            decorView.setSystemUiVisibility(1284);
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
            attributes.systemUiVisibility = 2050;
        }
        window.setAttributes(attributes);
    }
}
