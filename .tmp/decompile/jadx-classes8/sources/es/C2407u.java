package es;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: renamed from: es.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityMainSettingBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2407u implements H5.a {
    public final FrameLayout a;
    public final FrameLayout b;
    public final RecyclerView c;
    public final FrameLayout d;
    public final TopShadow e;

    public C2407u(FrameLayout frameLayout, FrameLayout frameLayout2, RecyclerView recyclerView, FrameLayout frameLayout3, TopShadow topShadow) {
        this.a = frameLayout;
        this.b = frameLayout2;
        this.c = recyclerView;
        this.d = frameLayout3;
        this.e = topShadow;
    }

    public static C2407u a(View view) {
        int i = 2131362947;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362947);
        if (frameLayout != null) {
            i = 2131366152;
            RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
            if (recyclerViewA != null) {
                FrameLayout frameLayout2 = (FrameLayout) view;
                i = 2131367240;
                TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                if (topShadow != null) {
                    return new C2407u(frameLayout2, frameLayout, recyclerViewA, frameLayout2, topShadow);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
