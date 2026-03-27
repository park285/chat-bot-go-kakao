package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: renamed from: es.f4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentChatToolAlbumBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2144f4 implements H5.a {
    public final ConstraintLayout a;
    public final C2066ah b;
    public final ConstraintLayout c;
    public final bh d;
    public final FragmentContainerView e;
    public final FrameLayout f;
    public final ch g;

    public C2144f4(ConstraintLayout constraintLayout, C2066ah c2066ah, ConstraintLayout constraintLayout2, bh bhVar, FragmentContainerView fragmentContainerView, FrameLayout frameLayout, ch chVar) {
        this.a = constraintLayout;
        this.b = c2066ah;
        this.c = constraintLayout2;
        this.d = bhVar;
        this.e = fragmentContainerView;
        this.f = frameLayout;
        this.g = chVar;
    }

    public static C2144f4 a(View view) {
        int i = 2131362054;
        View viewA = H5.b.a(view, 2131362054);
        if (viewA != null) {
            C2066ah c2066ahA = C2066ah.a(viewA);
            i = 2131362524;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362524);
            if (constraintLayoutA != null) {
                i = 2131363365;
                View viewA2 = H5.b.a(view, 2131363365);
                if (viewA2 != null) {
                    bh bhVarA = bh.a(viewA2);
                    i = 2131363958;
                    FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131363958);
                    if (fragmentContainerViewA != null) {
                        i = 2131364112;
                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364112);
                        if (frameLayout != null) {
                            i = 2131366212;
                            View viewA3 = H5.b.a(view, 2131366212);
                            if (viewA3 != null) {
                                return new C2144f4((ConstraintLayout) view, c2066ahA, constraintLayoutA, bhVarA, fragmentContainerViewA, frameLayout, ch.a(viewA3));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2144f4 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559468, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
