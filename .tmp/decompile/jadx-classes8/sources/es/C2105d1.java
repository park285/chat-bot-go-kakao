package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatAddOpenchatMemberSelectedBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2105d1 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ThemeTextView c;
    public final We d;

    public C2105d1(ConstraintLayout constraintLayout, ImageView imageView, ThemeTextView themeTextView, We we) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = themeTextView;
        this.d = we;
    }

    public static C2105d1 a(View view) {
        int i = 2131364239;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364239);
        if (imageView != null) {
            i = 2131365411;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131365411);
            if (themeTextViewA != null) {
                i = 2131365929;
                View viewA = H5.b.a(view, 2131365929);
                if (viewA != null) {
                    return new C2105d1((ConstraintLayout) view, imageView, themeTextViewA, We.a(viewA));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2105d1 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558812, viewGroup, false);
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
