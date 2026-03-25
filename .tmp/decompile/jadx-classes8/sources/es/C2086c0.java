package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AddChatFriendItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2086c0 implements H5.a {
    public final ThemeConstraintLayout a;
    public final ImageView b;
    public final ThemeImageView c;
    public final ThemeConstraintLayout d;
    public final ThemeTextView e;

    public C2086c0(ThemeConstraintLayout themeConstraintLayout, ImageView imageView, ThemeImageView themeImageView, ThemeConstraintLayout themeConstraintLayout2, ThemeTextView themeTextView) {
        this.a = themeConstraintLayout;
        this.b = imageView;
        this.c = themeImageView;
        this.d = themeConstraintLayout2;
        this.e = themeTextView;
    }

    public static C2086c0 a(View view) {
        int i = 2131362199;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362199);
        if (imageView != null) {
            i = 2131363661;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131363661);
            if (themeImageViewA != null) {
                ThemeConstraintLayout themeConstraintLayout = (ThemeConstraintLayout) view;
                i = 2131363664;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131363664);
                if (themeTextViewA != null) {
                    return new C2086c0(themeConstraintLayout, imageView, themeImageViewA, themeConstraintLayout, themeTextViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2086c0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558510, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
