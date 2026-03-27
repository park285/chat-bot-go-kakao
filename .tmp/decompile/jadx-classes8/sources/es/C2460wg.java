package es;

import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: renamed from: es.wg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchRadioChipLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2460wg implements H5.a {
    public final TabLayout a;
    public final TabLayout b;

    public C2460wg(TabLayout tabLayout, TabLayout tabLayout2) {
        this.a = tabLayout;
        this.b = tabLayout2;
    }

    public static C2460wg a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TabLayout tabLayout = (TabLayout) view;
        return new C2460wg(tabLayout, tabLayout);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TabLayout getRoot() {
        return this.a;
    }
}
