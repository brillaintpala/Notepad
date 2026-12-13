package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;
import com.zui.notes.main.ui.edit.voice.RecordVoiceButton;
import com.zui.notes.main.widget.NoteTitleText;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.main.widget.RecordWaveView;
import com.zui.notes.main.widget.rich.RichBackgroundView;
import com.zui.notes.main.widget.rich.RichScrollView;

/* JADX INFO: loaded from: classes2.dex */
public final class FragmentPreviewBinding implements ViewBinding {
    public final View aiNoteCover;
    public final View aiNoteDividerLine;
    public final TextView aiNoteTitle;
    public final ConstraintLayout aiNoteTitleContainer;
    public final ImageView aiNoteVoice;
    public final TextView aiNoteVoiceDuration;
    public final RecordWaveView aiNoteVoicePicture;
    public final FrameLayout bottomBar;
    public final RecordVoiceButton editActivityBottomRecordVoice;
    public final EditBottomBarPhoneBinding editBottomBarPhone;
    public final EditBottomBarBinding editBottomBarPortrait;
    public final NotesEditText editContent;
    public final zui.widget.TextView emptyPreview;
    public final ImageView graffiti;
    public final NoteTitleText noteTitle;
    public final RichBackgroundView rlContainer;
    private final ConstraintLayout rootView;
    public final RichScrollView scrollView;
    public final ConstraintLayout svEditContent;
    public final PreviewFragmentActionbarBinding titleActivityEditLayout;

    private FragmentPreviewBinding(ConstraintLayout constraintLayout, View view, View view2, TextView textView, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView2, RecordWaveView recordWaveView, FrameLayout frameLayout, RecordVoiceButton recordVoiceButton, EditBottomBarPhoneBinding editBottomBarPhoneBinding, EditBottomBarBinding editBottomBarBinding, NotesEditText notesEditText, zui.widget.TextView textView3, ImageView imageView2, NoteTitleText noteTitleText, RichBackgroundView richBackgroundView, RichScrollView richScrollView, ConstraintLayout constraintLayout3, PreviewFragmentActionbarBinding previewFragmentActionbarBinding) {
        this.rootView = constraintLayout;
        this.aiNoteCover = view;
        this.aiNoteDividerLine = view2;
        this.aiNoteTitle = textView;
        this.aiNoteTitleContainer = constraintLayout2;
        this.aiNoteVoice = imageView;
        this.aiNoteVoiceDuration = textView2;
        this.aiNoteVoicePicture = recordWaveView;
        this.bottomBar = frameLayout;
        this.editActivityBottomRecordVoice = recordVoiceButton;
        this.editBottomBarPhone = editBottomBarPhoneBinding;
        this.editBottomBarPortrait = editBottomBarBinding;
        this.editContent = notesEditText;
        this.emptyPreview = textView3;
        this.graffiti = imageView2;
        this.noteTitle = noteTitleText;
        this.rlContainer = richBackgroundView;
        this.scrollView = richScrollView;
        this.svEditContent = constraintLayout3;
        this.titleActivityEditLayout = previewFragmentActionbarBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentPreviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPreviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_preview, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentPreviewBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.ai_note_cover;
        View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.ai_note_divider_line))) != null) {
            i = R.id.ai_note_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.ai_note_title_container;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout != null) {
                    i = R.id.ai_note_voice;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.ai_note_voice_duration;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.ai_note_voice_picture;
                            RecordWaveView recordWaveView = (RecordWaveView) ViewBindings.findChildViewById(view, i);
                            if (recordWaveView != null) {
                                i = R.id.bottom_bar;
                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                if (frameLayout != null) {
                                    i = R.id.edit_activity_bottom_record_voice;
                                    RecordVoiceButton recordVoiceButton = (RecordVoiceButton) ViewBindings.findChildViewById(view, i);
                                    if (recordVoiceButton != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.edit_bottom_bar_phone))) != null) {
                                        EditBottomBarPhoneBinding editBottomBarPhoneBindingBind = EditBottomBarPhoneBinding.bind(viewFindChildViewById2);
                                        i = R.id.edit_bottom_bar_portrait;
                                        View viewFindChildViewById4 = ViewBindings.findChildViewById(view, i);
                                        if (viewFindChildViewById4 != null) {
                                            EditBottomBarBinding editBottomBarBindingBind = EditBottomBarBinding.bind(viewFindChildViewById4);
                                            i = R.id.edit_content;
                                            NotesEditText notesEditText = (NotesEditText) ViewBindings.findChildViewById(view, i);
                                            if (notesEditText != null) {
                                                i = R.id.empty_preview;
                                                zui.widget.TextView textView3 = (zui.widget.TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView3 != null) {
                                                    i = R.id.graffiti;
                                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                    if (imageView2 != null) {
                                                        i = R.id.note_title;
                                                        NoteTitleText noteTitleText = (NoteTitleText) ViewBindings.findChildViewById(view, i);
                                                        if (noteTitleText != null) {
                                                            i = R.id.rl_container;
                                                            RichBackgroundView richBackgroundView = (RichBackgroundView) ViewBindings.findChildViewById(view, i);
                                                            if (richBackgroundView != null) {
                                                                i = R.id.scrollView;
                                                                RichScrollView richScrollView = (RichScrollView) ViewBindings.findChildViewById(view, i);
                                                                if (richScrollView != null) {
                                                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                                                                    i = R.id.title_activity_edit_layout;
                                                                    View viewFindChildViewById5 = ViewBindings.findChildViewById(view, i);
                                                                    if (viewFindChildViewById5 != null) {
                                                                        return new FragmentPreviewBinding(constraintLayout2, viewFindChildViewById3, viewFindChildViewById, textView, constraintLayout, imageView, textView2, recordWaveView, frameLayout, recordVoiceButton, editBottomBarPhoneBindingBind, editBottomBarBindingBind, notesEditText, textView3, imageView2, noteTitleText, richBackgroundView, richScrollView, constraintLayout2, PreviewFragmentActionbarBinding.bind(viewFindChildViewById5));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
