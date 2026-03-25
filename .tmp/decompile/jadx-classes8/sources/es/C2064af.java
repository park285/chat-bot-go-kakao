package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.af, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileNoticeLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2064af implements H5.a {
    public final ConstraintLayout a;
    public final AppCompatImageButton b;
    public final TextView c;
    public final ConstraintLayout d;

    public C2064af(ConstraintLayout constraintLayout, AppCompatImageButton appCompatImageButton, TextView textView, ConstraintLayout constraintLayout2) {
        this.a = constraintLayout;
        this.b = appCompatImageButton;
        this.c = textView;
        this.d = constraintLayout2;
    }

    public static C2064af a(View view) {
        int i = 2131362389;
        AppCompatImageButton appCompatImageButtonA = H5.b.a(view, 2131362389);
        if (appCompatImageButtonA != null) {
            i = 2131367516;
            TextView textView = (TextView) H5.b.a(view, 2131367516);
            if (textView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new C2064af(constraintLayout, appCompatImageButtonA, textView, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2064af c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560893, viewGroup, false);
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
