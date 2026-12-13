package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;
import com.zui.notes.main.widget.OverScrollLayout;
import com.zui.notes.main.widget.PromptTextView;
import com.zui.notes.main.widget.SwipeRecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class ActivityMainBinding implements ViewBinding {
    public final Button btnAddNote;
    public final LinearLayout cloudServiceJump;
    public final View deleteLine;
    public final View divider;
    public final EditBarLayoutBinding editBarLayout;
    public final Guideline guidelineMainActivity;
    public final ImageView iconSearch;
    public final ImageView ivActivityMainNoData;
    public final ConstraintLayout leftLayout;
    public final LinearLayout mainEmptyView;
    public final LinearLayout mainLayout;
    public final SwipeRecyclerView notesList;
    public final TextView openSync;
    public final FrameLayout preContainer;
    public final FrameLayout preFragment;
    public final OverScrollLayout recyclerLayout;
    public final RelativeLayout rlBottomDelete;
    private final LinearLayout rootView;
    public final TextView searchCancel;
    public final ImageView searchClear;
    public final EditText searchEditView;
    public final ImageView searchEmptyImg;
    public final TextView searchEmptyView;
    public final ConstraintLayout searchLayout;
    public final RecyclerView searchList;
    public final RelativeLayout searchText;
    public final RelativeLayout searchTitleBar;
    public final TitleBarLayoutBinding titleBarLayout;
    public final RelativeLayout titleLayout;
    public final TextView tvActivityMainNoData;
    public final TextView tvBottomDelete;
    public final TextView tvMainTitle;
    public final PromptTextView tvVoiceReminder;

    private ActivityMainBinding(LinearLayout linearLayout, Button button, LinearLayout linearLayout2, View view, View view2, EditBarLayoutBinding editBarLayoutBinding, Guideline guideline, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, LinearLayout linearLayout3, LinearLayout linearLayout4, SwipeRecyclerView swipeRecyclerView, TextView textView, FrameLayout frameLayout, FrameLayout frameLayout2, OverScrollLayout overScrollLayout, RelativeLayout relativeLayout, TextView textView2, ImageView imageView3, EditText editText, ImageView imageView4, TextView textView3, ConstraintLayout constraintLayout2, RecyclerView recyclerView, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TitleBarLayoutBinding titleBarLayoutBinding, RelativeLayout relativeLayout4, TextView textView4, TextView textView5, TextView textView6, PromptTextView promptTextView) {
        this.rootView = linearLayout;
        this.btnAddNote = button;
        this.cloudServiceJump = linearLayout2;
        this.deleteLine = view;
        this.divider = view2;
        this.editBarLayout = editBarLayoutBinding;
        this.guidelineMainActivity = guideline;
        this.iconSearch = imageView;
        this.ivActivityMainNoData = imageView2;
        this.leftLayout = constraintLayout;
        this.mainEmptyView = linearLayout3;
        this.mainLayout = linearLayout4;
        this.notesList = swipeRecyclerView;
        this.openSync = textView;
        this.preContainer = frameLayout;
        this.preFragment = frameLayout2;
        this.recyclerLayout = overScrollLayout;
        this.rlBottomDelete = relativeLayout;
        this.searchCancel = textView2;
        this.searchClear = imageView3;
        this.searchEditView = editText;
        this.searchEmptyImg = imageView4;
        this.searchEmptyView = textView3;
        this.searchLayout = constraintLayout2;
        this.searchList = recyclerView;
        this.searchText = relativeLayout2;
        this.searchTitleBar = relativeLayout3;
        this.titleBarLayout = titleBarLayoutBinding;
        this.titleLayout = relativeLayout4;
        this.tvActivityMainNoData = textView4;
        this.tvBottomDelete = textView5;
        this.tvMainTitle = textView6;
        this.tvVoiceReminder = promptTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivityMainBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityMainBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_main, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityMainBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        int i = R.id.btn_add_note;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.cloud_service_jump;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.delete_line))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.divider))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.edit_bar_layout))) != null) {
                EditBarLayoutBinding editBarLayoutBindingBind = EditBarLayoutBinding.bind(viewFindChildViewById3);
                i = R.id.guideline_main_activity;
                Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                if (guideline != null) {
                    i = R.id.icon_search;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.iv_activity_main_no_data;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView2 != null) {
                            i = R.id.left_layout;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                            if (constraintLayout != null) {
                                i = R.id.main_empty_view;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout2 != null) {
                                    LinearLayout linearLayout3 = (LinearLayout) view;
                                    i = R.id.notes_list;
                                    SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) ViewBindings.findChildViewById(view, i);
                                    if (swipeRecyclerView != null) {
                                        i = R.id.open_sync;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView != null) {
                                            i = R.id.pre_container;
                                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                            if (frameLayout != null) {
                                                i = R.id.pre_fragment;
                                                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                if (frameLayout2 != null) {
                                                    i = R.id.recycler_layout;
                                                    OverScrollLayout overScrollLayout = (OverScrollLayout) ViewBindings.findChildViewById(view, i);
                                                    if (overScrollLayout != null) {
                                                        i = R.id.rl_bottom_delete;
                                                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                        if (relativeLayout != null) {
                                                            i = R.id.search_cancel;
                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView2 != null) {
                                                                i = R.id.search_clear;
                                                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                if (imageView3 != null) {
                                                                    i = R.id.search_edit_view;
                                                                    EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                                                                    if (editText != null) {
                                                                        i = R.id.search_empty_img;
                                                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                        if (imageView4 != null) {
                                                                            i = R.id.search_empty_view;
                                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView3 != null) {
                                                                                i = R.id.searchLayout;
                                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                if (constraintLayout2 != null) {
                                                                                    i = R.id.search_list;
                                                                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                                                    if (recyclerView != null) {
                                                                                        i = R.id.search_text;
                                                                                        RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                        if (relativeLayout2 != null) {
                                                                                            i = R.id.search_title_bar;
                                                                                            RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                            if (relativeLayout3 != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.title_bar_layout))) != null) {
                                                                                                TitleBarLayoutBinding titleBarLayoutBindingBind = TitleBarLayoutBinding.bind(viewFindChildViewById4);
                                                                                                i = R.id.title_layout;
                                                                                                RelativeLayout relativeLayout4 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                if (relativeLayout4 != null) {
                                                                                                    i = R.id.tv_activity_main_no_data;
                                                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (textView4 != null) {
                                                                                                        i = R.id.tv_bottom_delete;
                                                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (textView5 != null) {
                                                                                                            i = R.id.tv_main_title;
                                                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                            if (textView6 != null) {
                                                                                                                i = R.id.tv_voice_reminder;
                                                                                                                PromptTextView promptTextView = (PromptTextView) ViewBindings.findChildViewById(view, i);
                                                                                                                if (promptTextView != null) {
                                                                                                                    return new ActivityMainBinding(linearLayout3, button, linearLayout, viewFindChildViewById, viewFindChildViewById2, editBarLayoutBindingBind, guideline, imageView, imageView2, constraintLayout, linearLayout2, linearLayout3, swipeRecyclerView, textView, frameLayout, frameLayout2, overScrollLayout, relativeLayout, textView2, imageView3, editText, imageView4, textView3, constraintLayout2, recyclerView, relativeLayout2, relativeLayout3, titleBarLayoutBindingBind, relativeLayout4, textView4, textView5, textView6, promptTextView);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
