package com.zui.notes.main.example;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/* JADX INFO: loaded from: classes2.dex */
public class ExampleViewModel extends ViewModel {
    private MutableLiveData<ExampleBean> liveData = new MutableLiveData<>();

    public MutableLiveData<ExampleBean> getLiveData() {
        return this.liveData;
    }

    public void getAll() {
        ExampleBean exampleBean = new ExampleBean();
        exampleBean.setId("1");
        exampleBean.setName("bianqian");
        this.liveData.postValue(exampleBean);
    }
}
