package es;

import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.v6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunctionalElementLayer1LayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2432v6 implements H5.a {
    public final ConstraintLayout a;
    public final ViewStub b;
    public final ViewStub c;

    public C2432v6(ConstraintLayout constraintLayout, ViewStub viewStub, ViewStub viewStub2) {
        this.a = constraintLayout;
        this.b = viewStub;
        this.c = viewStub2;
    }

    public static C2432v6 a(View view) {
        int i = 2131362026;
        ViewStub viewStub = (ViewStub) H5.b.a(view, 2131362026);
        if (viewStub != null) {
            i = 2131365640;
            ViewStub viewStub2 = (ViewStub) H5.b.a(view, 2131365640);
            if (viewStub2 != null) {
                return new C2432v6((ConstraintLayout) view, viewStub, viewStub2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
