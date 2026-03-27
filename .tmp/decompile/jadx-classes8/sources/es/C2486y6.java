package es;

import android.view.View;
import android.view.ViewStub;
import com.kakao.talk.activity.chatroom.FunctionalElementLayerLayout;

/* JADX INFO: renamed from: es.y6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunctionalElementLayer5LayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2486y6 implements H5.a {
    public final FunctionalElementLayerLayout a;
    public final ViewStub b;
    public final ViewStub c;
    public final ViewStub d;

    public C2486y6(FunctionalElementLayerLayout functionalElementLayerLayout, ViewStub viewStub, ViewStub viewStub2, ViewStub viewStub3) {
        this.a = functionalElementLayerLayout;
        this.b = viewStub;
        this.c = viewStub2;
        this.d = viewStub3;
    }

    public static C2486y6 a(View view) {
        int i = 2131365849;
        ViewStub viewStub = (ViewStub) H5.b.a(view, 2131365849);
        if (viewStub != null) {
            i = 2131365899;
            ViewStub viewStub2 = (ViewStub) H5.b.a(view, 2131365899);
            if (viewStub2 != null) {
                i = 2131366676;
                ViewStub viewStub3 = (ViewStub) H5.b.a(view, 2131366676);
                if (viewStub3 != null) {
                    return new C2486y6((FunctionalElementLayerLayout) view, viewStub, viewStub2, viewStub3);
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
