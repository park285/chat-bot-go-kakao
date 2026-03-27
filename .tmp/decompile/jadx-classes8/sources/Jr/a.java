package Jr;

import Kr.BlockedUserEntity;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlockedUserLocalDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u000b¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00070\u000b¢\u0006\u0004\b\u000f\u0010\rJ\u001d\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00062\u0006\u0010\u0010\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u0010\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0016\u0010\u0014JM\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001e¨\u0006\u001f"}, d2 = {"LJr/a;", "", "LIr/a;", "blockedUserDao", "<init>", "(LIr/a;)V", "Lkotlin/Result;", "", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "b", "()Luy0/g;", "LKr/a;", "c", "userId", "d", "(J)Luy0/g;", "e", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "f", "full", "isPlusFull", "addList", "deleteIds", "deletePlusIds", "g", "(ZZLjava/util/List;Ljava/util/List;Ljava/util/List;)Ljava/lang/Object;", "LIr/a;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Ir.a blockedUserDao;

    /* JADX INFO: renamed from: Jr.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BlockedUserLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.BlockedUserLocalDataSource", f = "BlockedUserLocalDataSource.kt", l = {LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER}, m = "getAllBlockedUserIds-IoAF18A")
    public static final class C0066a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0066a(Continuation<? super C0066a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objA = a.this.a(this);
            return objA == rx0.a.f() ? objA : Result.a(objA);
        }
    }

    /* JADX INFO: compiled from: BlockedUserLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.BlockedUserLocalDataSource", f = "BlockedUserLocalDataSource.kt", l = {29}, m = "getBlockedFriend-gIAlu-s")
    public static final class b extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objE = a.this.e(0L, this);
            return objE == rx0.a.f() ? objE : Result.a(objE);
        }
    }

    /* JADX INFO: compiled from: BlockedUserLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.BlockedUserLocalDataSource", f = "BlockedUserLocalDataSource.kt", l = {35}, m = "isBlocked-gIAlu-s")
    public static final class c extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objF = a.this.f(0L, this);
            return objF == rx0.a.f() ? objF : Result.a(objF);
        }
    }

    public a(Ir.a aVar) {
        Intrinsics.j(aVar, "blockedUserDao");
        this.blockedUserDao = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<java.lang.Long>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Jr.a.C0066a
            if (r0 == 0) goto L13
            r0 = r5
            Jr.a$a r0 = (Jr.a.C0066a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.a$a r0 = new Jr.a$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r5)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r5)
            kotlin.Result$Companion r5 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Ir.a r4 = r4.blockedUserDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r5 = r4.f(r0)     // Catch: java.lang.Throwable -> L48
            if (r5 != r1) goto L41
            return r1
        L41:
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r5)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.a.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final uy0.g<List<Long>> b() {
        return this.blockedUserDao.d();
    }

    public final uy0.g<List<BlockedUserEntity>> c() {
        return this.blockedUserDao.e();
    }

    public final uy0.g<BlockedUserEntity> d(long userId) {
        return this.blockedUserDao.g(userId);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(long r5, kotlin.coroutines.Continuation<? super kotlin.Result<Kr.BlockedUserEntity>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Jr.a.b
            if (r0 == 0) goto L13
            r0 = r7
            Jr.a$b r0 = (Jr.a.b) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.a$b r0 = new Jr.a$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r7)
            kotlin.Result$Companion r7 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Ir.a r4 = r4.blockedUserDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r7 = r4.h(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r7 != r1) goto L41
            return r1
        L41:
            Kr.a r7 = (Kr.BlockedUserEntity) r7     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r7)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.a.e(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(long r5, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.Boolean>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Jr.a.c
            if (r0 == 0) goto L13
            r0 = r7
            Jr.a$c r0 = (Jr.a.c) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.a$c r0 = new Jr.a$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L4e
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r7)
            kotlin.Result$Companion r7 = kotlin.Result.D     // Catch: java.lang.Throwable -> L4e
            Ir.a r4 = r4.blockedUserDao     // Catch: java.lang.Throwable -> L4e
            r0.E = r3     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r7 = r4.h(r5, r0)     // Catch: java.lang.Throwable -> L4e
            if (r7 != r1) goto L41
            return r1
        L41:
            if (r7 == 0) goto L44
            goto L45
        L44:
            r3 = 0
        L45:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r3)     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L4e
            return r4
        L4e:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.a.f(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object g(boolean full, boolean isPlusFull, List<BlockedUserEntity> addList, List<Long> deleteIds, List<Long> deletePlusIds) {
        Intrinsics.j(addList, "addList");
        Intrinsics.j(deleteIds, "deleteIds");
        Intrinsics.j(deletePlusIds, "deletePlusIds");
        try {
            Result.Companion companion = Result.D;
            return Result.b(Boolean.valueOf(this.blockedUserDao.j(full, isPlusFull, addList, deleteIds, deletePlusIds)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            return Result.b(ResultKt.a(th));
        }
    }
}
