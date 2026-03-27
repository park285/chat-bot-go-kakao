package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.insets.ProtectionLayout;
import com.kakao.talk.widget.CommonCountButtonToolbar;

/* JADX INFO: renamed from: es.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatAddFriendsBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2069b1 implements H5.a {
    public final ProtectionLayout a;
    public final FrameLayout b;
    public final CommonCountButtonToolbar c;

    public C2069b1(ProtectionLayout protectionLayout, FrameLayout frameLayout, CommonCountButtonToolbar commonCountButtonToolbar) {
        this.a = protectionLayout;
        this.b = frameLayout;
        this.c = commonCountButtonToolbar;
    }

    public static C2069b1 a(View view) {
        int i = 2131361986;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131361986);
        if (frameLayout != null) {
            i = 2131367184;
            CommonCountButtonToolbar commonCountButtonToolbarA = H5.b.a(view, 2131367184);
            if (commonCountButtonToolbarA != null) {
                return new C2069b1((ProtectionLayout) view, frameLayout, commonCountButtonToolbarA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2069b1 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2069b1 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558807, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
