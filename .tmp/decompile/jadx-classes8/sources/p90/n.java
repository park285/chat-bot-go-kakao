package p90;

import com.kakaopay.account.sdk.login.data.model.PayLoginTypeParseException;
import com.kakaopay.shared.error.exception.PayException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p90.m;

/* JADX INFO: compiled from: PayLoginType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "name", "Lp90/m;", "a", "(Ljava/lang/String;)Lp90/m;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class n {
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayException */
    public static final m a(String str) throws PayException {
        Intrinsics.j(str, "name");
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.i(upperCase, "toUpperCase(...)");
        m.e eVar = m.e.b;
        if (Intrinsics.e(upperCase, eVar.getName())) {
            return eVar;
        }
        m.c cVar = m.c.b;
        if (Intrinsics.e(upperCase, cVar.getName())) {
            return cVar;
        }
        m.d dVar = m.d.b;
        if (Intrinsics.e(upperCase, dVar.getName())) {
            return dVar;
        }
        m.a aVar = m.a.b;
        if (Intrinsics.e(upperCase, aVar.getName())) {
            return aVar;
        }
        m.f fVar = m.f.b;
        if (Intrinsics.e(upperCase, fVar.getName())) {
            return fVar;
        }
        m.b bVar = m.b.b;
        if (Intrinsics.e(upperCase, bVar.getName())) {
            return bVar;
        }
        throw new PayLoginTypeParseException();
    }
}
