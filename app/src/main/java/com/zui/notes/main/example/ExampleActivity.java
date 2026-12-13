package com.zui.notes.main.example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.android.arouter.launcher.ARouter;
import com.zui.notes.common.ARouterPath;
import com.zui.notes.common.base.BaseJavaActivity;
import com.zui.notes.main.databinding.ActivityExampleBinding;

/* JADX INFO: loaded from: classes2.dex */
public class ExampleActivity extends BaseJavaActivity<ActivityExampleBinding> {
    private ExampleViewModel viewModel;

    @Override // com.zui.notes.common.base.BaseJavaActivity, zui.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    public void initData() {
        ExampleViewModel exampleViewModel = (ExampleViewModel) new ViewModelProvider(this).get(ExampleViewModel.class);
        this.viewModel = exampleViewModel;
        exampleViewModel.getLiveData().observe(this, new Observer<ExampleBean>() { // from class: com.zui.notes.main.example.ExampleActivity.1
            @Override // androidx.lifecycle.Observer
            public void onChanged(ExampleBean exampleBean) {
                ((ActivityExampleBinding) ExampleActivity.this.binding).tvExampleContent.setText(exampleBean.getName());
            }
        });
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    protected void initViews() {
        ((ActivityExampleBinding) this.binding).btExample.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.example.ExampleActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ExampleActivity.this.viewModel.getAll();
            }
        });
        ((ActivityExampleBinding) this.binding).btLogin.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.example.ExampleActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ARouter.getInstance().build(ARouterPath.MAIN_HOME).navigation();
            }
        });
    }
}
