package ry0;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.C1560c;

/* JADX INFO: renamed from: Zq.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrashReporter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroid/content/Context;", "LZq/c$c$a;", "key", "LZq/c$c;", "reporter", "", "userId", "", "a", "(Landroid/content/Context;LZq/c$c$a;LZq/c$c;J)V", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C1567g {
    public static final void a(Context context, C1560c.AbstractC0200c.a aVar, C1560c.AbstractC0200c abstractC0200c, long j) {
        Intrinsics.j(context, "<this>");
        Intrinsics.j(aVar, "key");
        Intrinsics.j(abstractC0200c, "reporter");
        C1560c.a.h(aVar, abstractC0200c);
        abstractC0200c.b(context, j);
    }

    public static /* synthetic */ void b(Context context, C1560c.AbstractC0200c.a aVar, C1560c.AbstractC0200c abstractC0200c, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 0;
        }
        a(context, aVar, abstractC0200c, j);
    }
}
