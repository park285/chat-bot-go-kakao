package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.moretab.ui.MoreTabAdjustableThemeTextView;

/* JADX INFO: renamed from: es.ua, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabServiceShortcutItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2418ua implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ImageView c;
    public final TextView d;
    public final MoreTabAdjustableThemeTextView e;

    public C2418ua(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = textView;
        this.e = moreTabAdjustableThemeTextView;
    }

    public static C2418ua a(View view) {
        int i = 2131364539;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364539);
        if (imageView != null) {
            i = 2131364554;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131364554);
            if (imageView2 != null) {
                i = 2131367313;
                TextView textView = (TextView) H5.b.a(view, 2131367313);
                if (textView != null) {
                    i = 2131367504;
                    MoreTabAdjustableThemeTextView moreTabAdjustableThemeTextViewA = H5.b.a(view, 2131367504);
                    if (moreTabAdjustableThemeTextViewA != null) {
                        return new C2418ua((ConstraintLayout) view, imageView, imageView2, textView, moreTabAdjustableThemeTextViewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2418ua c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560465, viewGroup, false);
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
