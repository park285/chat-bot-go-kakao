package ry0;

import R1.i;
import U0.l1;
import a1.G;
import a2.E;
import a2.p;
import a2.z;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.l;
import androidx.compose.foundation.layout.s;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.o;
import androidx.compose.ui.d;
import bg0.q;
import dg0.c0;
import g2.j;
import g2.k;
import j1.c;
import j2.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C0761g;

/* JADX INFO: renamed from: Q80.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiKakaoTalkGuideBottomSheet.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class C0943b {
    public static final C0943b a = new C0943b();
    public static Function3<l, androidx.compose.runtime.l, Integer, Unit> b = c.c(2041126681, false, a.C);
    public static Function3<s, androidx.compose.runtime.l, Integer, Unit> c = c.c(-317444990, false, C0123b.C);

    /* JADX INFO: renamed from: Q80.b$a */
    /* JADX INFO: compiled from: SameCiKakaoTalkGuideBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Function3<l, androidx.compose.runtime.l, Integer, Unit> {
        public static final a C = new a();

        public final void a(l lVar, androidx.compose.runtime.l lVar2, int i) {
            Intrinsics.j(lVar, "$this$FitRow2");
            if ((i & 17) == 16 && lVar2.c()) {
                lVar2.m();
                return;
            }
            if (o.L()) {
                o.U(2041126681, i, -1, "com.kakaopay.account.sameci.presentation.another.account.ComposableSingletons$SameCiKakaoTalkGuideBottomSheetKt.lambda-1.<anonymous> (SameCiKakaoTalkGuideBottomSheet.kt:66)");
            }
            G.a(c0.a(dg0.a.a), (String) null, y0.s(i0.m(d.z0, 0.0f, h.g(4), 0.0f, 0.0f, 13, (Object) null), h.g(24)), q.a.a(lVar2, q.b).d(), lVar2, 432, 0);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((l) obj, (androidx.compose.runtime.l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: Q80.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SameCiKakaoTalkGuideBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0123b implements Function3<s, androidx.compose.runtime.l, Integer, Unit> {
        public static final C0123b C = new C0123b();

        public final void a(s sVar, androidx.compose.runtime.l lVar, int i) {
            Intrinsics.j(sVar, "$this$FitRow2");
            if ((i & 17) == 16 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-317444990, i, -1, "com.kakaopay.account.sameci.presentation.another.account.ComposableSingletons$SameCiKakaoTalkGuideBottomSheetKt.lambda-2.<anonymous> (SameCiKakaoTalkGuideBottomSheet.kt:76)");
            }
            String strA = i.a(C0761g.I0, lVar, 0);
            q qVar = q.a;
            int i2 = q.b;
            l1.b(strA, (d) null, qVar.a(lVar, i2).m(), 0L, (z) null, (E) null, (p) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVar, i2).d(), lVar, 0, 0, 65530);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((s) obj, (androidx.compose.runtime.l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    public final Function3<l, androidx.compose.runtime.l, Integer, Unit> a() {
        return b;
    }

    public final Function3<s, androidx.compose.runtime.l, Integer, Unit> b() {
        return c;
    }
}
