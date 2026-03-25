package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: renamed from: es.ce, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileBirthdayBottomSheetLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2100ce implements H5.a {
    public final ConstraintLayout a;
    public final TdSquareButton b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;

    public C2100ce(ConstraintLayout constraintLayout, TdSquareButton tdSquareButton, ImageView imageView, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = tdSquareButton;
        this.c = imageView;
        this.d = textView;
        this.e = textView2;
    }

    public static C2100ce a(View view) {
        int i = 2131362349;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362349);
        if (tdSquareButton != null) {
            i = 2131364230;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364230);
            if (imageView != null) {
                i = 2131365277;
                TextView textView = (TextView) H5.b.a(view, 2131365277);
                if (textView != null) {
                    i = 2131367154;
                    TextView textView2 = (TextView) H5.b.a(view, 2131367154);
                    if (textView2 != null) {
                        return new C2100ce((ConstraintLayout) view, tdSquareButton, imageView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2100ce c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2100ce d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560837, viewGroup, false);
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
