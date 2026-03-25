package Xq;

import Xq.y2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Xq.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Etc.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\f¨\u0006\u0013"}, d2 = {"LXq/m1;", "", "Lc3/h;", "Lh3/f;", "dataStore", "<init>", "(Lc3/h;)V", "a", "Lc3/h;", "LZ40/a;", "", "d", "()LZ40/a;", "isVoiceCallAvailable", "c", "isSmsAvailable", "b", "isShowFriendNameSyncPage", "restoreDoneFlag", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1359m1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final c3.h<h3.f> dataStore;

    public C1359m1(c3.h<h3.f> hVar) {
        Intrinsics.j(hVar, "dataStore");
        this.dataStore = hVar;
    }

    public final Z40.a<Boolean> a() {
        return Z40.d.a(this.dataStore, y2.a.a.b4(), false);
    }

    public final Z40.a<Boolean> b() {
        return Z40.d.a(this.dataStore, y2.a.a.K4(), true);
    }

    public final Z40.a<Boolean> c() {
        return Z40.d.a(this.dataStore, y2.a.a.S(), true);
    }

    public final Z40.a<Boolean> d() {
        return Z40.d.a(this.dataStore, y2.a.a.T(), true);
    }
}
