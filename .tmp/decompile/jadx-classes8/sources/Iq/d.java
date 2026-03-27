package Iq;

import Iq.d;
import Ry0.w;
import android.content.Context;
import com.kakao.talk.core.net.kage.UploadResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.i;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.OkHttpClient;
import okhttp3.j;
import okhttp3.k;
import okhttp3.l;
import retrofit2.Retrofit;
import ry0.C0710j;

/* JADX INFO: compiled from: Kage.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000f\u000bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0012"}, d2 = {"LIq/d;", "", "LIq/e;", "api", "<init>", "(LIq/e;)V", "", "config", "LIq/d$b;", "content", "Lcom/kakao/talk/core/net/kage/UploadResult;", "a", "(Ljava/lang/String;LIq/d$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "contents", "b", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LIq/e;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final e api;

    /* JADX INFO: compiled from: Kage.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u001b\u0010\u0019\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"LIq/d$a;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "baseUrl", "c", "(Ljava/lang/String;)LIq/d$a;", "Lokhttp3/OkHttpClient;", "client", "e", "(Lokhttp3/OkHttpClient;)LIq/d$a;", "LIq/d;", "d", "()LIq/d;", "a", "Ljava/lang/String;", "b", "defaultBaseUrl", "Lokhttp3/OkHttpClient;", "Lkotlin/Lazy;", "g", "()Lokhttp3/OkHttpClient;", "defaultClient", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static final int f = 8;
        public static final Ry0.b g = w.b((Ry0.b) null, new Function1() { // from class: Iq.c
            public final Object invoke(Object obj) {
                return d.a.h((Ry0.e) obj);
            }
        }, 1, (Object) null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String baseUrl;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String defaultBaseUrl;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public OkHttpClient client;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Lazy defaultClient;

        public a(final Context context) {
            Intrinsics.j(context, "context");
            this.defaultBaseUrl = "https://" + C0710j.n;
            this.defaultClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: Iq.b
                public final Object invoke() {
                    return d.a.f(context);
                }
            });
        }

        public static final OkHttpClient f(Context context) {
            return Iq.a.a(context);
        }

        public static final Unit h(Ry0.e eVar) {
            Intrinsics.j(eVar, "$this$Json");
            eVar.j(true);
            eVar.k(true);
            eVar.g(true);
            eVar.e(true);
            return Unit.a;
        }

        public final a c(String baseUrl) {
            Intrinsics.j(baseUrl, "baseUrl");
            this.baseUrl = baseUrl;
            return this;
        }

        public final d d() {
            Retrofit.Builder builder = new Retrofit.Builder();
            String str = this.baseUrl;
            if (str == null) {
                str = this.defaultBaseUrl;
            }
            Retrofit.Builder builderBaseUrl = builder.baseUrl(str);
            OkHttpClient okHttpClientG = this.client;
            if (okHttpClientG == null) {
                okHttpClientG = g();
            }
            Object objCreate = builderBaseUrl.client(okHttpClientG).addConverterFactory(XB0.c.a(g, j.e.a("application/json"))).build().create(e.class);
            Intrinsics.i(objCreate, "create(...)");
            return new d((e) objCreate);
        }

        public final a e(OkHttpClient client) {
            Intrinsics.j(client, "client");
            this.client = client;
            return this;
        }

        public final OkHttpClient g() {
            return (OkHttpClient) this.defaultClient.getValue();
        }
    }

    /* JADX INFO: renamed from: Iq.d$b, reason: from toString */
    /* JADX INFO: compiled from: Kage.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, d2 = {"LIq/d$b;", "", "", "filename", "Lokhttp3/l;", "body", "<init>", "(Ljava/lang/String;Lokhttp3/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lokhttp3/l;", "()Lokhttp3/l;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Content {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String filename;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final l body;

        public Content(String str, l lVar) {
            Intrinsics.j(str, "filename");
            Intrinsics.j(lVar, "body");
            this.filename = str;
            this.body = lVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final l getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getFilename() {
            return this.filename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.e(this.filename, content.filename) && Intrinsics.e(this.body, content.body);
        }

        public int hashCode() {
            return (this.filename.hashCode() * 31) + this.body.hashCode();
        }

        public String toString() {
            return "Content(filename=" + this.filename + ", body=" + this.body + ")";
        }
    }

    public d(e eVar) {
        Intrinsics.j(eVar, "api");
        this.api = eVar;
    }

    public final Object a(String str, Content content, Continuation<? super UploadResult> continuation) {
        return b(str, i.listOf(content), continuation);
    }

    public final Object b(String str, List<Content> list, Continuation<? super UploadResult> continuation) {
        List<Content> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Content content = (Content) obj;
            arrayList.add(k.c.c.c("file_" + i2, content.getFilename(), content.getBody()));
            i = i2;
        }
        e eVar = this.api;
        k.c[] cVarArr = (k.c[]) arrayList.toArray(new k.c[0]);
        return eVar.a(str, (k.c[]) Arrays.copyOf(cVarArr, cVarArr.length), continuation);
    }
}
