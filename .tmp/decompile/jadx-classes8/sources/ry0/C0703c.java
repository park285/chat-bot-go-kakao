package ry0;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;
import retrofit2.d;
import retrofit2.e;

/* JADX INFO: renamed from: Gq.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiCallAdapterFactory.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\f\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LGq/c;", "Lretrofit2/e$a;", "<init>", "()V", "Ljava/lang/reflect/Type;", "returnType", "", "", "annotations", "Lretrofit2/Retrofit;", "retrofit", "Lretrofit2/e;", "a", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/e;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0703c extends e.a {
    public e<?, ?> a(Type returnType, Annotation[] annotations, Retrofit retrofit) {
        Intrinsics.j(returnType, "returnType");
        Intrinsics.j(annotations, "annotations");
        Intrinsics.j(retrofit, "retrofit");
        if (!Intrinsics.e(e.a.c(returnType), d.class)) {
            return null;
        }
        Type typeB = e.a.b(0, (ParameterizedType) returnType);
        if (!Intrinsics.e(e.a.c(typeB), InterfaceC0704d.class)) {
            return null;
        }
        Intrinsics.h(typeB, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        Type typeB2 = e.a.b(0, (ParameterizedType) typeB);
        Intrinsics.g(typeB2);
        return new C0702b(typeB2);
    }
}
