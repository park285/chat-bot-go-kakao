package ry0;

import Kw0.u;
import Mq.f;
import Ry0.e;
import Ry0.w;
import VB0.g;
import YB0.k;
import android.net.Uri;
import iy0.s;
import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.X509TrustManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.full.KClasses;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.j;
import retrofit2.Retrofit;
import retrofit2.h;
import v0.y;

/* JADX INFO: renamed from: Gq.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiService.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003F0+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\t\u001a\u00028\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b\t\u0010\bJ-\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u0014*\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0014*\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\u00020\n\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\f\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\u001a*\u00020\fH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u000e2\u0006\u0010\u0006\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\u000eH\u0002¢\u0006\u0004\b&\u0010'J)\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b(\u0010)R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R#\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0/0.8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R/\u00107\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f050/0.8\u0006¢\u0006\f\n\u0004\b\u0016\u00101\u001a\u0004\b6\u00103R#\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080/0.8\u0006¢\u0006\f\n\u0004\b\u0018\u00101\u001a\u0004\b9\u00103R#\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0/0.8\u0006¢\u0006\f\n\u0004\b\u001e\u00101\u001a\u0004\b<\u00103R#\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u000e0.8\u0006¢\u0006\f\n\u0004\b\u001c\u00101\u001a\u0004\b>\u00103R!\u0010E\u001a\u00020@8FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b(\u0010A\u0012\u0004\bD\u0010\u0003\u001a\u0004\bB\u0010C¨\u0006G"}, d2 = {"LGq/i;", "", "<init>", "()V", "T", "Ljava/lang/Class;", "service", "i", "(Ljava/lang/Class;)Ljava/lang/Object;", "j", "Lokhttp3/OkHttpClient;", "client", "", "baseUrl", "", "Lretrofit2/h$a;", "converterFactory", "Lretrofit2/Retrofit;", "w", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/util/List;)Lretrofit2/Retrofit;", "Lretrofit2/Retrofit$Builder;", "factory", "d", "(Lretrofit2/Retrofit$Builder;Ljava/util/List;)Lretrofit2/Retrofit$Builder;", "e", "(Lretrofit2/Retrofit$Builder;)Lretrofit2/Retrofit$Builder;", "", "isKakaoHost", "g", "(Ljava/lang/Class;Z)Lokhttp3/OkHttpClient;", "f", "(Ljava/lang/Class;)Ljava/lang/String;", "t", "(Ljava/lang/String;)Z", "LGq/i$c;", "Lokhttp3/Interceptor;", "k", "(LGq/i$c;)Ljava/util/List;", "m", "()Ljava/util/List;", "h", "(Ljava/lang/Class;)Ljava/util/List;", "Lv0/y;", "b", "Lv0/y;", "serviceCache", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlin/Function0;", "c", "Ljava/util/concurrent/atomic/AtomicReference;", "p", "()Ljava/util/concurrent/atomic/AtomicReference;", "authorized", "", "n", "authHeader", "Luz0/a;", "o", "authenticator", "LKw0/u;", "s", "rxScheduler", "r", "okhttpDebugInterceptors", "LRy0/b;", "Lkotlin/Lazy;", "q", "()LRy0/b;", "getJson$annotations", "json", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0709i {
    public static final C0709i a = new C0709i();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final y<String, Object> serviceCache = new y<>(20);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final AtomicReference<Function0<Boolean>> authorized = new AtomicReference<>();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final AtomicReference<Function0<Map<String, String>>> authHeader = new AtomicReference<>();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final AtomicReference<Function0<uz0.a>> authenticator = new AtomicReference<>();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final AtomicReference<Function0<u>> rxScheduler = new AtomicReference<>();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final AtomicReference<List<Interceptor>> okhttpDebugInterceptors = new AtomicReference<>();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Lazy json = LazyKt__LazyJVMKt.b(new Function0() { // from class: Gq.f
        public final Object invoke() {
            return C0709i.u();
        }
    });
    public static final int i = 8;

    /* JADX INFO: renamed from: Gq.i$a */
    /* JADX INFO: compiled from: ApiService.kt */
    @Target({ElementType.FIELD})
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LGq/i$a;", "", "<init>", "()V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @kotlin.annotation.Target
    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
    }

    /* JADX INFO: renamed from: Gq.i$b */
    /* JADX INFO: compiled from: ApiService.kt */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0007¨\u0006\b"}, d2 = {"LGq/i$b;", "", "Lkotlin/reflect/KClass;", "LJq/b;", "okHttpClient", "<init>", "(Lkotlin/reflect/KClass;)V", "()Ljava/lang/Class;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @kotlin.annotation.Target
    @Retention(RetentionPolicy.RUNTIME)
    public @interface b {
        Class<? extends okhttp3.b> okHttpClient() default okhttp3.b.class;
    }

    /* JADX INFO: renamed from: Gq.i$c */
    /* JADX INFO: compiled from: ApiService.kt */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\b\b\u0087\u0002\u0018\u00002\u00020\u0001B±\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\b\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\b0\u0010\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\b0\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0015R\u0019\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b8\u0006¢\u0006\u0006\u001a\u0004\b\n\u0010\u0016R\u0019\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\b8\u0006¢\u0006\u0006\u001a\u0004\b\f\u0010\u0016R\u0019\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\b8\u0006¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0016R\u0019\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\b8\u0006¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0016R\u001f\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\b0\u00108\u0006¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0017R\u001f\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\b0\u00108\u0006¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"LGq/i$c;", "", "", "useAuthorizationHeader", "useAHeader", "useCHeader", "useKakaoHeader", "useDefaultAuthenticator", "Lkotlin/reflect/KClass;", "LKq/a;", "authenticator", "LLq/a;", "cookieJar", "LMq/f;", "errorInterceptorFactory", "responseInterceptorFactory", "", "customInterceptorFactory", "customNetworkInterceptorFactory", "<init>", "(ZZZZZLkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlin/Array;Lkotlin/Array;)V", "()Z", "()Ljava/lang/Class;", "()[Ljava/lang/Class;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @kotlin.annotation.Target
    @Retention(RetentionPolicy.RUNTIME)
    public @interface c {
        Class<? extends Kq.a> authenticator() default Kq.a.class;

        Class<? extends Lq.a> cookieJar() default Lq.a.class;

        Class<? extends f>[] customInterceptorFactory() default {};

        Class<? extends f>[] customNetworkInterceptorFactory() default {};

        Class<? extends f> errorInterceptorFactory() default f.class;

        Class<? extends f> responseInterceptorFactory() default f.class;

        boolean useAHeader() default true;

        boolean useAuthorizationHeader() default true;

        boolean useCHeader() default false;

        boolean useDefaultAuthenticator() default false;

        boolean useKakaoHeader() default false;
    }

    public static final boolean l() {
        return h50.b.a.i();
    }

    public static final Ry0.b u() {
        return w.b((Ry0.b) null, new Function1() { // from class: Gq.g
            public final Object invoke(Object obj) {
                return C0709i.v((e) obj);
            }
        }, 1, (Object) null);
    }

    public static final Unit v(e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.j(true);
        eVar.k(true);
        eVar.e(true);
        eVar.g(true);
        return Unit.a;
    }

    public final Retrofit.Builder d(Retrofit.Builder builder, List<? extends h.a> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            builder.addConverterFactory((h.a) it.next());
        }
        return builder;
    }

    public final Retrofit.Builder e(Retrofit.Builder builder) {
        Function0<u> function0 = rxScheduler.get();
        if (function0 != null) {
            g.f((u) function0.invoke());
        }
        return builder;
    }

    public final <T> String f(Class<T> service) throws IllegalAccessException {
        Field field;
        Field[] declaredFields = service.getDeclaredFields();
        Intrinsics.i(declaredFields, "getDeclaredFields(...)");
        int length = declaredFields.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                field = null;
                break;
            }
            field = declaredFields[i2];
            if (field.getAnnotation(a.class) != null && Modifier.isStatic(field.getModifiers())) {
                break;
            }
            i2++;
        }
        if (field != null) {
            Object obj = field.get(null);
            Intrinsics.h(obj, "null cannot be cast to non-null type kotlin.String");
            return (String) obj;
        }
        throw new IllegalStateException("No BaseUrl annotation exist in " + service);
    }

    public final <T> OkHttpClient g(Class<T> service, boolean isKakaoHost) {
        Collection collectionEmptyList;
        Collection collectionEmptyList2;
        Function0<uz0.a> function0;
        b bVar = (b) service.getAnnotation(b.class);
        KClass kClassC = Reflection.c(bVar != null ? bVar.okHttpClient() : okhttp3.a.class);
        Annotation annotation = service.getAnnotation(c.class);
        if (annotation == null) {
            throw new IllegalStateException("Required value was null.");
        }
        c cVar = (c) annotation;
        KClass kClassC2 = Reflection.c(cVar.authenticator());
        if (kClassC2 == Reflection.c(Kq.a.class)) {
            kClassC2 = null;
        }
        uz0.a aVar = kClassC2 != null ? (Kq.a) KClasses.a(kClassC2) : null;
        KClass kClassC3 = Reflection.c(cVar.cookieJar());
        if (kClassC3 == Reflection.c(Lq.a.class)) {
            kClassC3 = null;
        }
        Lq.a aVar2 = kClassC3 != null ? (Lq.a) KClasses.a(kClassC3) : null;
        KClass kClassC4 = Reflection.c(cVar.errorInterceptorFactory());
        if (kClassC4 == Reflection.c(f.class)) {
            kClassC4 = null;
        }
        f fVar = kClassC4 != null ? (f) KClasses.a(kClassC4) : null;
        KClass kClassC5 = Reflection.c(cVar.responseInterceptorFactory());
        if (kClassC5 == Reflection.c(f.class)) {
            kClassC5 = null;
        }
        f fVar2 = kClassC5 != null ? (f) KClasses.a(kClassC5) : null;
        KClass[] kClassArrD = Reflection.d(cVar.customInterceptorFactory());
        if (kClassArrD.length == 0) {
            kClassArrD = null;
        }
        if (kClassArrD != null) {
            ArrayList arrayList = new ArrayList(kClassArrD.length);
            for (KClass kClass : kClassArrD) {
                arrayList.add((f) KClasses.a(kClass));
            }
            collectionEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                collectionEmptyList.add(((f) it.next()).create());
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        KClass[] kClassArrD2 = Reflection.d(cVar.customNetworkInterceptorFactory());
        if (kClassArrD2.length == 0) {
            kClassArrD2 = null;
        }
        if (kClassArrD2 != null) {
            ArrayList arrayList2 = new ArrayList(kClassArrD2.length);
            for (KClass kClass2 : kClassArrD2) {
                arrayList2.add((f) KClasses.a(kClass2));
            }
            collectionEmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator<T> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                collectionEmptyList2.add(((f) it2.next()).create());
            }
        } else {
            collectionEmptyList2 = CollectionsKt.emptyList();
        }
        okhttp3.b bVar2 = (okhttp3.b) KClasses.a(kClassC);
        if (aVar == null && ((function0 = authenticator.get()) == null || (aVar = (uz0.a) function0.invoke()) == null || !cVar.useDefaultAuthenticator())) {
            aVar = null;
        }
        X509TrustManager x509TrustManagerB = Pq.b.b(Kp.c.b(Kp.b.a), null, 0, null, 7, null);
        Interceptor interceptorCreate = fVar != null ? fVar.create() : null;
        Interceptor interceptorCreate2 = fVar2 != null ? fVar2.create() : null;
        List listCreateListBuilder = i.createListBuilder();
        listCreateListBuilder.addAll(collectionEmptyList);
        if (isKakaoHost) {
            listCreateListBuilder.addAll(a.k(cVar));
        }
        Unit unit = Unit.a;
        List<? extends Interceptor> listBuild = i.build(listCreateListBuilder);
        List listCreateListBuilder2 = i.createListBuilder();
        listCreateListBuilder2.addAll(collectionEmptyList2);
        listCreateListBuilder2.addAll(a.m());
        return bVar2.a(aVar, x509TrustManagerB, aVar2, interceptorCreate, interceptorCreate2, listBuild, i.build(listCreateListBuilder2));
    }

    public final <T> List<h.a> h(Class<T> service) {
        return CollectionsKt.listOf(new h.a[]{k.a(), Oq.a.a, XB0.c.a(q(), j.e.a("application/json"))});
    }

    public final <T> T i(Class<T> service) {
        Intrinsics.j(service, "service");
        y<String, Object> yVar = serviceCache;
        String simpleName = service.getSimpleName();
        Intrinsics.i(simpleName, "getSimpleName(...)");
        T t = (T) yVar.get(simpleName);
        if (t == null) {
            t = null;
        }
        if (t != null) {
            return t;
        }
        T t2 = (T) j(service);
        String simpleName2 = service.getSimpleName();
        Intrinsics.i(simpleName2, "getSimpleName(...)");
        yVar.put(simpleName2, t2);
        return t2;
    }

    public final <T> T j(Class<T> service) throws IllegalAccessException {
        String strF = f(service);
        try {
            String host = Uri.parse(strF).getHost();
            T t = (T) w(g(service, host != null ? t(host) : false), strF, h(service)).create(service);
            Intrinsics.g(t);
            return t;
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    public final List<Interceptor> k(c service) {
        List listCreateListBuilder = i.createListBuilder();
        listCreateListBuilder.add(new Mq.h(authorized.get(), authHeader.get(), service.useAuthorizationHeader(), service.useAHeader()));
        listCreateListBuilder.add(new Mq.i(service.useCHeader(), service.useKakaoHeader(), new Function0() { // from class: Gq.h
            public final Object invoke() {
                return Boolean.valueOf(C0709i.l());
            }
        }));
        return i.build(listCreateListBuilder);
    }

    public final List<Interceptor> m() {
        return CollectionsKt.emptyList();
    }

    public final AtomicReference<Function0<Map<String, String>>> n() {
        return authHeader;
    }

    public final AtomicReference<Function0<uz0.a>> o() {
        return authenticator;
    }

    public final AtomicReference<Function0<Boolean>> p() {
        return authorized;
    }

    public final Ry0.b q() {
        return (Ry0.b) json.getValue();
    }

    public final AtomicReference<List<Interceptor>> r() {
        return okhttpDebugInterceptors;
    }

    public final AtomicReference<Function0<u>> s() {
        return rxScheduler;
    }

    public final boolean t(String str) {
        return s.J(str, "kakao.com", true) || s.J(str, "kakao.co.kr", true) || s.I(str, ".kakao.com", false, 2, (Object) null) || s.I(str, ".kakao.co.kr", false, 2, (Object) null);
    }

    public final Retrofit w(OkHttpClient client, String baseUrl, List<? extends h.a> converterFactory) {
        Retrofit.Builder builderBaseUrl = new Retrofit.Builder().client(client).baseUrl(baseUrl);
        Intrinsics.i(builderBaseUrl, "baseUrl(...)");
        Retrofit.Builder builderAddCallAdapterFactory = d(builderBaseUrl, converterFactory).addCallAdapterFactory(new C0703c());
        Intrinsics.i(builderAddCallAdapterFactory, "addCallAdapterFactory(...)");
        Retrofit retrofitBuild = e(builderAddCallAdapterFactory).build();
        Intrinsics.i(retrofitBuild, "build(...)");
        return retrofitBuild;
    }
}
