package xn;

import Oy0.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: SafeUniversalPrimitiveSerializer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lxn/f;", "Lxn/c;", "", "<init>", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f extends c<Boolean> {
    public static final f e = new f();

    public f() {
        super(e.a.a, new Function1() { // from class: xn.d
            public final Object invoke(Object obj) {
                return f.d((String) obj);
            }
        }, new Function2() { // from class: xn.e
            public final Object invoke(Object obj, Object obj2) {
                return f.e((Encoder) obj, ((Boolean) obj2).booleanValue());
            }
        });
    }

    public static final Boolean d(String str) {
        Intrinsics.j(str, "it");
        return StringsKt__StringsKt.J1(str);
    }

    public static final Unit e(Encoder encoder, boolean z) {
        Intrinsics.j(encoder, "encoder");
        encoder.j(z);
        return Unit.a;
    }
}
