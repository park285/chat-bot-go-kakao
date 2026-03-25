package Xq;

import Xq.y2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Xq.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OpenLink.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\t8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0011R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0011¨\u0006\u001f"}, d2 = {"LXq/r1;", "", "Lc3/h;", "Lh3/f;", "dataStore", "<init>", "(Lc3/h;)V", "a", "Lc3/h;", "LZ40/b;", "", "e", "()LZ40/b;", "openLinkMoreSettings", "LZ40/a;", "", "c", "()LZ40/a;", "lastLinkToken", "", "g", "isOpenChatMentionNotificationEnabled", "h", "isTimeChatNoiseFeedCleanFinished", "b", "greetingRevision", "f", "topFocusInterval", "d", "messageDeleteTime", "contentExpireTime", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1373r1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final c3.h<h3.f> dataStore;

    public C1373r1(c3.h<h3.f> hVar) {
        Intrinsics.j(hVar, "dataStore");
        this.dataStore = hVar;
    }

    public final Z40.a<Integer> a() {
        return Z40.d.h(this.dataStore, y2.a.a.X(), 7776000);
    }

    public final Z40.a<Integer> b() {
        return Z40.d.h(this.dataStore, y2.a.a.u3(), 0);
    }

    public final Z40.a<Integer> c() {
        return Z40.d.h(this.dataStore, y2.a.a.y3(), 0);
    }

    public final Z40.a<Integer> d() {
        return Z40.d.h(this.dataStore, y2.a.a.S2(), 129600);
    }

    public final Z40.b<String> e() {
        return Z40.c.a(this.dataStore, y2.a.a.t3());
    }

    public final Z40.a<Integer> f() {
        return Z40.d.h(this.dataStore, y2.a.a.w3(), 60);
    }

    public final Z40.b<Boolean> g() {
        return Z40.d.b(this.dataStore, y2.a.a.v3());
    }

    public final Z40.a<Boolean> h() {
        return Z40.d.a(this.dataStore, y2.a.a.m6(), true);
    }
}
