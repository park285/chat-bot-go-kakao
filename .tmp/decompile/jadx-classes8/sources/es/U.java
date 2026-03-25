package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;
import com.kakao.talk.web.EasyWebLayout;

/* JADX INFO: compiled from: ActivityTalkWebBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class U implements H5.a {
    public final ProtectionLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final F8 e;
    public final ViewStub f;
    public final EasyWebLayout g;
    public final ConstraintLayout h;
    public final FrameLayout i;
    public final ProtectionLayout j;

    public U(ProtectionLayout protectionLayout, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, F8 f8, ViewStub viewStub, EasyWebLayout easyWebLayout, ConstraintLayout constraintLayout, FrameLayout frameLayout4, ProtectionLayout protectionLayout2) {
        this.a = protectionLayout;
        this.b = frameLayout;
        this.c = frameLayout2;
        this.d = frameLayout3;
        this.e = f8;
        this.f = viewStub;
        this.g = easyWebLayout;
        this.h = constraintLayout;
        this.i = frameLayout4;
        this.j = protectionLayout2;
    }

    public static U a(View view) {
        int i = 2131362062;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362062);
        if (frameLayout != null) {
            i = 2131362063;
            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131362063);
            if (frameLayout2 != null) {
                i = 2131362064;
                FrameLayout frameLayout3 = (FrameLayout) H5.b.a(view, 2131362064);
                if (frameLayout3 != null) {
                    i = 2131362965;
                    View viewA = H5.b.a(view, 2131362965);
                    if (viewA != null) {
                        F8 f8A = F8.a(viewA);
                        i = 2131363163;
                        ViewStub viewStub = (ViewStub) H5.b.a(view, 2131363163);
                        if (viewStub != null) {
                            i = 2131363341;
                            EasyWebLayout easyWebLayoutA = H5.b.a(view, 2131363341);
                            if (easyWebLayoutA != null) {
                                i = 2131363343;
                                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131363343);
                                if (constraintLayoutA != null) {
                                    i = 2131365875;
                                    FrameLayout frameLayout4 = (FrameLayout) H5.b.a(view, 2131365875);
                                    if (frameLayout4 != null) {
                                        ProtectionLayout protectionLayout = (ProtectionLayout) view;
                                        return new U(protectionLayout, frameLayout, frameLayout2, frameLayout3, f8A, viewStub, easyWebLayoutA, constraintLayoutA, frameLayout4, protectionLayout);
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

    public static U c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static U d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558502, viewGroup, false);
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
