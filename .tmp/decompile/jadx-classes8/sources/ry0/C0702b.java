package ry0;

import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.d;
import retrofit2.e;

/* JADX INFO: renamed from: Gq.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiCallAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"LGq/b;", "Lretrofit2/e;", "Ljava/lang/reflect/Type;", "Lretrofit2/d;", "LGq/d;", "responseType", "<init>", "(Ljava/lang/reflect/Type;)V", "a", "()Ljava/lang/reflect/Type;", "call", "c", "(Lretrofit2/d;)Lretrofit2/d;", "Ljava/lang/reflect/Type;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0702b implements e<Type, d<InterfaceC0704d<? extends Type>>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Type responseType;

    public C0702b(Type type) {
        Intrinsics.j(type, "responseType");
        this.responseType = type;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public Type getResponseType() {
        return this.responseType;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public d<InterfaceC0704d<Type>> b(d<Type> call) {
        Intrinsics.j(call, "call");
        return new C0701a(call);
    }
}
