package es;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.kf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PungFriendsListSectionHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2244kf implements H5.a {
    public final ConstraintLayout a;
    public final AppCompatTextView b;
    public final View c;
    public final AppCompatTextView d;

    public C2244kf(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, View view, AppCompatTextView appCompatTextView2) {
        this.a = constraintLayout;
        this.b = appCompatTextView;
        this.c = view;
        this.d = appCompatTextView2;
    }

    public static C2244kf a(View view) {
        int i = 2131363024;
        AppCompatTextView appCompatTextViewA = H5.b.a(view, 2131363024);
        if (appCompatTextViewA != null) {
            i = 2131363264;
            View viewA = H5.b.a(view, 2131363264);
            if (viewA != null) {
                i = 2131367154;
                AppCompatTextView appCompatTextViewA2 = H5.b.a(view, 2131367154);
                if (appCompatTextViewA2 != null) {
                    return new C2244kf((ConstraintLayout) view, appCompatTextViewA, viewA, appCompatTextViewA2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
