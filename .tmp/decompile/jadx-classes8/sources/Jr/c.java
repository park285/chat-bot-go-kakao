package Jr;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FeedHiddenUserLocalDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086@¢\u0006\u0004\b\u0012\u0010\u0010J$\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0007H\u0086@¢\u0006\u0004\b\u0015\u0010\u0010J\u001b\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\u0006\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a¨\u0006\u001b"}, d2 = {"LJr/c;", "", "LIr/c;", "feedHiddenUserDao", "<init>", "(LIr/c;)V", "Luy0/g;", "", "", "b", "()Luy0/g;", "LQr/c;", "users", "Lkotlin/Result;", "", "d", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userIds", "a", "LQr/e;", "models", "e", "userId", "", "c", "(J)Luy0/g;", "LIr/c;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Ir.c feedHiddenUserDao;

    /* JADX INFO: compiled from: FeedHiddenUserLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.FeedHiddenUserLocalDataSource", f = "FeedHiddenUserLocalDataSource.kt", l = {52}, m = "deleteUsers-gIAlu-s")
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objA = c.this.a(null, this);
            return objA == rx0.a.f() ? objA : Result.a(objA);
        }
    }

    /* JADX INFO: compiled from: FeedHiddenUserLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.FeedHiddenUserLocalDataSource", f = "FeedHiddenUserLocalDataSource.kt", l = {44}, m = "insertUsers-gIAlu-s")
    public static final class b extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objD = c.this.d(null, this);
            return objD == rx0.a.f() ? objD : Result.a(objD);
        }
    }

    /* JADX INFO: renamed from: Jr.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FeedHiddenUserLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.FeedHiddenUserLocalDataSource", f = "FeedHiddenUserLocalDataSource.kt", l = {66}, m = "updateAll-gIAlu-s")
    public static final class C0067c extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0067c(Continuation<? super C0067c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objE = c.this.e(null, this);
            return objE == rx0.a.f() ? objE : Result.a(objE);
        }
    }

    public c(Ir.c cVar) {
        Intrinsics.j(cVar, "feedHiddenUserDao");
        this.feedHiddenUserDao = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.c.a
            if (r0 == 0) goto L13
            r0 = r6
            Jr.c$a r0 = (Jr.c.a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.c$a r0 = new Jr.c$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Ir.c r4 = r4.feedHiddenUserDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.j(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.c.a(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final uy0.g<List<Long>> b() {
        return this.feedHiddenUserDao.m();
    }

    public final uy0.g<Boolean> c(long userId) {
        return this.feedHiddenUserDao.k(userId);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.util.List<Qr.FeedHiddenUser> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.c.b
            if (r0 == 0) goto L13
            r0 = r6
            Jr.c$b r0 = (Jr.c.b) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.c$b r0 = new Jr.c$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L7d
            goto L76
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L7d
            java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch: java.lang.Throwable -> L7d
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7d
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r5, r2)     // Catch: java.lang.Throwable -> L7d
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L7d
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L7d
        L47:
            boolean r2 = r5.hasNext()     // Catch: java.lang.Throwable -> L7d
            if (r2 == 0) goto L5b
            java.lang.Object r2 = r5.next()     // Catch: java.lang.Throwable -> L7d
            Qr.c r2 = (Qr.FeedHiddenUser) r2     // Catch: java.lang.Throwable -> L7d
            Kr.b r2 = Qr.d.a(r2)     // Catch: java.lang.Throwable -> L7d
            r6.add(r2)     // Catch: java.lang.Throwable -> L7d
            goto L47
        L5b:
            Ir.c r4 = r4.feedHiddenUserDao     // Catch: java.lang.Throwable -> L7d
            r5 = 0
            Kr.b[] r5 = new Kr.FeedHiddenUserEntity[r5]     // Catch: java.lang.Throwable -> L7d
            java.lang.Object[] r5 = r6.toArray(r5)     // Catch: java.lang.Throwable -> L7d
            Kr.b[] r5 = (Kr.FeedHiddenUserEntity[]) r5     // Catch: java.lang.Throwable -> L7d
            int r6 = r5.length     // Catch: java.lang.Throwable -> L7d
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r6)     // Catch: java.lang.Throwable -> L7d
            Kr.b[] r5 = (Kr.FeedHiddenUserEntity[]) r5     // Catch: java.lang.Throwable -> L7d
            r0.E = r3     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r4 = r4.n(r5, r0)     // Catch: java.lang.Throwable -> L7d
            if (r4 != r1) goto L76
            return r1
        L76:
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L7d
            return r4
        L7d:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.c.d(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(java.util.List<Qr.FeedHiddenUserUpdateModel> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.c.C0067c
            if (r0 == 0) goto L13
            r0 = r6
            Jr.c$c r0 = (Jr.c.C0067c) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.c$c r0 = new Jr.c$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Ir.c r4 = r4.feedHiddenUserDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.l(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.c.e(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
