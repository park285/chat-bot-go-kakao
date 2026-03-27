package h3;

import androidx.compose.runtime.j1;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.ui.c;
import androidx.compose.ui.d;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import uy0.g;

/* JADX INFO: renamed from: or.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdDebugOverlay.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/d;", "", "enabled", "a", "(Landroidx/compose/ui/d;Z)Landroidx/compose/ui/d;", "b", "(Landroidx/compose/runtime/l;I)Z", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3036b {

    /* JADX INFO: renamed from: or.b$a */
    /* JADX INFO: compiled from: TdDebugOverlay.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Function3<d, l, Integer, d> {
        public final /* synthetic */ boolean C;

        public a(boolean z) {
            this.C = z;
        }

        public final d a(d dVar, l lVar, int i) {
            Intrinsics.j(dVar, "$this$composed");
            lVar.s(-218215177);
            if (o.L()) {
                o.U(-218215177, i, -1, "com.kakao.talk.core.ui.debug.debugTintOverlay.<anonymous> (TdDebugOverlay.kt:98)");
            }
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return dVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((d) obj, (l) obj2, ((Number) obj3).intValue());
        }
    }

    public static final d a(d dVar, boolean z) {
        Intrinsics.j(dVar, "<this>");
        return c.c(dVar, (Function1) null, new a(z), 1, (Object) null);
    }

    public static final boolean b(l lVar, int i) {
        lVar.s(-1988234755);
        if (o.L()) {
            o.U(-1988234755, i, -1, "com.kakao.talk.core.ui.debug.rememberDebugTintOverlayEnabled (TdDebugOverlay.kt:114)");
        }
        lVar.s(-2094874375);
        Object objN = lVar.N();
        if (objN == l.a.a()) {
            objN = C3037c.d(d.a.b());
            lVar.H(objN);
        }
        lVar.p();
        boolean zBooleanValue = ((Boolean) j1.a((g) objN, Boolean.FALSE, (CoroutineContext) null, lVar, 48, 2).getValue()).booleanValue();
        if (o.L()) {
            o.T();
        }
        lVar.p();
        return zBooleanValue;
    }
}
