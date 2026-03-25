package iu;

import Kw0.v;
import Kw0.w;
import Kw0.y;
import V5.N;
import V5.O;
import Zv.p;
import com.kakao.talk.application.App;
import com.kakao.talk.drawer.error.DrawerNonCrashException;
import com.kakao.talk.drawer.warehouse.error.WarehouseError;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.d;
import retrofit2.f;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\f\u001a\u00020\u000b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r\"\u0015\u0010\u0011\u001a\u00020\u0006*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"T", "Lretrofit2/d;", "LKw0/v;", "e", "(Lretrofit2/d;)LKw0/v;", "LV5/O;", "", "tag", "LV5/N$c;", "c", "(LV5/O;Ljava/lang/String;)LV5/N$c;", "", "d", "(LV5/O;Ljava/lang/String;)Z", "", "b", "(I)Ljava/lang/String;", "resToString", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Extensions.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J%\u0010\u0007\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000b\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"iu/a$b", "Lretrofit2/f;", "Lretrofit2/d;", "call", "", "t", "", "onFailure", "(Lretrofit2/d;Ljava/lang/Throwable;)V", "Lretrofit2/w;", "response", "onResponse", "(Lretrofit2/d;Lretrofit2/w;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements f<T> {
        public final /* synthetic */ w<T> C;

        public b(w<T> wVar) {
            this.C = wVar;
        }

        public void onFailure(d<T> call, Throwable t) {
            Intrinsics.j(call, "call");
            Intrinsics.j(t, "t");
            this.C.onError(t);
        }

        public void onResponse(d<T> call, retrofit2.w<T> response) {
            Intrinsics.j(call, "call");
            Intrinsics.j(response, "response");
            Object objA = response.a();
            if (response.g() && objA != null) {
                this.C.onSuccess(objA);
                return;
            }
            this.C.onError(new WarehouseError(p.UNDEFINED, response.h()));
            response.b();
            response.h();
            Objects.toString(response.a());
        }
    }

    public static final String b(int i) {
        String string = App.I.a().getString(i);
        Intrinsics.i(string, "getString(...)");
        return string;
    }

    public static final N.c c(O o, String str) {
        Object objB;
        Object objB2;
        Intrinsics.j(o, "<this>");
        Intrinsics.j(str, "tag");
        try {
            Result.Companion companion = Result.D;
            objB = Result.b((List) o.p(str).get(4000L, TimeUnit.MILLISECONDS));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Object obj = null;
        if (Result.h(objB)) {
            try {
                List list = (List) objB;
                Intrinsics.g(list);
                N n = (N) CollectionsKt.firstOrNull(list);
                objB2 = Result.b(n != null ? n.c() : null);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.D;
                objB = ResultKt.a(th2);
                objB2 = Result.b(objB);
            }
        } else {
            objB2 = Result.b(objB);
        }
        Throwable thE = Result.e(objB2);
        if (thE == null) {
            obj = objB2;
        } else {
            InterfaceC1569i.a.a(C1560c.a, new DrawerNonCrashException("[WorkManger getState TimeoutException] tag : " + str, thE), null, 2, null);
        }
        return (N.c) obj;
    }

    public static final boolean d(O o, String str) {
        Intrinsics.j(o, "<this>");
        Intrinsics.j(str, "tag");
        if (c(o, str) != null) {
            return !r1.isFinished();
        }
        return false;
    }

    public static final <T> v<T> e(final d<T> dVar) {
        Intrinsics.j(dVar, "<this>");
        v<T> vVarI = v.i(new y() { // from class: iu.b
            public final void a(w wVar) {
                a.f(dVar, wVar);
            }
        });
        Intrinsics.i(vVarI, "create(...)");
        return vVarI;
    }

    public static final void f(d dVar, w wVar) {
        Intrinsics.j(wVar, "it");
        dVar.j0(new b(wVar));
    }
}
