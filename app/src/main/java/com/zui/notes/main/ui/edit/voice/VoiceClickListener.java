package com.zui.notes.main.ui.edit.voice;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.google.android.material.badge.BadgeDrawable;
import com.ted.android.smscard.CardBaseType;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.edit.NoteMode;
import com.zui.notes.main.ui.edit.VoiceEditHelper;
import com.zui.notes.main.ui.edit.spans.TodoSpan;
import com.zui.notes.main.ui.edit.spans.VoiceSpan;
import com.zui.notes.main.ui.viewmodel.VoiceViewModel;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.utils.Logger;
import java.io.File;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceClickListener.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 82\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00018B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u001dH\u0016J\u001c\u0010&\u001a\u00020\u001d2\b\u0010'\u001a\u0004\u0018\u00010\u00112\b\u0010(\u001a\u0004\u0018\u00010\u0013H\u0016J,\u0010)\u001a\u00020\u001d2\b\u0010'\u001a\u0004\u0018\u00010\u00112\b\u0010(\u001a\u0004\u0018\u00010\u00132\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+H\u0016J\b\u0010-\u001a\u00020\u001dH\u0002J\b\u0010.\u001a\u00020\u001dH\u0002J\b\u0010/\u001a\u00020\u001dH\u0016J\b\u00100\u001a\u00020\u001dH\u0002J\b\u00101\u001a\u00020\u001dH\u0016J\u0006\u00102\u001a\u00020\u001dJ4\u00103\u001a\u00020\u001d2\"\u00104\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001905j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019`62\u0006\u00107\u001a\u00020\u0019H\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/zui/notes/main/ui/edit/voice/VoiceClickListener;", "Lcom/zui/notes/main/widget/NotesEditText$NoteEditVoiceListener;", "Landroid/view/View$OnClickListener;", "Landroid/widget/PopupWindow$OnDismissListener;", "Landroid/media/MediaPlayer$OnCompletionListener;", "mContext", "Landroid/content/Context;", "voiceViewModel", "Lcom/zui/notes/main/ui/viewmodel/VoiceViewModel;", "(Landroid/content/Context;Lcom/zui/notes/main/ui/viewmodel/VoiceViewModel;)V", "audioManager", "Landroid/media/AudioManager;", "focusRequest", "Landroid/media/AudioFocusRequest;", "hasAudioFocus", "", "mClickVoiceSpan", "Lcom/zui/notes/main/ui/edit/spans/VoiceSpan;", "mEdit", "Lcom/zui/notes/main/widget/NotesEditText;", "mIsHasResult", "mLongClickVoiceSpan", "mMediaManager", "Lcom/zui/notes/main/ui/edit/voice/MediaManager;", "mOldPath", "", "mWindow", "Landroid/widget/PopupWindow;", "abandonAudioFocus", "", "dismissVoicePop", "onClick", "v", "Landroid/view/View;", "onCompletion", "mp", "Landroid/media/MediaPlayer;", "onDismiss", "onVoiceClicked", "span", "editText", "onVoiceLongClicked", "rawX", "", "rawY", "requestAudioFocus", "showOrHideText", "stopCurrentVoice", "stopLongClick", "stopRecordVoice", "stopVoice", "voiceMenuClick", "voiceTapeMenuClick", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "type", "Companion", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class VoiceClickListener implements NotesEditText.NoteEditVoiceListener, View.OnClickListener, PopupWindow.OnDismissListener, MediaPlayer.OnCompletionListener {
    private static final String TAG = "VoiceClickListener";
    private AudioManager audioManager;
    private AudioFocusRequest focusRequest;
    private boolean hasAudioFocus;
    private VoiceSpan mClickVoiceSpan;
    private final Context mContext;
    private NotesEditText mEdit;
    private boolean mIsHasResult;
    private VoiceSpan mLongClickVoiceSpan;
    private final MediaManager mMediaManager;
    private String mOldPath;
    private PopupWindow mWindow;
    private final VoiceViewModel voiceViewModel;

    public VoiceClickListener(Context mContext, VoiceViewModel voiceViewModel) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(voiceViewModel, "voiceViewModel");
        this.mContext = mContext;
        this.voiceViewModel = voiceViewModel;
        this.mMediaManager = MediaManager.INSTANCE;
        this.mOldPath = "";
    }

    @Override // com.zui.notes.main.widget.NotesEditText.NoteEditVoiceListener
    public void onVoiceClicked(VoiceSpan span, NotesEditText editText) {
        if ((editText != null ? editText.getMode() : null) == NoteMode.SHOW) {
            return;
        }
        String str = DataUtil.INSTANCE.getImageFolderPath(this.mContext, span != null ? span.getFolder() : null) + File.separator + (span != null ? span.getFileName() : null);
        Logger.d("voiceNote- onVoiceClicked: " + str);
        HashMap map = new HashMap();
        VoiceSpan voiceSpan = this.mClickVoiceSpan;
        if (voiceSpan != null && !Intrinsics.areEqual(voiceSpan, span) && !Intrinsics.areEqual(this.mOldPath, str)) {
            stopVoice();
        }
        if (!TextUtils.isEmpty(str)) {
            this.mClickVoiceSpan = span;
            Logger.d("voiceNote-onVoiceClicked isPlaying = " + this.mMediaManager.isPlaying());
            if (!this.mMediaManager.isPlaying()) {
                map.put("type", "1");
                requestAudioFocus();
                this.mMediaManager.playSound(str, this);
                if (span != null) {
                    span.startVoiceAnim(editText);
                }
            } else {
                map.put("type", "2");
                if (span != null) {
                    span.stopVoiceAnim();
                }
                this.mMediaManager.stop();
            }
            this.mOldPath = str;
        }
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO122, map);
        Logger.d("notesBigData zno122 voiceTape: " + map);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:148:0x0223  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ff  */
    @Override // com.zui.notes.main.widget.NotesEditText.NoteEditVoiceListener
    public void onVoiceLongClicked(VoiceSpan span, NotesEditText editText, float rawX, float rawY) {
        TodoSpan[] todoSpanArr;
        boolean z;
        String string;
        boolean z2;
        boolean z3;
        String string2;
        String result;
        String result2;
        Editable text;
        Editable text2;
        PopupWindow popupWindow;
        VoiceSpan voiceSpan = this.mLongClickVoiceSpan;
        if (voiceSpan != null && voiceSpan != span) {
            stopLongClick();
        }
        HashMap map = new HashMap();
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO123, map);
        Logger.d("notesBigData zno123 voiceTapeMenu: " + map);
        if (editText != null) {
            editText.setMode(NoteMode.EDIT);
        }
        if (span != null) {
            span.startLongClick(editText);
        }
        this.mLongClickVoiceSpan = span;
        this.mEdit = editText;
        PopupWindow popupWindow2 = this.mWindow;
        boolean z4 = false;
        if (popupWindow2 != null) {
            if ((popupWindow2 != null && popupWindow2.isShowing()) && (popupWindow = this.mWindow) != null) {
                popupWindow.dismiss();
            }
        }
        this.mWindow = new PopupWindow(this.mContext);
        View viewInflate = View.inflate(this.mContext, R.layout.layout_long_voice, null);
        PopupWindow popupWindow3 = this.mWindow;
        if (popupWindow3 != null) {
            popupWindow3.setContentView(viewInflate);
            popupWindow3.setOutsideTouchable(true);
            popupWindow3.setBackgroundDrawable(new BitmapDrawable());
            popupWindow3.showAtLocation(editText, BadgeDrawable.TOP_START, (int) rawX, (int) rawY);
            popupWindow3.setOnDismissListener(this);
        }
        VoiceClickListener voiceClickListener = this;
        ((TextView) viewInflate.findViewById(R.id.long_voice_tv_delete)).setOnClickListener(voiceClickListener);
        TextView textView = (TextView) viewInflate.findViewById(R.id.long_voice_tv_text);
        if (DeviceUtils.isRegionRow()) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        String result3 = span != null ? span.getResult() : null;
        NotesEditText notesEditText = this.mEdit;
        int spanEnd = (notesEditText == null || (text2 = notesEditText.getText()) == null) ? 0 : text2.getSpanEnd(this.mLongClickVoiceSpan);
        NotesEditText notesEditText2 = this.mEdit;
        if (notesEditText2 == null || (text = notesEditText2.getText()) == null) {
            todoSpanArr = null;
        } else {
            todoSpanArr = (TodoSpan[]) text.getSpans(spanEnd + 1, (result3 != null ? result3.length() : 0) + spanEnd + 1, TodoSpan.class);
        }
        if (todoSpanArr == null) {
            z = true;
        } else {
            if (todoSpanArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
        }
        boolean z5 = !z;
        VoiceSpan voiceSpan2 = this.mLongClickVoiceSpan;
        if (voiceSpan2 == null || (result2 = voiceSpan2.getResult()) == null) {
            string = null;
        } else {
            String str = result2;
            int length = str.length() - 1;
            int i = 0;
            boolean z6 = false;
            while (i <= length) {
                boolean z7 = Intrinsics.compare((int) str.charAt(!z6 ? i : length), 32) <= 0;
                if (z6) {
                    if (!z7) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z7) {
                    i++;
                } else {
                    z6 = true;
                }
            }
            string = str.subSequence(i, length + 1).toString();
        }
        if (TextUtils.isEmpty(string)) {
            textView.setTextColor(Color.rgb(188, CardBaseType.EBusiness.AFTER_SERVICE, 184));
        } else {
            VoiceSpan voiceSpan3 = this.mLongClickVoiceSpan;
            if (voiceSpan3 == null || (result = voiceSpan3.getResult()) == null) {
                string2 = null;
            } else {
                String str2 = result;
                int length2 = str2.length() - 1;
                int i2 = 0;
                boolean z8 = false;
                while (i2 <= length2) {
                    boolean z9 = Intrinsics.compare((int) str2.charAt(!z8 ? i2 : length2), 32) <= 0;
                    if (z8) {
                        if (!z9) {
                            break;
                        } else {
                            length2--;
                        }
                    } else if (z9) {
                        i2++;
                    } else {
                        z8 = true;
                    }
                }
                string2 = str2.subSequence(i2, length2 + 1).toString();
            }
            if (Intrinsics.areEqual(string2, "")) {
                textView.setTextColor(Color.rgb(188, CardBaseType.EBusiness.AFTER_SERVICE, 184));
            } else {
                String str3 = result3;
                if (str3 == null || str3.length() == 0) {
                    textView.setTextColor(Color.rgb(188, CardBaseType.EBusiness.AFTER_SERVICE, 184));
                } else {
                    textView.setOnClickListener(voiceClickListener);
                }
            }
        }
        String str4 = result3;
        if (str4 == null || str4.length() == 0) {
            z2 = false;
        } else {
            int length3 = result3.length() + spanEnd;
            int i3 = length3 + 1;
            NotesEditText notesEditText3 = this.mEdit;
            if (i3 <= String.valueOf(notesEditText3 != null ? notesEditText3.getText() : null).length()) {
                try {
                    NotesEditText notesEditText4 = this.mEdit;
                    String strSubstring = String.valueOf(notesEditText4 != null ? notesEditText4.getText() : null).substring(length3, i3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    z3 = Intrinsics.areEqual(strSubstring, Constants.NLINE_CHAR);
                } catch (Exception unused) {
                }
                NotesEditText notesEditText5 = this.mEdit;
                String strSubstring2 = String.valueOf(notesEditText5 != null ? notesEditText5.getText() : null).substring(spanEnd + 1, i3);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                if (Intrinsics.areEqual(strSubstring2, result3) && z3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
        }
        if (z2 && !z5) {
            z4 = true;
        }
        this.mIsHasResult = z4;
        if (z4) {
            textView.setText(this.mContext.getString(R.string.hide_recognized_text));
        } else {
            textView.setText(this.mContext.getString(R.string.display_recognized_text));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        String string;
        String result;
        String result2;
        Intrinsics.checkNotNullParameter(v, "v");
        stopLongClick();
        PopupWindow popupWindow = this.mWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        int id = v.getId();
        if (id == R.id.long_voice_tv_delete) {
            VoiceEditHelper.INSTANCE.deleteVoiceSpan(this.mLongClickVoiceSpan, this.mEdit, this.mIsHasResult);
            HashMap<String, String> map = new HashMap<>();
            voiceMenuClick(map, "1");
            Logger.d("notesBigData zno124 voiceTapeMenuClick: " + map);
            return;
        }
        if (id == R.id.long_voice_tv_text) {
            VoiceSpan voiceSpan = this.mLongClickVoiceSpan;
            String string2 = null;
            if (voiceSpan == null || (result2 = voiceSpan.getResult()) == null) {
                string = null;
            } else {
                String str = result2;
                int length = str.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = Intrinsics.compare((int) str.charAt(!z ? i : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                string = str.subSequence(i, length + 1).toString();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            VoiceSpan voiceSpan2 = this.mLongClickVoiceSpan;
            if (voiceSpan2 != null && (result = voiceSpan2.getResult()) != null) {
                String str2 = result;
                int length2 = str2.length() - 1;
                int i2 = 0;
                boolean z3 = false;
                while (i2 <= length2) {
                    boolean z4 = Intrinsics.compare((int) str2.charAt(!z3 ? i2 : length2), 32) <= 0;
                    if (z3) {
                        if (!z4) {
                            break;
                        } else {
                            length2--;
                        }
                    } else if (z4) {
                        i2++;
                    } else {
                        z3 = true;
                    }
                }
                string2 = str2.subSequence(i2, length2 + 1).toString();
            }
            if (Intrinsics.areEqual(string2, "")) {
                return;
            }
            showOrHideText();
        }
    }

    private final void stopLongClick() {
        VoiceSpan voiceSpan;
        VoiceSpan voiceSpan2 = this.mLongClickVoiceSpan;
        if (!(voiceSpan2 != null && voiceSpan2.getMLongClickState() == 1) || (voiceSpan = this.mLongClickVoiceSpan) == null) {
            return;
        }
        voiceSpan.stopLongClick(this.mEdit);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ba  */
    private final void showOrHideText() {
        String result;
        String strSubstring;
        boolean z;
        boolean z2;
        Editable editableText;
        Editable editableText2;
        Editable text;
        Editable text2;
        NotesEditText notesEditText = this.mEdit;
        if (notesEditText != null) {
            notesEditText.setDataChanged(true);
        }
        VoiceSpan voiceSpan = this.mLongClickVoiceSpan;
        if (voiceSpan == null || (result = voiceSpan.getResult()) == null) {
            result = "";
        }
        NotesEditText notesEditText2 = this.mEdit;
        int spanEnd = (notesEditText2 == null || (text2 = notesEditText2.getText()) == null) ? 0 : text2.getSpanEnd(this.mLongClickVoiceSpan);
        TodoSpan[] todoSpanArr = null;
        try {
            NotesEditText notesEditText3 = this.mEdit;
            strSubstring = String.valueOf(notesEditText3 != null ? notesEditText3.getText() : null).substring(result.length() + spanEnd, result.length() + spanEnd + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        } catch (Exception unused) {
            strSubstring = null;
        }
        int length = result.length() + spanEnd + 1;
        NotesEditText notesEditText4 = this.mEdit;
        if (length > String.valueOf(notesEditText4 != null ? notesEditText4.getText() : null).length()) {
            z = false;
        } else {
            NotesEditText notesEditText5 = this.mEdit;
            int i = spanEnd + 1;
            String strSubstring2 = String.valueOf(notesEditText5 != null ? notesEditText5.getText() : null).substring(i, result.length() + i);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            if (Intrinsics.areEqual(strSubstring2, result) && (strSubstring == null || Intrinsics.areEqual(strSubstring, Constants.NLINE_CHAR))) {
                z = true;
            } else {
                z = false;
            }
        }
        NotesEditText notesEditText6 = this.mEdit;
        if (notesEditText6 != null && (text = notesEditText6.getText()) != null) {
            todoSpanArr = (TodoSpan[]) text.getSpans(spanEnd + 1, result.length() + spanEnd + 1, TodoSpan.class);
        }
        if (todoSpanArr != null) {
            z2 = todoSpanArr.length == 0;
        }
        boolean z3 = !z2;
        if (z && !z3) {
            NotesEditText notesEditText7 = this.mEdit;
            if (notesEditText7 != null && (editableText2 = notesEditText7.getEditableText()) != null) {
                editableText2.delete(spanEnd, result.length() + spanEnd + 1);
            }
            voiceMenuClick(new HashMap<>(), "2");
            return;
        }
        NotesEditText notesEditText8 = this.mEdit;
        if (notesEditText8 != null) {
            notesEditText8.isShowVoiceText(true);
        }
        NotesEditText notesEditText9 = this.mEdit;
        if (notesEditText9 == null || (editableText = notesEditText9.getEditableText()) == null) {
            return;
        }
        editableText.insert(spanEnd, '\n' + result);
    }

    private final void voiceMenuClick(HashMap<String, String> voiceTapeMenuClick, String type) {
        HashMap<String, String> map = voiceTapeMenuClick;
        map.put("type", type);
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO124, map);
        Logger.d("notesBigData zno124 voiceTapeMenuClick: " + voiceTapeMenuClick);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        stopLongClick();
    }

    @Override // com.zui.notes.main.widget.NotesEditText.NoteEditVoiceListener
    public void dismissVoicePop() {
        PopupWindow popupWindow = this.mWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    @Override // com.zui.notes.main.widget.NotesEditText.NoteEditVoiceListener
    public void stopCurrentVoice() {
        VoiceSpan voiceSpan = this.mClickVoiceSpan;
        if (voiceSpan != null) {
            voiceSpan.stopVoiceAnim();
        }
        MediaManager mediaManager = this.mMediaManager;
        mediaManager.stop();
        mediaManager.release();
    }

    @Override // com.zui.notes.main.widget.NotesEditText.NoteEditVoiceListener
    public void stopRecordVoice() {
        this.voiceViewModel.stopVoice(new Function0<VoiceClickListener>() { // from class: com.zui.notes.main.ui.edit.voice.VoiceClickListener.stopRecordVoice.1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final VoiceClickListener invoke() {
                return VoiceClickListener.this;
            }
        });
    }

    public final void stopVoice() {
        VoiceSpan voiceSpan = this.mClickVoiceSpan;
        if (voiceSpan != null) {
            voiceSpan.stopVoiceAnim();
        }
        MediaManager mediaManager = this.mMediaManager;
        mediaManager.stop();
        mediaManager.release();
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp) {
        Intrinsics.checkNotNullParameter(mp, "mp");
        VoiceSpan voiceSpan = this.mClickVoiceSpan;
        if (voiceSpan != null) {
            voiceSpan.stopVoiceAnim();
        }
    }

    private final void requestAudioFocus() {
        if (this.hasAudioFocus) {
            Logger.i("already audio focus gained.");
            return;
        }
        if (this.audioManager == null) {
            Object systemService = this.mContext.getSystemService("audio");
            Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            this.audioManager = (AudioManager) systemService;
        }
        if (this.focusRequest == null) {
            AudioFocusRequest.Builder builder = new AudioFocusRequest.Builder(1);
            AudioAttributes.Builder builder2 = new AudioAttributes.Builder();
            builder2.setUsage(1);
            builder2.setContentType(2);
            builder.setAudioAttributes(builder2.build());
            builder.setAcceptsDelayedFocusGain(false);
            builder.setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: com.zui.notes.main.ui.edit.voice.VoiceClickListener$$ExternalSyntheticLambda0
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i) {
                    VoiceClickListener.m276requestAudioFocus$lambda9$lambda8(this.f$0, i);
                }
            });
            this.focusRequest = builder.build();
        }
        AudioFocusRequest audioFocusRequest = this.focusRequest;
        if (audioFocusRequest != null) {
            AudioManager audioManager = this.audioManager;
            Integer numValueOf = audioManager != null ? Integer.valueOf(audioManager.requestAudioFocus(audioFocusRequest)) : null;
            if (numValueOf != null && numValueOf.intValue() == 1) {
                Logger.i("audio focus gain success.");
                this.hasAudioFocus = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: requestAudioFocus$lambda-9$lambda-8, reason: not valid java name */
    public static final void m276requestAudioFocus$lambda9$lambda8(VoiceClickListener this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Logger.d("Audio focus change=" + i);
        if (i == -1 || i == 0) {
            this$0.hasAudioFocus = false;
            this$0.stopVoice();
        } else {
            if (i != 1) {
                return;
            }
            this$0.hasAudioFocus = true;
        }
    }

    private final void abandonAudioFocus() {
        AudioFocusRequest audioFocusRequest = this.focusRequest;
        if (audioFocusRequest != null) {
            AudioManager audioManager = this.audioManager;
            if (audioManager != null) {
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
            }
            this.hasAudioFocus = false;
        }
    }
}
