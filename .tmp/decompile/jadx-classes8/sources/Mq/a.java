package Mq;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.full.KClasses;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: compiled from: BetaTokenInterceptor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0001\u0018\u0000 \r2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"LMq/a;", "Lokhttp3/Interceptor;", "<init>", "()V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "", "a", "Ljava/lang/Object;", "instance", "b", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a implements Interceptor {
    public static final int c = 8;
    public static final Class<?> d;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Object instance;

    static {
        Class<?> cls = null;
        INSTANCE = new Companion(cls);
        try {
            cls = Class.forName("com.kakao.talk.net.okhttp.interceptor.BetaTokenInterceptorImpl");
        } catch (Throwable unused) {
        }
        d = cls;
    }

    public a() {
        KClass kClassE;
        Class<?> cls = d;
        this.instance = (cls == null || (kClassE = JvmClassMappingKt.e(cls)) == null) ? null : KClasses.a(kClassE);
    }

    public Response intercept(Interceptor.Chain chain) throws Throwable {
        Method[] declaredMethods;
        Intrinsics.j(chain, "chain");
        Class<?> cls = d;
        Method method = null;
        if (cls != null && (declaredMethods = cls.getDeclaredMethods()) != null) {
            int length = declaredMethods.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Method method2 = declaredMethods[i];
                if (Intrinsics.e(method2.getName(), "intercept")) {
                    method = method2;
                    break;
                }
                i++;
            }
        }
        if (method == null) {
            return chain.proceed(chain.request());
        }
        try {
            Object objInvoke = method.invoke(this.instance, chain);
            Intrinsics.h(objInvoke, "null cannot be cast to non-null type okhttp3.Response");
            return (Response) objInvoke;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw new IOException(e);
            }
            throw cause;
        }
    }
}
