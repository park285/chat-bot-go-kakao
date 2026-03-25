package ry0;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: Xp.B, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocoPing.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\"$\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\"\u0015\u0010\t\u001a\u00020\u0001*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Ljava/util/concurrent/atomic/AtomicReference;", "LXp/A;", "Landroidx/lifecycle/AtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "locoPing", "LXp/d;", "b", "(LXp/d;)LXp/A;", "ping", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1282B {
    public static final AtomicReference<C1280A> a = new AtomicReference<>();

    public static final C1280A b(C1298d c1298d) {
        Intrinsics.j(c1298d, "<this>");
        C1280A c1280a = a.get();
        if (c1280a != null) {
            return c1280a;
        }
        throw new IllegalStateException("ping can't be null");
    }
}
