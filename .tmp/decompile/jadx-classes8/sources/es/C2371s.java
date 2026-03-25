package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.kakao.talk.core.ui.widget.TdCircleProgressIndicator;
import com.kakao.talk.theme.widget.ThemeImageView;

/* JADX INFO: renamed from: es.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityIntentfilterBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2371s implements H5.a {
    public final CoordinatorLayout a;
    public final ThemeImageView b;
    public final LinearLayout c;
    public final TextView d;
    public final TdCircleProgressIndicator e;
    public final ThemeImageView f;

    public C2371s(CoordinatorLayout coordinatorLayout, ThemeImageView themeImageView, LinearLayout linearLayout, TextView textView, TdCircleProgressIndicator tdCircleProgressIndicator, ThemeImageView themeImageView2) {
        this.a = coordinatorLayout;
        this.b = themeImageView;
        this.c = linearLayout;
        this.d = textView;
        this.e = tdCircleProgressIndicator;
        this.f = themeImageView2;
    }

    public static C2371s a(View view) {
        int i = 2131362200;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131362200);
        if (themeImageViewA != null) {
            i = 2131362974;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362974);
            if (linearLayout != null) {
                i = 2131366033;
                TextView textView = (TextView) H5.b.a(view, 2131366033);
                if (textView != null) {
                    i = 2131366049;
                    TdCircleProgressIndicator tdCircleProgressIndicator = (TdCircleProgressIndicator) H5.b.a(view, 2131366049);
                    if (tdCircleProgressIndicator != null) {
                        i = 2131366684;
                        ThemeImageView themeImageViewA2 = H5.b.a(view, 2131366684);
                        if (themeImageViewA2 != null) {
                            return new C2371s((CoordinatorLayout) view, themeImageViewA, linearLayout, textView, tdCircleProgressIndicator, themeImageViewA2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2371s c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2371s d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558464, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.a;
    }
}
