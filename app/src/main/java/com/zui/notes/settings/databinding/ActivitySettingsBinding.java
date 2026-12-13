package com.zui.notes.settings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.settings.R;
import com.zui.notes.settings.widget.SyncLoadingView;
import zui.widget.Switch;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivitySettingsBinding implements ViewBinding {
    public final ImageView accountArrow;
    public final RelativeLayout accountSetting;
    public final ImageView aiArrow;
    public final RelativeLayout aiRecord;
    public final RelativeLayout features;
    public final ImageView featuresArrow;
    public final TextView lastSyncText;
    public final TextView lastSyncTime;
    public final ConstraintLayout layoutSyncNotes;
    public final RelativeLayout layoutSyncStatus;
    private final LinearLayout rootView;
    public final ImageView settingBack;
    public final ScrollView settingsScroll;
    public final ImageView statusArrow;
    public final Switch switchAutoSyncWlan;
    public final SyncLoadingView syncLoading;
    public final TextView syncNotes;
    public final FrameLayout syncNotesDivider;
    public final PreferenceChildLineBinding syncStateDivider;
    public final TextView tvSyncStatus;
    public final TextView tvSyncStatusTitle;
    public final TextView tvUserId;
    public final TextView tvUserIdTitle;
    public final RelativeLayout wlanSync;
    public final PreferenceChildLineBinding wlanSyncDivider;

    private ActivitySettingsBinding(LinearLayout linearLayout, ImageView imageView, RelativeLayout relativeLayout, ImageView imageView2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, ImageView imageView3, TextView textView, TextView textView2, ConstraintLayout constraintLayout, RelativeLayout relativeLayout4, ImageView imageView4, ScrollView scrollView, ImageView imageView5, Switch r17, SyncLoadingView syncLoadingView, TextView textView3, FrameLayout frameLayout, PreferenceChildLineBinding preferenceChildLineBinding, TextView textView4, TextView textView5, TextView textView6, TextView textView7, RelativeLayout relativeLayout5, PreferenceChildLineBinding preferenceChildLineBinding2) {
        this.rootView = linearLayout;
        this.accountArrow = imageView;
        this.accountSetting = relativeLayout;
        this.aiArrow = imageView2;
        this.aiRecord = relativeLayout2;
        this.features = relativeLayout3;
        this.featuresArrow = imageView3;
        this.lastSyncText = textView;
        this.lastSyncTime = textView2;
        this.layoutSyncNotes = constraintLayout;
        this.layoutSyncStatus = relativeLayout4;
        this.settingBack = imageView4;
        this.settingsScroll = scrollView;
        this.statusArrow = imageView5;
        this.switchAutoSyncWlan = r17;
        this.syncLoading = syncLoadingView;
        this.syncNotes = textView3;
        this.syncNotesDivider = frameLayout;
        this.syncStateDivider = preferenceChildLineBinding;
        this.tvSyncStatus = textView4;
        this.tvSyncStatusTitle = textView5;
        this.tvUserId = textView6;
        this.tvUserIdTitle = textView7;
        this.wlanSync = relativeLayout5;
        this.wlanSyncDivider = preferenceChildLineBinding2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySettingsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivitySettingsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_settings, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivitySettingsBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.account_arrow;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.account_setting;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
            if (relativeLayout != null) {
                i = R.id.ai_arrow;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R.id.ai_record;
                    RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                    if (relativeLayout2 != null) {
                        i = R.id.features;
                        RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                        if (relativeLayout3 != null) {
                            i = R.id.features_arrow;
                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView3 != null) {
                                i = R.id.last_sync_text;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.last_sync_time;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.layout_sync_notes;
                                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                        if (constraintLayout != null) {
                                            i = R.id.layout_sync_status;
                                            RelativeLayout relativeLayout4 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                            if (relativeLayout4 != null) {
                                                i = R.id.setting_back;
                                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                if (imageView4 != null) {
                                                    i = R.id.settings_scroll;
                                                    ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                                                    if (scrollView != null) {
                                                        i = R.id.status_arrow;
                                                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                        if (imageView5 != null) {
                                                            i = R.id.switch_auto_sync_wlan;
                                                            Switch r18 = (Switch) ViewBindings.findChildViewById(view, i);
                                                            if (r18 != null) {
                                                                i = R.id.sync_loading;
                                                                SyncLoadingView syncLoadingView = (SyncLoadingView) ViewBindings.findChildViewById(view, i);
                                                                if (syncLoadingView != null) {
                                                                    i = R.id.sync_notes;
                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView3 != null) {
                                                                        i = R.id.sync_notes_divider;
                                                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                        if (frameLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.sync_state_divider))) != null) {
                                                                            PreferenceChildLineBinding preferenceChildLineBindingBind = PreferenceChildLineBinding.bind(viewFindChildViewById);
                                                                            i = R.id.tv_sync_status;
                                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView4 != null) {
                                                                                i = R.id.tv_sync_status_title;
                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView5 != null) {
                                                                                    i = R.id.tv_user_id;
                                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView6 != null) {
                                                                                        i = R.id.tv_user_id_title;
                                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView7 != null) {
                                                                                            i = R.id.wlan_sync;
                                                                                            RelativeLayout relativeLayout5 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                            if (relativeLayout5 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.wlan_sync_divider))) != null) {
                                                                                                return new ActivitySettingsBinding((LinearLayout) view, imageView, relativeLayout, imageView2, relativeLayout2, relativeLayout3, imageView3, textView, textView2, constraintLayout, relativeLayout4, imageView4, scrollView, imageView5, r18, syncLoadingView, textView3, frameLayout, preferenceChildLineBindingBind, textView4, textView5, textView6, textView7, relativeLayout5, PreferenceChildLineBinding.bind(viewFindChildViewById2));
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
