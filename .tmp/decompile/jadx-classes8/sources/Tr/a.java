package Tr;

import Sr.UserProfileEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: UserProfileLocalDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J:\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00160\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ$\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ$\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H\u0096@¢\u0006\u0004\b\u001f\u0010\u001eJ&\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bH\u0096@¢\u0006\u0004\b \u0010!J&\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b#\u0010$J*\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010'\u001a\n\u0012\u0006\b\u0001\u0012\u00020&0%\"\u00020&H\u0097@¢\u0006\u0004\b(\u0010)J\u001e\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b,\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010-¨\u0006."}, d2 = {"LTr/a;", "", "LSr/b;", "userProfileDao", "<init>", "(LSr/b;)V", "", "id", "", "profileId", "profileAction", "birthdayBottomSheetTimeStamp", "Lkotlin/Result;", "", "a", "(JLjava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LSr/e;", "d", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "e", "(J)Luy0/g;", "", "ids", "f", "(Ljava/util/List;)Luy0/g;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "h", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "k", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lastSeenSeconds", "j", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "LQr/k;", "models", "l", "([LQr/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "LSr/b;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Sr.b userProfileDao;

    /* JADX INFO: renamed from: Tr.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UserProfileLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.userprofile.data.local.datasource.UserProfileLocalDataSource", f = "UserProfileLocalDataSource.kt", l = {20}, m = "addOrUpdateUserProfile-yxL6bBk")
    public static final class C0174a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0174a(Continuation<? super C0174a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objA = a.this.a(0L, null, null, 0L, this);
            return objA == rx0.a.f() ? objA : Result.a(objA);
        }
    }

    /* JADX INFO: compiled from: UserProfileLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.userprofile.data.local.datasource.UserProfileLocalDataSource", f = "UserProfileLocalDataSource.kt", l = {38}, m = "getUserProfile-gIAlu-s")
    public static final class b extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objD = a.this.d(0L, this);
            return objD == rx0.a.f() ? objD : Result.a(objD);
        }
    }

    /* JADX INFO: compiled from: UserProfileLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.userprofile.data.local.datasource.UserProfileLocalDataSource", f = "UserProfileLocalDataSource.kt", l = {52}, m = "removeAllUserProfile-IoAF18A")
    public static final class c extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objG = a.this.g(this);
            return objG == rx0.a.f() ? objG : Result.a(objG);
        }
    }

    /* JADX INFO: compiled from: UserProfileLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.userprofile.data.local.datasource.UserProfileLocalDataSource", f = "UserProfileLocalDataSource.kt", l = {59}, m = "removeProfileActions-gIAlu-s")
    public static final class d extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objH = a.this.h(null, this);
            return objH == rx0.a.f() ? objH : Result.a(objH);
        }
    }

    /* JADX INFO: compiled from: UserProfileLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.userprofile.data.local.datasource.UserProfileLocalDataSource", f = "UserProfileLocalDataSource.kt", l = {65}, m = "removeUserProfiles-gIAlu-s")
    public static final class e extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objI = a.this.i(null, this);
            return objI == rx0.a.f() ? objI : Result.a(objI);
        }
    }

    /* JADX INFO: compiled from: UserProfileLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.userprofile.data.local.datasource.UserProfileLocalDataSource", f = "UserProfileLocalDataSource.kt", l = {92, 94}, m = "upsertBirthdayBottomSheetLastSeen-0E7RQCE")
    public static final class f extends ContinuationImpl {
        public long C;
        public long D;
        public Object E;
        public /* synthetic */ Object F;
        public int H;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            Object objJ = a.this.j(0L, 0L, this);
            return objJ == rx0.a.f() ? objJ : Result.a(objJ);
        }
    }

    /* JADX INFO: compiled from: UserProfileLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.userprofile.data.local.datasource.UserProfileLocalDataSource", f = "UserProfileLocalDataSource.kt", l = {72, 74}, m = "upsertProfileAction-0E7RQCE")
    public static final class g extends ContinuationImpl {
        public long C;
        public Object D;
        public Object E;
        public /* synthetic */ Object F;
        public int H;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            Object objK = a.this.k(0L, null, this);
            return objK == rx0.a.f() ? objK : Result.a(objK);
        }
    }

    /* JADX INFO: compiled from: UserProfileLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.userprofile.data.local.datasource.UserProfileLocalDataSource", f = "UserProfileLocalDataSource.kt", l = {130}, m = "upsertProfileId-gIAlu-s")
    public static final class h extends ContinuationImpl {
        public Object C;
        public Object D;
        public int E;
        public int F;
        public /* synthetic */ Object G;
        public int I;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            Object objL = a.this.l(null, this);
            return objL == rx0.a.f() ? objL : Result.a(objL);
        }
    }

    public a(Sr.b bVar) {
        Intrinsics.j(bVar, "userProfileDao");
        this.userProfileDao = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(long r5, java.lang.String r7, java.lang.String r8, long r9, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.Boolean>> r11) {
        /*
            r4 = this;
            boolean r0 = r11 instanceof Tr.a.C0174a
            if (r0 == 0) goto L13
            r0 = r11
            Tr.a$a r0 = (Tr.a.C0174a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Tr.a$a r0 = new Tr.a$a
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r11)     // Catch: java.lang.Throwable -> L57
            goto L4e
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r11)
            kotlin.Result$Companion r11 = kotlin.Result.D     // Catch: java.lang.Throwable -> L57
            Sr.b r4 = r4.userProfileDao     // Catch: java.lang.Throwable -> L57
            r10 = r9
            r9 = r8
            r8 = r7
            r6 = r5
            Sr.e r5 = new Sr.e     // Catch: java.lang.Throwable -> L57
            r5.<init>(r6, r8, r9, r10)     // Catch: java.lang.Throwable -> L57
            Sr.e[] r5 = new Sr.UserProfileEntity[]{r5}     // Catch: java.lang.Throwable -> L57
            r0.E = r3     // Catch: java.lang.Throwable -> L57
            java.lang.Object r4 = r4.h(r5, r0)     // Catch: java.lang.Throwable -> L57
            if (r4 != r1) goto L4e
            return r1
        L4e:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r3)     // Catch: java.lang.Throwable -> L57
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L57
            return r4
        L57:
            r0 = move-exception
            r4 = r0
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Tr.a.a(long, java.lang.String, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object b(Continuation<? super Unit> continuation) {
        Object objD = this.userProfileDao.d(continuation);
        return objD == rx0.a.f() ? objD : Unit.a;
    }

    public Object c(String str, Continuation<? super Result<Boolean>> continuation) {
        try {
            Result.Companion companion = Result.D;
            this.userProfileDao.p(str);
            return Result.b(Boxing.a(true));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            return Result.b(ResultKt.a(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(long r5, kotlin.coroutines.Continuation<? super kotlin.Result<Sr.UserProfileEntity>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Tr.a.b
            if (r0 == 0) goto L13
            r0 = r7
            Tr.a$b r0 = (Tr.a.b) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Tr.a$b r0 = new Tr.a$b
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
            Sr.b r4 = r4.userProfileDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r7 = r4.b(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r7 != r1) goto L41
            return r1
        L41:
            Sr.e r7 = (Sr.UserProfileEntity) r7     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r7)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Tr.a.d(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public uy0.g<UserProfileEntity> e(long id) {
        return this.userProfileDao.c(id);
    }

    public uy0.g<List<UserProfileEntity>> f(List<Long> ids) {
        Intrinsics.j(ids, "ids");
        return this.userProfileDao.a(ids);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.Boolean>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Tr.a.c
            if (r0 == 0) goto L13
            r0 = r5
            Tr.a$c r0 = (Tr.a.c) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Tr.a$c r0 = new Tr.a$c
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r5)     // Catch: java.lang.Throwable -> L4a
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r5)
            kotlin.Result$Companion r5 = kotlin.Result.D     // Catch: java.lang.Throwable -> L4a
            Sr.b r4 = r4.userProfileDao     // Catch: java.lang.Throwable -> L4a
            r0.E = r3     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r4 = r4.r(r0)     // Catch: java.lang.Throwable -> L4a
            if (r4 != r1) goto L41
            return r1
        L41:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r3)     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L4a
            return r4
        L4a:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Tr.a.g(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Tr.a.d
            if (r0 == 0) goto L13
            r0 = r6
            Tr.a$d r0 = (Tr.a.d) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Tr.a$d r0 = new Tr.a$d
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
            Sr.b r4 = r4.userProfileDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.e(r5, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Tr.a.h(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object i(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.Boolean>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Tr.a.e
            if (r0 == 0) goto L13
            r0 = r6
            Tr.a$e r0 = (Tr.a.e) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Tr.a$e r0 = new Tr.a$e
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L55
            goto L4c
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L55
            Sr.b r4 = r4.userProfileDao     // Catch: java.lang.Throwable -> L55
            java.util.Collection r5 = (java.util.Collection) r5     // Catch: java.lang.Throwable -> L55
            long[] r5 = kotlin.collections.CollectionsKt.toLongArray(r5)     // Catch: java.lang.Throwable -> L55
            int r6 = r5.length     // Catch: java.lang.Throwable -> L55
            long[] r5 = java.util.Arrays.copyOf(r5, r6)     // Catch: java.lang.Throwable -> L55
            r0.E = r3     // Catch: java.lang.Throwable -> L55
            java.lang.Object r4 = r4.g(r5, r0)     // Catch: java.lang.Throwable -> L55
            if (r4 != r1) goto L4c
            return r1
        L4c:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r3)     // Catch: java.lang.Throwable -> L55
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L55
            return r4
        L55:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Tr.a.i(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0085, code lost:
    
        if (r0.h(r1, r8) == r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object j(long r19, long r21, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.Boolean>> r23) {
        /*
            r18 = this;
            r0 = r18
            r1 = r23
            boolean r2 = r1 instanceof Tr.a.f
            if (r2 == 0) goto L18
            r2 = r1
            Tr.a$f r2 = (Tr.a.f) r2
            int r3 = r2.H
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.H = r3
        L16:
            r8 = r2
            goto L1e
        L18:
            Tr.a$f r2 = new Tr.a$f
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r8.F
            java.lang.Object r2 = rx0.a.f()
            int r3 = r8.H
            r9 = 2
            r10 = 1
            if (r3 == 0) goto L49
            if (r3 == r10) goto L3a
            if (r3 != r9) goto L32
            kotlin.ResultKt.b(r1)     // Catch: java.lang.Throwable -> L91
            goto L88
        L32:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3a:
            long r3 = r8.D
            long r5 = r8.C
            java.lang.Object r0 = r8.E
            Tr.a r0 = (Tr.a) r0
            kotlin.ResultKt.b(r1)     // Catch: java.lang.Throwable -> L91
            r16 = r3
            r12 = r5
            goto L67
        L49:
            kotlin.ResultKt.b(r1)
            kotlin.Result$Companion r1 = kotlin.Result.D     // Catch: java.lang.Throwable -> L91
            Sr.b r3 = r0.userProfileDao     // Catch: java.lang.Throwable -> L91
            r8.E = r0     // Catch: java.lang.Throwable -> L91
            r4 = r19
            r8.C = r4     // Catch: java.lang.Throwable -> L91
            r6 = r21
            r8.D = r6     // Catch: java.lang.Throwable -> L91
            r8.H = r10     // Catch: java.lang.Throwable -> L91
            java.lang.Object r1 = r3.o(r4, r6, r8)     // Catch: java.lang.Throwable -> L91
            if (r1 != r2) goto L63
            goto L87
        L63:
            r12 = r19
            r16 = r21
        L67:
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L91
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L91
            if (r1 != 0) goto L88
            Sr.b r0 = r0.userProfileDao     // Catch: java.lang.Throwable -> L91
            Sr.e r11 = new Sr.e     // Catch: java.lang.Throwable -> L91
            r14 = 0
            r15 = 0
            r11.<init>(r12, r14, r15, r16)     // Catch: java.lang.Throwable -> L91
            Sr.e[] r1 = new Sr.UserProfileEntity[]{r11}     // Catch: java.lang.Throwable -> L91
            r3 = 0
            r8.E = r3     // Catch: java.lang.Throwable -> L91
            r8.H = r9     // Catch: java.lang.Throwable -> L91
            java.lang.Object r0 = r0.h(r1, r8)     // Catch: java.lang.Throwable -> L91
            if (r0 != r2) goto L88
        L87:
            return r2
        L88:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.a(r10)     // Catch: java.lang.Throwable -> L91
            java.lang.Object r0 = kotlin.Result.b(r0)     // Catch: java.lang.Throwable -> L91
            return r0
        L91:
            r0 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.D
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.b(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Tr.a.j(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
    
        if (r0.h(r1, r5) == r6) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object k(long r18, java.lang.String r20, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.Boolean>> r21) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r3 = r20
            r4 = r21
            boolean r5 = r4 instanceof Tr.a.g
            if (r5 == 0) goto L1b
            r5 = r4
            Tr.a$g r5 = (Tr.a.g) r5
            int r6 = r5.H
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L1b
            int r6 = r6 - r7
            r5.H = r6
            goto L20
        L1b:
            Tr.a$g r5 = new Tr.a$g
            r5.<init>(r4)
        L20:
            java.lang.Object r4 = r5.F
            java.lang.Object r6 = rx0.a.f()
            int r7 = r5.H
            r8 = 2
            r9 = 1
            if (r7 == 0) goto L4d
            if (r7 == r9) goto L3c
            if (r7 != r8) goto L34
            kotlin.ResultKt.b(r4)     // Catch: java.lang.Throwable -> L92
            goto L89
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3c:
            long r0 = r5.C
            java.lang.Object r2 = r5.E
            Tr.a r2 = (Tr.a) r2
            java.lang.Object r3 = r5.D
            java.lang.String r3 = (java.lang.String) r3
            kotlin.ResultKt.b(r4)     // Catch: java.lang.Throwable -> L92
            r11 = r0
            r0 = r2
        L4b:
            r14 = r3
            goto L65
        L4d:
            kotlin.ResultKt.b(r4)
            kotlin.Result$Companion r4 = kotlin.Result.D     // Catch: java.lang.Throwable -> L92
            Sr.b r4 = r0.userProfileDao     // Catch: java.lang.Throwable -> L92
            r5.D = r3     // Catch: java.lang.Throwable -> L92
            r5.E = r0     // Catch: java.lang.Throwable -> L92
            r5.C = r1     // Catch: java.lang.Throwable -> L92
            r5.H = r9     // Catch: java.lang.Throwable -> L92
            java.lang.Object r4 = r4.i(r1, r3, r5)     // Catch: java.lang.Throwable -> L92
            if (r4 != r6) goto L63
            goto L88
        L63:
            r11 = r1
            goto L4b
        L65:
            java.lang.Number r4 = (java.lang.Number) r4     // Catch: java.lang.Throwable -> L92
            int r1 = r4.intValue()     // Catch: java.lang.Throwable -> L92
            if (r1 != 0) goto L89
            Sr.b r0 = r0.userProfileDao     // Catch: java.lang.Throwable -> L92
            Sr.e r10 = new Sr.e     // Catch: java.lang.Throwable -> L92
            r13 = 0
            r15 = 0
            r10.<init>(r11, r13, r14, r15)     // Catch: java.lang.Throwable -> L92
            Sr.e[] r1 = new Sr.UserProfileEntity[]{r10}     // Catch: java.lang.Throwable -> L92
            r2 = 0
            r5.D = r2     // Catch: java.lang.Throwable -> L92
            r5.E = r2     // Catch: java.lang.Throwable -> L92
            r5.H = r8     // Catch: java.lang.Throwable -> L92
            java.lang.Object r0 = r0.h(r1, r5)     // Catch: java.lang.Throwable -> L92
            if (r0 != r6) goto L89
        L88:
            return r6
        L89:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.a(r9)     // Catch: java.lang.Throwable -> L92
            java.lang.Object r0 = kotlin.Result.b(r0)     // Catch: java.lang.Throwable -> L92
            return r0
        L92:
            r0 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.D
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.b(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Tr.a.k(long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:12:0x0037, B:26:0x008f, B:19:0x004e, B:21:0x0060, B:27:0x0091, B:17:0x0046), top: B:32:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091 A[Catch: all -> 0x009a, TRY_LEAVE, TryCatch #0 {all -> 0x009a, blocks: (B:12:0x0037, B:26:0x008f, B:19:0x004e, B:21:0x0060, B:27:0x0091, B:17:0x0046), top: B:32:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x005e -> B:26:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0087 -> B:25:0x008b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object l(Qr.ProfileIdUpdateModel[] r17, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.Boolean>> r18) {
        /*
            r16 = this;
            r0 = r18
            boolean r1 = r0 instanceof Tr.a.h
            if (r1 == 0) goto L17
            r1 = r0
            Tr.a$h r1 = (Tr.a.h) r1
            int r2 = r1.I
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.I = r2
            r2 = r16
            goto L1e
        L17:
            Tr.a$h r1 = new Tr.a$h
            r2 = r16
            r1.<init>(r0)
        L1e:
            java.lang.Object r0 = r1.G
            java.lang.Object r3 = rx0.a.f()
            int r4 = r1.I
            r5 = 1
            if (r4 == 0) goto L43
            if (r4 != r5) goto L3b
            int r2 = r1.F
            int r4 = r1.E
            java.lang.Object r6 = r1.D
            Qr.k[] r6 = (Qr.ProfileIdUpdateModel[]) r6
            java.lang.Object r7 = r1.C
            Tr.a r7 = (Tr.a) r7
            kotlin.ResultKt.b(r0)     // Catch: java.lang.Throwable -> L9a
            goto L8b
        L3b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L43:
            kotlin.ResultKt.b(r0)
            kotlin.Result$Companion r0 = kotlin.Result.D     // Catch: java.lang.Throwable -> L9a
            r0 = r17
            int r4 = r0.length     // Catch: java.lang.Throwable -> L9a
            r6 = 0
        L4c:
            if (r6 >= r4) goto L91
            r7 = r0[r6]     // Catch: java.lang.Throwable -> L9a
            Sr.b r8 = r2.userProfileDao     // Catch: java.lang.Throwable -> L9a
            long r9 = r7.getId()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r11 = r7.getProfileId()     // Catch: java.lang.Throwable -> L9a
            int r8 = r8.k(r9, r11)     // Catch: java.lang.Throwable -> L9a
            if (r8 != 0) goto L8f
            Sr.b r8 = r2.userProfileDao     // Catch: java.lang.Throwable -> L9a
            Sr.e r9 = new Sr.e     // Catch: java.lang.Throwable -> L9a
            long r10 = r7.getId()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r12 = r7.getProfileId()     // Catch: java.lang.Throwable -> L9a
            r13 = 0
            r14 = 0
            r9.<init>(r10, r12, r13, r14)     // Catch: java.lang.Throwable -> L9a
            Sr.e[] r7 = new Sr.UserProfileEntity[]{r9}     // Catch: java.lang.Throwable -> L9a
            r1.C = r2     // Catch: java.lang.Throwable -> L9a
            r1.D = r0     // Catch: java.lang.Throwable -> L9a
            r1.E = r6     // Catch: java.lang.Throwable -> L9a
            r1.F = r4     // Catch: java.lang.Throwable -> L9a
            r1.I = r5     // Catch: java.lang.Throwable -> L9a
            java.lang.Object r7 = r8.h(r7, r1)     // Catch: java.lang.Throwable -> L9a
            if (r7 != r3) goto L87
            return r3
        L87:
            r7 = r2
            r2 = r4
            r4 = r6
            r6 = r0
        L8b:
            r0 = r6
            r6 = r4
            r4 = r2
            r2 = r7
        L8f:
            int r6 = r6 + r5
            goto L4c
        L91:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.a(r5)     // Catch: java.lang.Throwable -> L9a
            java.lang.Object r0 = kotlin.Result.b(r0)     // Catch: java.lang.Throwable -> L9a
            return r0
        L9a:
            r0 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.D
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.b(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Tr.a.l(Qr.k[], kotlin.coroutines.Continuation):java.lang.Object");
    }
}
