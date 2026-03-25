package es;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: renamed from: es.d4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentChatHolderLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2108d4 implements H5.a {
    public final FrameLayout a;
    public final FragmentContainerView b;
    public final FragmentContainerView c;
    public final C2303o2 d;

    public C2108d4(FrameLayout frameLayout, FragmentContainerView fragmentContainerView, FragmentContainerView fragmentContainerView2, C2303o2 c2303o2) {
        this.a = frameLayout;
        this.b = fragmentContainerView;
        this.c = fragmentContainerView2;
        this.d = c2303o2;
    }

    public static C2108d4 a(View view) {
        int i = 2131362654;
        FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131362654);
        if (fragmentContainerViewA != null) {
            i = 2131367110;
            FragmentContainerView fragmentContainerViewA2 = H5.b.a(view, 2131367110);
            if (fragmentContainerViewA2 != null) {
                i = 2131367113;
                View viewA = H5.b.a(view, 2131367113);
                if (viewA != null) {
                    return new C2108d4((FrameLayout) view, fragmentContainerViewA, fragmentContainerViewA2, C2303o2.a(viewA));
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
