package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.widget.ListenableEditText;

/* JADX INFO: compiled from: TextStickerEditorViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Og implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final ComposeView c;
    public final AppCompatEditText d;
    public final Space e;
    public final LinearLayout f;
    public final TextView g;
    public final ListenableEditText h;
    public final FrameLayout i;
    public final FrameLayout j;

    public Og(ConstraintLayout constraintLayout, TextView textView, ComposeView composeView, AppCompatEditText appCompatEditText, Space space, LinearLayout linearLayout, TextView textView2, ListenableEditText listenableEditText, FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = composeView;
        this.d = appCompatEditText;
        this.e = space;
        this.f = linearLayout;
        this.g = textView2;
        this.h = listenableEditText;
        this.i = frameLayout;
        this.j = frameLayout2;
    }

    public static Og a(View view) {
        int i = 2131362570;
        TextView textView = (TextView) H5.b.a(view, 2131362570);
        if (textView != null) {
            i = 2131362883;
            ComposeView composeViewA = H5.b.a(view, 2131362883);
            if (composeViewA != null) {
                i = 2131363610;
                AppCompatEditText appCompatEditTextA = H5.b.a(view, 2131363610);
                if (appCompatEditTextA != null) {
                    i = 2131364628;
                    Space space = (Space) H5.b.a(view, 2131364628);
                    if (space != null) {
                        i = 2131364629;
                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364629);
                        if (linearLayout != null) {
                            i = 2131365609;
                            TextView textView2 = (TextView) H5.b.a(view, 2131365609);
                            if (textView2 != null) {
                                i = 2131367024;
                                ListenableEditText listenableEditTextA = H5.b.a(view, 2131367024);
                                if (listenableEditTextA != null) {
                                    i = 2131367025;
                                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131367025);
                                    if (frameLayout != null) {
                                        i = 2131367227;
                                        FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131367227);
                                        if (frameLayout2 != null) {
                                            return new Og((ConstraintLayout) view, textView, composeViewA, appCompatEditTextA, space, linearLayout, textView2, listenableEditTextA, frameLayout, frameLayout2);
                                        }
                                    }
                                }
                            }
                        }
                    }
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
