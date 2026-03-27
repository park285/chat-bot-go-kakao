package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: renamed from: es.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AddFriendByQrBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2104d0 implements H5.a {
    public final ScrollView a;
    public final ScrollView b;
    public final FragmentContainerView c;

    public C2104d0(ScrollView scrollView, ScrollView scrollView2, FragmentContainerView fragmentContainerView) {
        this.a = scrollView;
        this.b = scrollView2;
        this.c = fragmentContainerView;
    }

    public static C2104d0 a(View view) {
        ScrollView scrollView = (ScrollView) view;
        FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131365991);
        if (fragmentContainerViewA != null) {
            return new C2104d0(scrollView, scrollView, fragmentContainerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131365991)));
    }

    public static C2104d0 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2104d0 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558511, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
