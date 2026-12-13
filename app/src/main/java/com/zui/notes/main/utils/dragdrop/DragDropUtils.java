package com.zui.notes.main.utils.dragdrop;

import android.app.Activity;
import android.content.ClipData;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.core.util.Predicate;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.OnReceiveContentListener;
import androidx.draganddrop.DropHelper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.main.R;
import com.zui.notes.main.home.PreviewFragment;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.utils.Logger;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
public class DragDropUtils {
    static /* synthetic */ boolean lambda$dropConfigureView$0(ClipData.Item item, ClipData.Item item2) {
        return item == item2;
    }

    public static void dropConfigureView(final Activity activity, View view, final IDataSync iDataSync, final DbRepository dbRepository) {
        DropHelper.configureView(activity, view, new String[]{"text/plain", "image/*", "application/x-arc-uri-list"}, new DropHelper.Options.Builder().setHighlightColor(activity.getColor(R.color.colorPrimary)).build(), new OnReceiveContentListener() { // from class: com.zui.notes.main.utils.dragdrop.DragDropUtils$$ExternalSyntheticLambda1
            @Override // androidx.core.view.OnReceiveContentListener
            public final ContentInfoCompat onReceiveContent(View view2, ContentInfoCompat contentInfoCompat) {
                return DragDropUtils.lambda$dropConfigureView$1(activity, iDataSync, dbRepository, view2, contentInfoCompat);
            }
        });
    }

    static /* synthetic */ ContentInfoCompat lambda$dropConfigureView$1(Activity activity, IDataSync iDataSync, DbRepository dbRepository, View view, ContentInfoCompat contentInfoCompat) {
        Logger.d("payload item count: " + contentInfoCompat.getClip().getItemCount());
        Logger.d("payload description: " + contentInfoCompat.getClip().getDescription());
        Logger.d("payload item 0 text: " + ((Object) contentInfoCompat.getClip().getItemAt(0).getText()));
        final ClipData.Item itemAt = contentInfoCompat.getClip().getItemAt(0);
        ContentInfoCompat contentInfoCompat2 = (ContentInfoCompat) contentInfoCompat.partition(new Predicate() { // from class: com.zui.notes.main.utils.dragdrop.DragDropUtils$$ExternalSyntheticLambda0
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return DragDropUtils.lambda$dropConfigureView$0(itemAt, (ClipData.Item) obj);
            }
        }).second;
        if (contentInfoCompat.getClip().getDescription().hasMimeType("text/plain")) {
            handlePlainTextDrop(activity, itemAt, iDataSync, dbRepository);
        } else {
            Logger.d("Not a text drop");
        }
        return contentInfoCompat2;
    }

    public static void handlePlainTextDrop(Activity activity, ClipData.Item item, EditText editText) throws IOException {
        Editable editableText;
        if (editText == null || item == null || (editableText = editText.getEditableText()) == null) {
            return;
        }
        if (item.getText() != null) {
            if (editText.isCursorVisible()) {
                editableText.replace(editText.getSelectionStart(), editText.getSelectionEnd(), item.getText());
                return;
            } else {
                editableText.append(item.getText());
                return;
            }
        }
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = null;
        if (activity != null) {
            try {
                parcelFileDescriptorOpenFileDescriptor = activity.getContentResolver().openFileDescriptor(item.getUri(), "r");
            } catch (FileNotFoundException e) {
                Logger.e("Exception: " + e);
                Logger.e("Could not load file: " + item.getUri().toString());
                return;
            }
        }
        if (parcelFileDescriptorOpenFileDescriptor != null) {
            byte[] bArr = new byte[20000];
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            try {
                try {
                    Logger.d("file descriptor fis read :" + fileInputStream.read(bArr, 0, 20000));
                } catch (Exception e2) {
                    Logger.d("Unable to read file: " + e2.getMessage());
                }
                fileInputStream.close();
                parcelFileDescriptorOpenFileDescriptor.close();
                editableText.append("Dropped text: ").append((CharSequence) new String(bArr, StandardCharsets.UTF_8));
            } catch (Throwable th) {
                fileInputStream.close();
                parcelFileDescriptorOpenFileDescriptor.close();
                throw th;
            }
        }
    }

    public static void handlePlainTextDrop(Activity activity, ClipData.Item item, IDataSync iDataSync, DbRepository dbRepository) {
        Logger.d("drag text to view");
    }

    public static void handleOtherDrop(Activity activity, ClipData.Item item) {
        Uri uri = item.getUri();
        if (uri == null) {
            Logger.e("Invalid drop type");
            return;
        }
        if (activity instanceof FragmentActivity) {
            for (Fragment fragment : ((FragmentActivity) activity).getSupportFragmentManager().getFragments()) {
                if (fragment instanceof PreviewFragment) {
                    ((PreviewFragment) fragment).insertImage(uri);
                    return;
                }
            }
        }
    }
}
