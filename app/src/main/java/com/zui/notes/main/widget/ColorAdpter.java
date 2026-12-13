package com.zui.notes.main.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.zui.notes.main.R;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ColorAdpter extends BaseAdapter {
    private List<Integer> list;
    private Context mContext;
    private LayoutInflater mInflater;
    private int mLastSelectColor = -1;
    private int selectColor;

    public ColorAdpter(Context context, List<Integer> list) {
        this.list = list;
        this.mContext = context;
        this.mInflater = LayoutInflater.from(context);
    }

    public static List<Integer> getResourcesId(Context context, int i) {
        TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(i);
        int length = typedArrayObtainTypedArray.length();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < length; i2++) {
            arrayList.add(Integer.valueOf(typedArrayObtainTypedArray.getResourceId(i2, 0)));
        }
        typedArrayObtainTypedArray.recycle();
        return arrayList;
    }

    public static List<String> getColorStringId() {
        TypedArray typedArrayObtainTypedArray = MainApplication.getInstance().getResources().obtainTypedArray(R.array.cvaa_penColor);
        int length = typedArrayObtainTypedArray.length();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < length; i++) {
            arrayList.add(typedArrayObtainTypedArray.getString(i));
        }
        typedArrayObtainTypedArray.recycle();
        return arrayList;
    }

    public void freshColor(List<Integer> list) {
        if (list != null) {
            this.list = list;
        }
        notifyDataSetChanged();
    }

    public void freshSelectColor(int i) {
        this.selectColor = i;
    }

    public void setmLastSelectColor(int i) {
        if (this.selectColor == -1) {
            return;
        }
        this.mLastSelectColor = i;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.list.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return this.list.get(i).hashCode();
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        Holder holder;
        Drawable drawableMutate;
        if (view == null) {
            view = this.mInflater.inflate(R.layout.coloradpter, viewGroup, false);
            holder = new Holder();
            holder.image = (ImageView) view.findViewById(R.id.color_pick);
            view.setTag(holder);
        } else {
            holder = (Holder) view.getTag();
        }
        if (holder.image != null) {
            holder.image.setBackground(MainApplication.getInstance().getDrawable(this.list.get(i).intValue()));
            holder.image.setContentDescription(getColorStringId().get(i));
            Logger.d("selectColor: " + this.selectColor + "; mLastSelectColor: " + this.mLastSelectColor);
            if (this.selectColor == i) {
                holder.image.setScaleType(ImageView.ScaleType.CENTER_CROP);
                big(holder.image);
                Context context = this.mContext;
                if (context != null && (drawableMutate = context.getDrawable(R.drawable.color_adapter_select).mutate()) != null) {
                    drawableMutate.setTint(ContextCompat.getColor(this.mContext, this.list.get(i).intValue()));
                    holder.image.setBackground(drawableMutate);
                }
            } else if (this.mLastSelectColor == i) {
                small(holder.image);
                holder.image.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            }
        }
        return view;
    }

    class Holder {
        ImageView image;

        Holder() {
        }
    }

    public int getmLastSelectColor() {
        return this.mLastSelectColor;
    }

    private void big(View view) {
        AnimationSet animationSet = new AnimationSet(true);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.2f, 1.0f, 1.2f, 1, 0.6f, 1, 0.6f);
        scaleAnimation.setDuration(0L);
        scaleAnimation.setFillAfter(true);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setFillAfter(true);
        view.clearAnimation();
        view.startAnimation(animationSet);
    }

    private void small(View view) {
        AnimationSet animationSet = new AnimationSet(true);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.2f, 1.0f, 1.2f, 1.0f, 1, 0.6f, 1, 0.6f);
        scaleAnimation.setDuration(0L);
        scaleAnimation.setFillAfter(true);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setFillAfter(true);
        view.startAnimation(animationSet);
    }
}
