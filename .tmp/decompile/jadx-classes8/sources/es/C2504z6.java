package es;

import android.view.View;
import android.view.ViewStub;
import com.kakao.talk.activity.chatroom.FunctionalElementLayerLayout;

/* JADX INFO: renamed from: es.z6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunctionalElementLayer6LayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2504z6 implements H5.a {
    public final FunctionalElementLayerLayout a;
    public final ViewStub b;
    public final ViewStub c;

    public C2504z6(FunctionalElementLayerLayout functionalElementLayerLayout, ViewStub viewStub, ViewStub viewStub2) {
        this.a = functionalElementLayerLayout;
        this.b = viewStub;
        this.c = viewStub2;
    }

    public static C2504z6 a(View view) {
        int i = 2131364894;
        ViewStub viewStub = (ViewStub) H5.b.a(view, 2131364894);
        if (viewStub != null) {
            i = 2131364926;
            ViewStub viewStub2 = (ViewStub) H5.b.a(view, 2131364926);
            if (viewStub2 != null) {
                return new C2504z6((FunctionalElementLayerLayout) view, viewStub, viewStub2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FunctionalElementLayerLayout getRoot() {
        return this.a;
    }
}
