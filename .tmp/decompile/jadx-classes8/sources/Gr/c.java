package Gr;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TalkSchemeResolvers.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b#\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0007R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0007R$\u0010$\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010!\"\u0004\b\"\u0010#R$\u0010&\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010!\"\u0004\b%\u0010#R$\u0010(\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010!\"\u0004\b'\u0010#R$\u0010*\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\t\u0010!\"\u0004\b)\u0010#R$\u0010,\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010!\"\u0004\b+\u0010#R$\u0010.\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010!\"\u0004\b-\u0010#R$\u00100\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010!\"\u0004\b/\u0010#R$\u00102\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010!\"\u0004\b1\u0010#R$\u00104\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010!\"\u0004\b3\u0010#R$\u00106\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010!\"\u0004\b5\u0010#R$\u0010:\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b\u001e\u00109R*\u0010=\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00058F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\b<\u0010\u0003\u001a\u0004\b\u001c\u0010!\"\u0004\b;\u0010#¨\u0006>"}, d2 = {"LGr/c;", "", "<init>", "()V", "Ljava/util/concurrent/atomic/AtomicReference;", "LGr/b;", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "kakaoTalkReference", "c", "kakaoPlusReference", "d", "kakaoOpenReference", "e", "kakaoDrawerReference", "f", "kakaoSyncReference", "g", "kakaoPageReference", "h", "kakaoLinkReference", "i", "kakaoStoryReference", "j", "kakaoBotReference", "k", "kakaoMoimReference", "LGr/a;", "l", "etcReference", "m", "legacyKakaoReference", "value", "()LGr/b;", "w", "(LGr/b;)V", "kakaoTalk", "t", "kakaoPlus", "r", "kakaoOpen", "o", "kakaoDrawer", "v", "kakaoSync", "s", "kakaoPage", "p", "kakaoLink", "u", "kakaoStory", "q", "kakaoMoim", "n", "kakaoBot", "a", "()LGr/a;", "(LGr/a;)V", "etc", "x", "getLegacyKakao$annotations", "legacyKakao", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final AtomicReference<b> kakaoTalkReference = new AtomicReference<>();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final AtomicReference<b> kakaoPlusReference = new AtomicReference<>();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final AtomicReference<b> kakaoOpenReference = new AtomicReference<>();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final AtomicReference<b> kakaoDrawerReference = new AtomicReference<>();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final AtomicReference<b> kakaoSyncReference = new AtomicReference<>();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final AtomicReference<b> kakaoPageReference = new AtomicReference<>();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final AtomicReference<b> kakaoLinkReference = new AtomicReference<>();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final AtomicReference<b> kakaoStoryReference = new AtomicReference<>();

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final AtomicReference<b> kakaoBotReference = new AtomicReference<>();

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final AtomicReference<b> kakaoMoimReference = new AtomicReference<>();

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final AtomicReference<a> etcReference = new AtomicReference<>();

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final AtomicReference<b> legacyKakaoReference = new AtomicReference<>();
    public static final int n = 8;

    public final a a() {
        a aVar = etcReference.get();
        Intrinsics.i(aVar, "get(...)");
        return aVar;
    }

    public final b b() {
        b bVar = kakaoBotReference.get();
        Intrinsics.i(bVar, "get(...)");
        return bVar;
    }

    public final b c() {
        b bVar = kakaoDrawerReference.get();
        Intrinsics.i(bVar, "get(...)");
        return bVar;
    }

    public final b d() {
        b bVar = kakaoLinkReference.get();
        Intrinsics.i(bVar, "get(...)");
        return bVar;
    }

    public final b e() {
        b bVar = kakaoMoimReference.get();
        Intrinsics.i(bVar, "get(...)");
        return bVar;
    }

    public final b f() {
        b bVar = kakaoOpenReference.get();
        Intrinsics.i(bVar, "get(...)");
        return bVar;
    }

    public final b g() {
        b bVar = kakaoPageReference.get();
        Intrinsics.i(bVar, "get(...)");
        return bVar;
    }

    public final b h() {
        b bVar = kakaoPlusReference.get();
        Intrinsics.i(bVar, "get(...)");
        return bVar;
    }

    public final b i() {
        b bVar = kakaoStoryReference.get();
        Intrinsics.i(bVar, "get(...)");
        return bVar;
    }

    public final b j() {
        b bVar = kakaoSyncReference.get();
        Intrinsics.i(bVar, "get(...)");
        return bVar;
    }

    public final b k() {
        b bVar = kakaoTalkReference.get();
        Intrinsics.i(bVar, "get(...)");
        return bVar;
    }

    public final b l() {
        b bVar = legacyKakaoReference.get();
        Intrinsics.i(bVar, "get(...)");
        return bVar;
    }

    public final void m(a aVar) {
        Intrinsics.j(aVar, "value");
        etcReference.set(aVar);
    }

    public final void n(b bVar) {
        Intrinsics.j(bVar, "value");
        kakaoBotReference.set(bVar);
    }

    public final void o(b bVar) {
        Intrinsics.j(bVar, "value");
        kakaoDrawerReference.set(bVar);
    }

    public final void p(b bVar) {
        Intrinsics.j(bVar, "value");
        kakaoLinkReference.set(bVar);
    }

    public final void q(b bVar) {
        Intrinsics.j(bVar, "value");
        kakaoMoimReference.set(bVar);
    }

    public final void r(b bVar) {
        Intrinsics.j(bVar, "value");
        kakaoOpenReference.set(bVar);
    }

    public final void s(b bVar) {
        Intrinsics.j(bVar, "value");
        kakaoPageReference.set(bVar);
    }

    public final void t(b bVar) {
        Intrinsics.j(bVar, "value");
        kakaoPlusReference.set(bVar);
    }

    public final void u(b bVar) {
        Intrinsics.j(bVar, "value");
        kakaoStoryReference.set(bVar);
    }

    public final void v(b bVar) {
        Intrinsics.j(bVar, "value");
        kakaoSyncReference.set(bVar);
    }

    public final void w(b bVar) {
        Intrinsics.j(bVar, "value");
        kakaoTalkReference.set(bVar);
    }

    public final void x(b bVar) {
        Intrinsics.j(bVar, "value");
        legacyKakaoReference.set(bVar);
    }
}
