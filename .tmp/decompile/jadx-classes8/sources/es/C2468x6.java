package es;

import android.view.View;
import android.view.ViewStub;
import com.kakao.talk.activity.chatroom.FunctionalElementLayerLayout;

/* JADX INFO: renamed from: es.x6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunctionalElementLayer4LayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2468x6 implements H5.a {
    public final FunctionalElementLayerLayout a;
    public final ViewStub b;
    public final ViewStub c;
    public final ViewStub d;
    public final ViewStub e;
    public final ViewStub f;
    public final ViewStub g;

    public C2468x6(FunctionalElementLayerLayout functionalElementLayerLayout, ViewStub viewStub, ViewStub viewStub2, ViewStub viewStub3, ViewStub viewStub4, ViewStub viewStub5, ViewStub viewStub6) {
        this.a = functionalElementLayerLayout;
        this.b = viewStub;
        this.c = viewStub2;
        this.d = viewStub3;
        this.e = viewStub4;
        this.f = viewStub5;
        this.g = viewStub6;
    }

    public static C2468x6 a(View view) {
        int i = 2131362608;
        ViewStub viewStub = (ViewStub) H5.b.a(view, 2131362608);
        if (viewStub != null) {
            i = 2131365074;
            ViewStub viewStub2 = (ViewStub) H5.b.a(view, 2131365074);
            if (viewStub2 != null) {
                i = 2131366555;
                ViewStub viewStub3 = (ViewStub) H5.b.a(view, 2131366555);
                if (viewStub3 != null) {
                    i = 2131367770;
                    ViewStub viewStub4 = (ViewStub) H5.b.a(view, 2131367770);
                    if (viewStub4 != null) {
                        i = 2131367781;
                        ViewStub viewStub5 = (ViewStub) H5.b.a(view, 2131367781);
                        if (viewStub5 != null) {
                            i = 2131367783;
                            ViewStub viewStub6 = (ViewStub) H5.b.a(view, 2131367783);
                            if (viewStub6 != null) {
                                return new C2468x6((FunctionalElementLayerLayout) view, viewStub, viewStub2, viewStub3, viewStub4, viewStub5, viewStub6);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FunctionalElementLayerLayout getRoot() {
        return this.a;
    }
}
