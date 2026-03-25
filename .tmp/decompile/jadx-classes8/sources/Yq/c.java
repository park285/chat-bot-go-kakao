package Yq;

import Yq.j;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Etc.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\f8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u001eR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b \u0010\u000fR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001eR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u000f¨\u0006&"}, d2 = {"LYq/c;", "", "Lc3/h;", "Lh3/f;", "dataStore", "<init>", "(Lc3/h;)V", "", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lc3/h;", "LZ40/a;", "", "j", "()LZ40/a;", "isDataStoreMigrated", "", "c", "blockRevision", "f", "plusBlockRevision", "b", "birthdayNotification", "e", "needCallApiForTodoDataBase", "k", "isShowModifyVersionAlertOnce", "LZ40/b;", "", "()LZ40/b;", "attestationNonce", "i", "isCleanUpServiceData", "h", "signUpPostMessage", "g", "rawMemoChatUserId", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final c3.h<h3.f> dataStore;

    /* JADX INFO: compiled from: Etc.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.preferences.user.Etc", f = "Etc.kt", l = {96, 104}, m = "getMemoChatUserId")
    public static final class a extends ContinuationImpl {
        public Object C;
        public long D;
        public /* synthetic */ Object E;
        public int G;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return c.this.d(this);
        }
    }

    public c(c3.h<h3.f> hVar) {
        Intrinsics.j(hVar, "dataStore");
        this.dataStore = hVar;
    }

    public final Z40.b<String> a() {
        return Z40.c.a(this.dataStore, j.a.a.d());
    }

    public final Z40.a<Boolean> b() {
        return Z40.d.a(this.dataStore, j.a.a.j(), false);
    }

    public final Z40.a<Integer> c() {
        return Z40.d.h(this.dataStore, j.a.a.k(), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation<? super java.lang.Long> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof Yq.c.a
            if (r0 == 0) goto L13
            r0 = r9
            Yq.c$a r0 = (Yq.c.a) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Yq.c$a r0 = new Yq.c$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            long r0 = r0.D
            kotlin.ResultKt.b(r9)
            goto L91
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            java.lang.Object r8 = r0.C
            Yq.c r8 = (Yq.c) r8
            kotlin.ResultKt.b(r9)
            goto L54
        L3e:
            kotlin.ResultKt.b(r9)
            Z40.a r9 = r8.g()
            uy0.g r9 = r9.invoke()
            r0.C = r8
            r0.G = r4
            java.lang.Object r9 = uy0.i.G(r9, r0)
            if (r9 != r1) goto L54
            goto L8f
        L54:
            java.lang.Number r9 = (java.lang.Number) r9
            long r4 = r9.longValue()
            r6 = -1
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 == 0) goto L65
            java.lang.Long r8 = kotlin.coroutines.jvm.internal.Boxing.e(r4)
            return r8
        L65:
            Kp.b r9 = Kp.b.a
            Rq.b r9 = ry0.C0989d.a(r9)
            long r4 = r9.getUserId()
            r6 = 0
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 > 0) goto L7a
            r4 = 9223372036854775806(0x7ffffffffffffffe, double:NaN)
        L7a:
            Z40.a r8 = r8.g()
            java.lang.Long r9 = kotlin.coroutines.jvm.internal.Boxing.e(r4)
            r2 = 0
            r0.C = r2
            r0.D = r4
            r0.G = r3
            java.lang.Object r8 = r8.set(r9, r0)
            if (r8 != r1) goto L90
        L8f:
            return r1
        L90:
            r0 = r4
        L91:
            java.lang.Long r8 = kotlin.coroutines.jvm.internal.Boxing.e(r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Yq.c.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Z40.a<Boolean> e() {
        return Z40.d.a(this.dataStore, j.a.a.N(), true);
    }

    public final Z40.a<Integer> f() {
        return Z40.d.h(this.dataStore, j.a.a.a0(), 0);
    }

    public final Z40.a<Long> g() {
        return Z40.d.j(this.dataStore, j.a.a.L(), -1L);
    }

    public final Z40.b<String> h() {
        return Z40.c.a(this.dataStore, j.a.a.j0());
    }

    public final Z40.a<Boolean> i() {
        return Z40.d.a(this.dataStore, j.a.a.l(), false);
    }

    public final Z40.a<Boolean> j() {
        return Z40.d.a(this.dataStore, j.a.a.w0(), false);
    }

    public final Z40.a<Boolean> k() {
        return Z40.d.a(this.dataStore, j.a.a.x0(), true);
    }
}
