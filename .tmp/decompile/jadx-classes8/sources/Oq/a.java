package Oq;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.j;
import okhttp3.l;
import okhttp3.m;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;
import retrofit2.h;

/* JADX INFO: compiled from: JSONObjectConverterFactory.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001:\u0003\u0014\u0015\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000e\u001a\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ9\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0002\b\u0003\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"LOq/a;", "Lretrofit2/h$a;", "<init>", "()V", "Ljava/lang/reflect/Type;", "type", "", "", "parameterAnnotations", "methodAnnotations", "Lretrofit2/Retrofit;", "retrofit", "Lretrofit2/h;", "Lokhttp3/l;", "requestBodyConverter", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/h;", "annotations", "Lokhttp3/m;", "responseBodyConverter", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/h;", "b", "c", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a extends h.a {
    public static final a a = new a();

    /* JADX INFO: renamed from: Oq.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JSONObjectConverterFactory.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LOq/a$a;", "Lretrofit2/h;", "Lokhttp3/m;", "Lorg/json/JSONArray;", "<init>", "()V", "value", "a", "(Lokhttp3/m;)Lorg/json/JSONArray;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0098a implements h<m, JSONArray> {
        public static final C0098a a = new C0098a();

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public JSONArray convert(m value) throws IOException {
            Intrinsics.j(value, "value");
            try {
                return new JSONArray(value.o());
            } catch (JSONException e) {
                throw new IOException(e);
            }
        }
    }

    /* JADX INFO: compiled from: JSONObjectConverterFactory.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"LOq/a$b;", "Lretrofit2/h;", "", "Lokhttp3/l;", "<init>", "()V", "value", "a", "(Ljava/lang/Object;)Lokhttp3/l;", "Lokhttp3/j;", "b", "Lokhttp3/j;", "MEDIA_TYPE", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements h<Object, l> {
        public static final b a = new b();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final j MEDIA_TYPE = j.e.b("application/json; charset=UTF-8");

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l convert(Object value) throws IOException {
            Intrinsics.j(value, "value");
            return l.a.c(value.toString(), MEDIA_TYPE);
        }
    }

    /* JADX INFO: compiled from: JSONObjectConverterFactory.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LOq/a$c;", "Lretrofit2/h;", "Lokhttp3/m;", "Lorg/json/JSONObject;", "<init>", "()V", "value", "a", "(Lokhttp3/m;)Lorg/json/JSONObject;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements h<m, JSONObject> {
        public static final c a = new c();

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public JSONObject convert(m value) throws IOException {
            Intrinsics.j(value, "value");
            try {
                return new JSONObject(value.o());
            } catch (JSONException e) {
                throw new IOException(e);
            }
        }
    }

    public h<?, l> requestBodyConverter(Type type, Annotation[] parameterAnnotations, Annotation[] methodAnnotations, Retrofit retrofit) {
        Intrinsics.j(type, "type");
        Intrinsics.j(parameterAnnotations, "parameterAnnotations");
        Intrinsics.j(methodAnnotations, "methodAnnotations");
        Intrinsics.j(retrofit, "retrofit");
        if (Intrinsics.e(type, JSONObject.class)) {
            return b.a;
        }
        if (Intrinsics.e(type, JSONArray.class)) {
            return b.a;
        }
        return null;
    }

    public h<m, ?> responseBodyConverter(Type type, Annotation[] annotations, Retrofit retrofit) {
        Intrinsics.j(type, "type");
        Intrinsics.j(annotations, "annotations");
        Intrinsics.j(retrofit, "retrofit");
        if (Intrinsics.e(type, JSONObject.class)) {
            return c.a;
        }
        if (Intrinsics.e(type, JSONArray.class)) {
            return C0098a.a;
        }
        return null;
    }
}
