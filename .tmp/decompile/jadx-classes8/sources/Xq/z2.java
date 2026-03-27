package Xq;

import Xq.y2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Wearable.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0012¨\u0006\u0014"}, d2 = {"LXq/z2;", "", "Lc3/h;", "Lh3/f;", "dataStore", "<init>", "(Lc3/h;)V", "a", "Lc3/h;", "LZ40/a;", "", "c", "()LZ40/a;", "isWearOSAvailable", "b", "isWearNotiOptimized", "LZ40/b;", "", "()LZ40/b;", "wearReplyPreset", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final c3.h<h3.f> dataStore;

    public z2(c3.h<h3.f> hVar) {
        Intrinsics.j(hVar, "dataStore");
        this.dataStore = hVar;
    }

    public final Z40.b<String> a() {
        return Z40.c.a(this.dataStore, y2.a.a.C5());
    }

    public final Z40.a<Boolean> b() {
        return Z40.d.a(this.dataStore, y2.a.a.A5(), true);
    }

    public final Z40.a<Boolean> c() {
        return Z40.d.a(this.dataStore, y2.a.a.B5(), false);
    }
}
