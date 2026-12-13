package com.zui.notes.main.ui.viewmodel;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.EditText;
import androidx.lifecycle.ViewModel;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.main.R;
import com.zui.notes.main.databinding.FragmentPreviewBinding;
import com.zui.notes.main.edit.NoteMode;
import com.zui.notes.main.home.PreviewFragment;
import com.zui.notes.main.ui.edit.paragraph.Paragraph;
import com.zui.notes.main.ui.edit.paragraph.Selection;
import com.zui.notes.main.ui.edit.spans.VoiceSpan;
import com.zui.notes.main.ui.edit.voice.RecordVoiceButton;
import com.zui.notes.main.ui.edit.voice.VoiceClickListener;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.main.utils.ContextHelperKt;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.utils.DeviceUtils;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.NetworkUtils;
import com.zui.notes.utils.ScreenUtils;
import java.lang.ref.SoftReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00017B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002JW\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u001e2\u0006\u0010%\u001a\u00020&2!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u001a0(J\u0018\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.2\u0006\u0010%\u001a\u00020&H\u0002J\u0016\u0010/\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u0003\u001a\u00020\u0005JY\u00100\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u001e2\u0006\u0010%\u001a\u00020&2!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u001a0(H\u0002J\u0018\u00101\u001a\u00020\u001a2\u0006\u00102\u001a\u0002032\u0006\u0010%\u001a\u000204H\u0002J\u0010\u00105\u001a\u00020\u001a2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0016\u00106\u001a\u00020\u001a2\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u001eR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u00068"}, d2 = {"Lcom/zui/notes/main/ui/viewmodel/VoiceViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "binding", "Ljava/lang/ref/SoftReference;", "Lcom/zui/notes/main/databinding/FragmentPreviewBinding;", "editFinish", "", "getEditFinish", "()Z", "setEditFinish", "(Z)V", "ignoreTitleEditorChanged", "getIgnoreTitleEditorChanged", "setIgnoreTitleEditorChanged", "mStopVoice", "Lcom/zui/notes/main/ui/viewmodel/VoiceViewModel$StopVoiceInterface;", "mVoiceSpan", "Lcom/zui/notes/main/ui/edit/spans/VoiceSpan;", "stopVoiceListener", "Lcom/zui/notes/main/ui/edit/voice/RecordVoiceButton$StopVoiceListener;", "getStopVoiceListener", "()Lcom/zui/notes/main/ui/edit/voice/RecordVoiceButton$StopVoiceListener;", "setStopVoiceListener", "(Lcom/zui/notes/main/ui/edit/voice/RecordVoiceButton$StopVoiceListener;)V", "addNoneVoiceSpan", "", "voiceName", "", "getNoteInfo", "Lkotlin/Function0;", "Lcom/zui/notes/data/entity/Note;", "addVoice", "activity", "Landroid/app/Activity;", "getVoiceListener", "Lcom/zui/notes/main/ui/edit/voice/VoiceClickListener;", "editText", "Landroid/widget/EditText;", "setNoteInfo", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "noteInfo", "hideInputMethod", "context", "Landroid/content/Context;", "init", "record", "setNewSpan", "obj", "", "Lcom/zui/notes/main/widget/NotesEditText;", "setStopVoice", "stopVoice", "StopVoiceInterface", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class VoiceViewModel extends ViewModel {
    private SoftReference<FragmentPreviewBinding> binding;
    private boolean editFinish;
    private boolean ignoreTitleEditorChanged;
    private StopVoiceInterface mStopVoice;
    private VoiceSpan mVoiceSpan;
    public RecordVoiceButton.StopVoiceListener stopVoiceListener;

    /* JADX INFO: compiled from: VoiceViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H&¨\u0006\u0005"}, d2 = {"Lcom/zui/notes/main/ui/viewmodel/VoiceViewModel$StopVoiceInterface;", "", "stop", "", "", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface StopVoiceInterface {
        void stop(boolean stop);
    }

    private final void setNewSpan(Object obj, NotesEditText editText) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼");
        spannableStringBuilder.setSpan(obj, 0, 1, 33);
        Selection selection = new Selection(editText);
        SpannableStringBuilder spannableStringBuilderMatchParagraph = Paragraph.matchParagraph(editText, spannableStringBuilder, selection, true);
        Editable editableText = editText.getEditableText();
        Intrinsics.checkNotNullExpressionValue(editableText, "editText.editableText");
        if (!selection.isEmpty()) {
            editableText.replace(selection.start(), selection.end(), spannableStringBuilderMatchParagraph);
            android.text.Selection.setSelection(editableText, selection.start() + spannableStringBuilderMatchParagraph.length());
        } else if (selection.start() < 0) {
            editableText.append((CharSequence) spannableStringBuilderMatchParagraph);
        } else {
            editableText.insert(selection.start(), spannableStringBuilderMatchParagraph);
        }
        if (selection.start() == 0) {
            NoteGraffitiHelper.getInstance().refreshOpenedGraffitiViewLocation();
        }
    }

    public final boolean getIgnoreTitleEditorChanged() {
        return this.ignoreTitleEditorChanged;
    }

    public final void setIgnoreTitleEditorChanged(boolean z) {
        this.ignoreTitleEditorChanged = z;
    }

    public final RecordVoiceButton.StopVoiceListener getStopVoiceListener() {
        RecordVoiceButton.StopVoiceListener stopVoiceListener = this.stopVoiceListener;
        if (stopVoiceListener != null) {
            return stopVoiceListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stopVoiceListener");
        return null;
    }

    public final void setStopVoiceListener(RecordVoiceButton.StopVoiceListener stopVoiceListener) {
        Intrinsics.checkNotNullParameter(stopVoiceListener, "<set-?>");
        this.stopVoiceListener = stopVoiceListener;
    }

    public final void init(final Context context, final FragmentPreviewBinding binding) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = new SoftReference<>(binding);
        setStopVoiceListener(new RecordVoiceButton.StopVoiceListener() { // from class: com.zui.notes.main.ui.viewmodel.VoiceViewModel.init.1
            private String mResults = "";

            @Override // com.zui.notes.main.ui.edit.voice.RecordVoiceButton.StopVoiceListener
            public void onIntermediateResult(String result) {
                if (result == null || VoiceViewModel.this.mVoiceSpan == null) {
                    return;
                }
                Logger.d("voiceNote- onIntermediateResult: " + result);
                binding.editContent.setStartVoiceText(true);
                updateVoiceText(result, false);
            }

            @Override // com.zui.notes.main.ui.edit.voice.RecordVoiceButton.StopVoiceListener
            public void onResult(String result) {
                Logger.d("voiceNote-onResult: into : " + result);
                if (VoiceViewModel.this.mVoiceSpan != null) {
                    Logger.d("onResult: " + result);
                    updateVoiceText(" ", false);
                    binding.editContent.setStartVoiceText(false);
                    updateVoiceText(result, true);
                    this.mResults = "";
                    Logger.d("onResult: editFinish=" + VoiceViewModel.this.getEditFinish());
                    if (VoiceViewModel.this.getEditFinish() || binding.editActivityBottomRecordVoice.getIsRecording()) {
                        return;
                    }
                    PreviewFragment.focusEditText(binding.editContent, true);
                    if (!DeviceUtils.isOrientationLand2(ApplicationContext.INSTANCE.getContext()) && ScreenUtils.isPad(ApplicationContext.INSTANCE.getContext())) {
                        binding.editBottomBarPortrait.getRoot().setVisibility(0);
                    } else {
                        if (ScreenUtils.isPad(ApplicationContext.INSTANCE.getContext())) {
                            return;
                        }
                        binding.editBottomBarPhone.getRoot().setVisibility(0);
                    }
                }
            }

            @Override // com.zui.notes.main.ui.edit.voice.RecordVoiceButton.StopVoiceListener
            public void onStopVoice(int cont) {
                Logger.i("voiceNote- onStopVoice: " + cont);
                if (VoiceViewModel.this.mVoiceSpan != null && cont >= 1) {
                    VoiceSpan voiceSpan = VoiceViewModel.this.mVoiceSpan;
                    Intrinsics.checkNotNull(voiceSpan);
                    voiceSpan.setTimeLength(cont);
                }
                StopVoiceInterface stopVoiceInterface = VoiceViewModel.this.mStopVoice;
                if (stopVoiceInterface != null) {
                    stopVoiceInterface.stop(false);
                }
                binding.editContent.setEnabled(true);
                binding.noteTitle.allowKeyboardShow(true);
                binding.editContent.allowKeyboardShow(true);
                binding.editContent.requestLayout();
                binding.editContent.setStartVoiceText(false);
                VoiceViewModel.this.mVoiceSpan = null;
                this.mResults = "";
                if (ScreenUtils.isPad(ApplicationContext.INSTANCE.getContext())) {
                    if (!DeviceUtils.isOrientationLand2(ApplicationContext.INSTANCE.getContext())) {
                        if (binding.editContent.getMode() != NoteMode.PEN) {
                            binding.editBottomBarPortrait.getRoot().setVisibility(0);
                        } else {
                            binding.editBottomBarPortrait.getRoot().setVisibility(8);
                        }
                    } else if (binding.editContent.getMode() != NoteMode.PEN) {
                        binding.titleActivityEditLayout.editActivityBottomLl.getRoot().setVisibility(0);
                    } else {
                        binding.titleActivityEditLayout.editActivityBottomLl.getRoot().setVisibility(8);
                    }
                } else if (binding.editContent.getMode() != NoteMode.PEN) {
                    binding.editBottomBarPhone.getRoot().setVisibility(0);
                } else {
                    binding.editBottomBarPhone.getRoot().setVisibility(8);
                }
                binding.editBottomBarPhone.editActivityIvPic.setEnabled(true);
                binding.editBottomBarPhone.editActivityIvVoice.setEnabled(true);
                binding.editBottomBarPortrait.editActivityIvPic.setEnabled(true);
                binding.editBottomBarPortrait.editActivityIvVoice.setEnabled(true);
                binding.editBottomBarPortrait.editActivityIvUndo.setEnabled(true);
                binding.titleActivityEditLayout.editActivityBottomLl.editActivityIvPic.setEnabled(true);
                binding.titleActivityEditLayout.editActivityBottomLl.editActivityIvVoice.setEnabled(true);
                binding.titleActivityEditLayout.editActivityBottomLl.editActivityIvUndo.setEnabled(true);
                binding.titleActivityEditLayout.editActivityBottomLl.editActivityIvCheck.setEnabled(true);
            }

            @Override // com.zui.notes.main.ui.edit.voice.RecordVoiceButton.StopVoiceListener
            public void onError(int recordTime) {
                binding.editContent.setEnabled(true);
                Logger.i("onError: ");
                VoiceViewModel.this.setIgnoreTitleEditorChanged(true);
                if (VoiceViewModel.this.mVoiceSpan != null) {
                    VoiceSpan voiceSpan = VoiceViewModel.this.mVoiceSpan;
                    Intrinsics.checkNotNull(voiceSpan);
                    String result = voiceSpan.getResult();
                    updateVoiceText(" ", false);
                    binding.editContent.setStartVoiceText(false);
                    if (result != null) {
                        Logger.d("onError: voice span result not null, recordTime:" + recordTime);
                        VoiceSpan voiceSpan2 = VoiceViewModel.this.mVoiceSpan;
                        Intrinsics.checkNotNull(voiceSpan2);
                        voiceSpan2.setTimeLength(recordTime);
                        updateVoiceText(result, true);
                    } else {
                        Logger.d("onError: voice span result is null, recordTime:" + recordTime);
                        VoiceSpan voiceSpan3 = VoiceViewModel.this.mVoiceSpan;
                        Intrinsics.checkNotNull(voiceSpan3);
                        voiceSpan3.setTimeLength(recordTime);
                        updateVoiceText("", false);
                    }
                }
                VoiceViewModel.this.setIgnoreTitleEditorChanged(false);
                PreviewFragment.focusEditText(binding.editContent, true);
                if (!DeviceUtils.isOrientationLand2(ApplicationContext.INSTANCE.getContext()) && ScreenUtils.isPad(ApplicationContext.INSTANCE.getContext())) {
                    binding.editBottomBarPortrait.getRoot().setVisibility(0);
                } else if (!ScreenUtils.isPad(ApplicationContext.INSTANCE.getContext())) {
                    binding.editBottomBarPhone.getRoot().setVisibility(0);
                }
                if (!NetworkUtils.INSTANCE.isConnected(ApplicationContext.INSTANCE.getContext())) {
                    Utils.showToast(context, R.string.sync_error_network_not_available);
                } else {
                    Utils.showToast(context, R.string.network_connection_erro);
                }
            }

            @Override // com.zui.notes.main.ui.edit.voice.RecordVoiceButton.StopVoiceListener
            public void stopVoice(boolean stop) {
                Logger.d("voice ===========> " + stop);
            }

            private final void updateVoiceText(String content, boolean isAddHistory) {
                if (DeviceUtils.isRegionRow() || VoiceViewModel.this.mVoiceSpan == null) {
                    Logger.d("updateVoiceText, is row return!");
                    return;
                }
                Logger.d("voiceNote- updateVoiceText: " + content);
                binding.editContent.setIllegalText(!isAddHistory);
                int spanEnd = binding.editContent.getText().getSpanEnd(VoiceViewModel.this.mVoiceSpan);
                Editable editableText = binding.editContent.getEditableText();
                Intrinsics.checkNotNullExpressionValue(editableText, "binding.editContent.editableText");
                if (content != null && content.length() + editableText.length() > 20000) {
                    Logger.d("text Over Length is return!");
                    return;
                }
                int i = spanEnd + 1;
                String str = this.mResults;
                Intrinsics.checkNotNull(str);
                int length = i + str.length();
                binding.editContent.setVoiceText(true);
                try {
                    String strTrimIndent = StringsKt.trimIndent("\n                        " + content + "\n\n                        ");
                    if (StringsKt.trim((CharSequence) strTrimIndent.toString()).toString().length() > 0) {
                        String str2 = this.mResults;
                        if (str2 != null) {
                            if (str2.length() == 0) {
                                Logger.d("updateVoiceText insert,text:" + strTrimIndent);
                                editableText.insert(spanEnd, '\n' + strTrimIndent);
                            } else {
                                Logger.d("updateVoiceText replace,text:" + strTrimIndent);
                                editableText.replace(i, length, strTrimIndent, 0, strTrimIndent.length());
                            }
                        }
                        this.mResults = strTrimIndent;
                        binding.editContent.setSelection((strTrimIndent.length() + i) - 1);
                    }
                    VoiceSpan voiceSpan = VoiceViewModel.this.mVoiceSpan;
                    if (voiceSpan != null) {
                        voiceSpan.setResult(this.mResults);
                    }
                } catch (IndexOutOfBoundsException e) {
                    Logger.d("updateVoiceText :: index out of bounds " + e.getMessage());
                }
                binding.editContent.setVoiceText(false);
            }
        });
    }

    private final void hideInputMethod(Context context, EditText editText) {
        ContextHelperKt.hideInputMethod(context, editText.getWindowToken());
    }

    private final void record(Context context, Function0<Note> getNoteInfo, Function0<VoiceClickListener> getVoiceListener, EditText editText, Function1<? super Note, Unit> setNoteInfo) {
        Logger.d("voiceNote- record... ");
        this.editFinish = false;
        hideInputMethod(context, editText);
        stopVoice(getVoiceListener);
        setNoteInfo.invoke(getNoteInfo.invoke());
        if (TextUtils.isEmpty(getNoteInfo.invoke().getVoiceFolder())) {
            getNoteInfo.invoke().setVoiceFolder(DataUtil.INSTANCE.createFolder());
        }
        SoftReference<FragmentPreviewBinding> softReference = this.binding;
        if (softReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            softReference = null;
        }
        final FragmentPreviewBinding fragmentPreviewBinding = softReference.get();
        if (fragmentPreviewBinding != null) {
            fragmentPreviewBinding.editContent.post(new Runnable() { // from class: com.zui.notes.main.ui.viewmodel.VoiceViewModel$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VoiceViewModel.m320record$lambda0(fragmentPreviewBinding);
                }
            });
            fragmentPreviewBinding.editBottomBarPortrait.getRoot().setVisibility(8);
            fragmentPreviewBinding.editBottomBarPhone.getRoot().setVisibility(8);
            fragmentPreviewBinding.titleActivityEditLayout.editActivityBottomLl.editActivityIvCheck.setEnabled(false);
            fragmentPreviewBinding.titleActivityEditLayout.editActivityBottomLl.editActivityIvPic.setEnabled(false);
            fragmentPreviewBinding.titleActivityEditLayout.editActivityBottomLl.editActivityIvVoice.setEnabled(false);
            fragmentPreviewBinding.titleActivityEditLayout.editActivityBottomLl.editActivityIvUndo.setEnabled(false);
            fragmentPreviewBinding.titleActivityEditLayout.editActivityBottomLl.editActivityIvRedo.setEnabled(false);
            fragmentPreviewBinding.noteTitle.allowKeyboardShow(false);
            fragmentPreviewBinding.editContent.allowKeyboardShow(false);
            PreviewFragment.focusEditText(fragmentPreviewBinding.editContent, false);
            PreviewFragment.focusEditText(fragmentPreviewBinding.noteTitle, false);
            String strCreateVoiceName = DataUtil.INSTANCE.createVoiceName(context);
            String imageFolderPath = DataUtil.INSTANCE.getImageFolderPath(context, getNoteInfo.invoke().getVoiceFolder());
            Logger.d("voiceNote-record : voicePath = " + imageFolderPath + " --- voiceName = " + strCreateVoiceName);
            fragmentPreviewBinding.editActivityBottomRecordVoice.startVoice(imageFolderPath, strCreateVoiceName);
            addNoneVoiceSpan(strCreateVoiceName, getNoteInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: record$lambda-0, reason: not valid java name */
    public static final void m320record$lambda0(FragmentPreviewBinding fragmentPreviewBinding) {
        fragmentPreviewBinding.editActivityBottomRecordVoice.setVisibility(0);
    }

    private final void addNoneVoiceSpan(String voiceName, Function0<Note> getNoteInfo) {
        VoiceSpan voiceSpan = new VoiceSpan();
        this.mVoiceSpan = voiceSpan;
        Intrinsics.checkNotNull(voiceSpan);
        voiceSpan.setFileName(voiceName);
        VoiceSpan voiceSpan2 = this.mVoiceSpan;
        Intrinsics.checkNotNull(voiceSpan2);
        voiceSpan2.setFolder(getNoteInfo.invoke().getVoiceFolder());
        SoftReference<FragmentPreviewBinding> softReference = this.binding;
        if (softReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            softReference = null;
        }
        FragmentPreviewBinding fragmentPreviewBinding = softReference.get();
        if (fragmentPreviewBinding != null) {
            VoiceSpan voiceSpan3 = this.mVoiceSpan;
            Intrinsics.checkNotNull(voiceSpan3);
            NotesEditText notesEditText = fragmentPreviewBinding.editContent;
            Intrinsics.checkNotNullExpressionValue(notesEditText, "previewBinding.editContent");
            setNewSpan(voiceSpan3, notesEditText);
        }
    }

    public final boolean getEditFinish() {
        return this.editFinish;
    }

    public final void setEditFinish(boolean z) {
        this.editFinish = z;
    }

    public final void stopVoice(Function0<VoiceClickListener> getVoiceListener) {
        Intrinsics.checkNotNullParameter(getVoiceListener, "getVoiceListener");
        Logger.d("voiceNote- stopVoice");
        SoftReference<FragmentPreviewBinding> softReference = this.binding;
        if (softReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            softReference = null;
        }
        FragmentPreviewBinding fragmentPreviewBinding = softReference.get();
        if (fragmentPreviewBinding != null) {
            fragmentPreviewBinding.editContent.setFocusable(true);
            if (fragmentPreviewBinding.editActivityBottomRecordVoice.getVisibility() == 0) {
                fragmentPreviewBinding.editActivityBottomRecordVoice.stopVoice();
            }
        }
        VoiceClickListener voiceClickListenerInvoke = getVoiceListener.invoke();
        if (voiceClickListenerInvoke != null) {
            voiceClickListenerInvoke.stopVoice();
        }
    }

    public final void addVoice(Activity activity, Function0<Note> getNoteInfo, Function0<VoiceClickListener> getVoiceListener, EditText editText, Function1<? super Note, Unit> setNoteInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(getNoteInfo, "getNoteInfo");
        Intrinsics.checkNotNullParameter(getVoiceListener, "getVoiceListener");
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(setNoteInfo, "setNoteInfo");
        Logger.d("voiceNote- addVoice... ");
        record(activity, getNoteInfo, getVoiceListener, editText, setNoteInfo);
    }

    public final void setStopVoice(StopVoiceInterface mStopVoice) {
        this.mStopVoice = mStopVoice;
    }
}
