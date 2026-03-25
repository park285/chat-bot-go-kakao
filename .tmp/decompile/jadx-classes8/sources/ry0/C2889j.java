package ry0;

import Yv0.c;
import c3.h;
import h3.f;
import mx0.a;

/* JADX INFO: renamed from: k90.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PayAccountPreferenceStorageV2Impl_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2889j implements c<C2888i> {
    public final a<h<f>> a;
    public final a<s90.a> b;

    public C2889j(a<h<f>> aVar, a<s90.a> aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public static C2889j a(a<h<f>> aVar, a<s90.a> aVar2) {
        return new C2889j(aVar, aVar2);
    }

    public static C2888i c(h<f> hVar, s90.a aVar) {
        return new C2888i(hVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2888i get() {
        return c((h) this.a.get(), (s90.a) this.b.get());
    }
}
