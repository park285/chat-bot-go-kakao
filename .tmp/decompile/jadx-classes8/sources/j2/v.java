package j2;

import N1.X;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import j2.d;
import j2.h;
import j2.x;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: kr.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FontScalingExt.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lj2/v;", "Lj2/h;", "maxTextSizeDp", "a", "(JFLandroidx/compose/runtime/l;I)J", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class v {
    public static final long a(long j, float f, l lVar, int i) {
        if (o.L()) {
            o.U(-1362948417, i, -1, "com.kakao.talk.core.ui.compose.restrictedFontSize (FontScalingExt.kt:19)");
        }
        if (!x.g(j2.v.g(j), x.b.b())) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        d dVar = (d) lVar.F(X.e());
        if (h.f(dVar.n(j), f) > 0) {
            j = dVar.E(f);
        }
        if (o.L()) {
            o.T();
        }
        return j;
    }
}
