package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.kakao.talk.imagekiller.RecyclingImageView;

/* JADX INFO: renamed from: es.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EmoticonViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2304o3 implements H5.a {
    public final View a;
    public final ViewStub b;
    public final RecyclingImageView c;

    public C2304o3(View view, ViewStub viewStub, RecyclingImageView recyclingImageView) {
        this.a = view;
        this.b = viewStub;
        this.c = recyclingImageView;
    }

    public static C2304o3 a(View view) {
        int i = 2131362070;
        ViewStub viewStub = (ViewStub) H5.b.a(view, 2131362070);
        if (viewStub != null) {
            i = 2131363442;
            RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131363442);
            if (recyclingImageViewA != null) {
                return new C2304o3(view, viewStub, recyclingImageViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2304o3 b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(2131559395, viewGroup);
        return a(viewGroup);
    }

    public View getRoot() {
        return this.a;
    }
}
