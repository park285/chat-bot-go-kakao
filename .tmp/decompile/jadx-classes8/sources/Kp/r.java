package Kp;

import Kp.o;
import com.kakao.talk.core.ServiceNotFoundException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ry0.C0718l;
import ry0.C1929e;
import ry0.InterfaceC1926b;

/* JADX INFO: compiled from: Service.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\u001a#\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006\"0\u0010\f\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"LKp/o$a;", "Ljava/lang/Class;", "serviceClass", "Lkotlin/Function0;", "", "e", "(LKp/o$a;Ljava/lang/Class;)Lkotlin/jvm/functions/Function0;", "", "a", "Ljava/util/Map;", "getSERVICE_CREATOR_MAP", "()Ljava/util/Map;", "SERVICE_CREATOR_MAP", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class r {
    public static final Map<Class<?>, Function0<Object>> a = w.p(new Pair[]{TuplesKt.a(C0718l.class, new Function0() { // from class: Kp.p
        public final Object invoke() {
            return r.c();
        }
    }), TuplesKt.a(InterfaceC1926b.class, new Function0() { // from class: Kp.q
        public final Object invoke() {
            return r.d();
        }
    })});

    public static final o c() {
        return new C0718l(c.b(b.a));
    }

    public static final Object d() {
        return C1929e.b;
    }

    public static final Function0<Object> e(o.Companion companion, Class<?> cls) {
        Intrinsics.j(companion, "<this>");
        Intrinsics.j(cls, "serviceClass");
        Function0<Object> function0 = a.get(cls);
        if (function0 != null) {
            return function0;
        }
        throw new ServiceNotFoundException(cls + " is not found");
    }
}
