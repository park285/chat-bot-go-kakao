package es;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: renamed from: es.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatThreadListLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2303o2 implements H5.a {
    public final CoordinatorLayout a;
    public final View b;
    public final FragmentContainerView c;

    public C2303o2(CoordinatorLayout coordinatorLayout, View view, FragmentContainerView fragmentContainerView) {
        this.a = coordinatorLayout;
        this.b = view;
        this.c = fragmentContainerView;
    }

    public static C2303o2 a(View view) {
        int i = 2131363238;
        View viewA = H5.b.a(view, 2131363238);
        if (viewA != null) {
            i = 2131367112;
            FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131367112);
            if (fragmentContainerViewA != null) {
                return new C2303o2((CoordinatorLayout) view, viewA, fragmentContainerViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.a;
    }
}
