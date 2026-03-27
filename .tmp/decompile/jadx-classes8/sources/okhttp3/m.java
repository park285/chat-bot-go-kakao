package okhttp3;

import Kz0.g;
import Ry0.b;
import Ry0.e;
import Ry0.w;
import com.kakao.talk.core.net.okhttp.model.Status;
import iy0.s;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.j;

/* JADX INFO: renamed from: Jq.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ResponseBody.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lokhttp3/m;", "Lcom/kakao/talk/core/net/okhttp/model/Status;", "c", "(Lokhttp3/m;)Lcom/kakao/talk/core/net/okhttp/model/Status;", "LRy0/b;", "a", "LRy0/b;", "getJson$annotations", "()V", "json", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class m {
    public static final b a = w.b((b) null, new Function1() { // from class: Jq.c
        public final Object invoke(Object obj) {
            return m.b((e) obj);
        }
    }, 1, (Object) null);

    public static final Unit b(e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.j(true);
        eVar.i(false);
        return Unit.a;
    }

    public static final Status c(okhttp3.m mVar) {
        Intrinsics.j(mVar, "<this>");
        j jVarH = mVar.h();
        if (jVarH == null) {
            return null;
        }
        if (s.J(jVarH.h(), "json", true) || s.J(jVarH.i(), "json", true)) {
            try {
                Charset charsetC = jVarH.c(Charset.defaultCharset());
                if (charsetC == null) {
                    return null;
                }
                g gVarN = mVar.n();
                if (gVarN.getBuffer().size() == 0 && gVarN.request(Long.MAX_VALUE)) {
                    return null;
                }
                Kz0.e eVarE = gVarN.getBuffer().e();
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(eVarE.L(), charsetC);
                    try {
                        b bVar = a;
                        String strD = TextStreamsKt.d(inputStreamReader);
                        bVar.a();
                        Status status = (Status) bVar.c(Status.INSTANCE.serializer(), strD);
                        CloseableKt.a(inputStreamReader, (Throwable) null);
                        CloseableKt.a(eVarE, (Throwable) null);
                        return status;
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
