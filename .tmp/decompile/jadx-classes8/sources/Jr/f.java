package Jr;

import Ir.j;
import Kr.UserEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import uy0.i;

/* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00110\fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0010J$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00130\fH\u0096@¢\u0006\u0004\b\u0014\u0010\u0010J$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\fH\u0096@¢\u0006\u0004\b\u0016\u0010\u0010J \u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001c\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\f0\bH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\f0\bH\u0096@¢\u0006\u0004\b\u001e\u0010\u001dJ\u001c\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\f0\bH\u0096@¢\u0006\u0004\b \u0010\u001dJ\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\"\u001a\u00020!H\u0096@¢\u0006\u0004\b#\u0010$J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010&\u001a\u00020%H\u0096@¢\u0006\u0004\b'\u0010(J\u001b\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\f0)H\u0016¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\f0)H\u0016¢\u0006\u0004\b,\u0010+J\u001c\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\f0\bH\u0096@¢\u0006\u0004\b-\u0010\u001dJ\u001c\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\f0\bH\u0096@¢\u0006\u0004\b.\u0010\u001dJ\u001b\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\f0)H\u0016¢\u0006\u0004\b/\u0010+J\u001b\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\f0)H\u0016¢\u0006\u0004\b0\u0010+J \u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b1\u0010\u001bJ*\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\f0\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\fH\u0096@¢\u0006\u0004\b3\u0010\u0010J)\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\f0)2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\fH\u0016¢\u0006\u0004\b4\u00105JJ\u00109\u001a.\u0012*\u0012(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0017\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u000107j\n\u0012\u0004\u0012\u00020\u0017\u0018\u0001`8060\f0\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\fH\u0096@¢\u0006\u0004\b9\u0010\u0010J\u001c\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\f0\bH\u0096@¢\u0006\u0004\b:\u0010\u001dJ:\u0010=\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0017\u0012\b\u0012\u00060;j\u0002`<060\f0\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\fH\u0096@¢\u0006\u0004\b=\u0010\u0010J \u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b>\u0010\u001bJ\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0)2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b?\u0010@J*\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\f0\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\fH\u0096@¢\u0006\u0004\bA\u0010\u0010J)\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\f0)2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\fH\u0016¢\u0006\u0004\bB\u00105J \u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\bD\u0010\u001bJ \u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\bE\u0010\u001bJ\u0016\u0010F\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\bF\u0010\u001dJ\u0016\u0010G\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\bG\u0010\u001dJ$\u0010H\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\fH\u0096@¢\u0006\u0004\bH\u0010\u0010J*\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\f0\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\fH\u0096@¢\u0006\u0004\bI\u0010\u0010J$\u0010K\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00170\fH\u0096@¢\u0006\u0004\bK\u0010\u0010J\u001e\u0010M\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010L\u001a\u00020\u0017H\u0096@¢\u0006\u0004\bM\u0010\u001bJ(\u0010O\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010N\u001a\u0004\u0018\u00010\u0019H\u0096@¢\u0006\u0004\bO\u0010PJ$\u0010Q\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\fH\u0096@¢\u0006\u0004\bQ\u0010\u0010J,\u0010S\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\u0006\u0010R\u001a\u00020CH\u0096@¢\u0006\u0004\bS\u0010TJ2\u0010W\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010U\u001a\u0004\u0018\u00010\u00192\b\u0010V\u001a\u0004\u0018\u00010\u0019H\u0096@¢\u0006\u0004\bW\u0010XJ,\u0010Z\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\u0006\u0010Y\u001a\u00020\u0017H\u0096@¢\u0006\u0004\bZ\u0010[J&\u0010]\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\\\u001a\u00020CH\u0096@¢\u0006\u0004\b]\u0010^J(\u0010`\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010_\u001a\u0004\u0018\u00010\u0019H\u0096@¢\u0006\u0004\b`\u0010PJ,\u0010b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\u0006\u0010a\u001a\u00020CH\u0096@¢\u0006\u0004\bb\u0010TJ,\u0010c\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\u0006\u0010L\u001a\u00020\u0017H\u0096@¢\u0006\u0004\bc\u0010[J,\u0010d\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\u0006\u0010L\u001a\u00020\u0017H\u0096@¢\u0006\u0004\bd\u0010[J2\u0010h\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010e\u001a\u00020\u00172\b\u0010f\u001a\u0004\u0018\u00010\u00192\b\u0010g\u001a\u0004\u0018\u00010\u0019H\u0096@¢\u0006\u0004\bh\u0010XJ,\u0010k\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\u0006\u0010j\u001a\u00020iH\u0096@¢\u0006\u0004\bk\u0010lJ&\u0010n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010m\u001a\u00020\u0017H\u0096@¢\u0006\u0004\bn\u0010oJ&\u0010q\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010p\u001a\u00020CH\u0096@¢\u0006\u0004\bq\u0010^J$\u0010r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\fH\u0096@¢\u0006\u0004\br\u0010\u0010J$\u0010t\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020s0\fH\u0096@¢\u0006\u0004\bt\u0010\u0010J$\u0010v\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020u0\fH\u0096@¢\u0006\u0004\bv\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010wR\u0014\u0010x\u001a\u00020i8\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010G¨\u0006y"}, d2 = {"LJr/f;", "LJr/e;", "LIr/j;", "userDao", "<init>", "(LIr/j;)V", "LQr/n;", "model", "Lkotlin/Result;", "", "j", "(LQr/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "LQr/o$a;", "models", "R", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQr/p;", "U", "LQr/q;", "A", "LQr/r;", "x", "", "id", "", "D", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Y", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M", "LKr/d;", "h0", "LQr/j;", "profileFetchedUserUpdateModel", "K", "(LQr/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQr/l;", "profileSeenUserUpdateModel", "z", "(LQr/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "c", "()Luy0/g;", "h", "T", "c0", "d", "b", "b0", "ids", "a0", "g", "(Ljava/util/List;)Luy0/g;", "Lkotlin/Pair;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "v", "e0", "LQr/w;", "Lcom/kakao/talk/core/user/domain/local/model/Relation;", "L", "H", "a", "(J)Luy0/g;", "d0", "e", "", "S", "F", "B", "I", "P", "s", "userIds", "g0", "timeStamp", "i", "accessPermit", "X", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "N", "isBrandNew", "t", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contactName", "phoneticName", "y", "(JLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createdAt", "f", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isFavorite", "G", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "friendNickname", "C", "isHidden", "E", "u", "O", "userId", "phoneNumber", "rawPhoneNumber", "Z", "", "relation", "W", "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screenToken", "Q", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSuspectedImposter", "f0", "w", "LQr/i;", "V", "LQr/h;", "J", "LIr/j;", "SQLITE_HALF_VARIABLE_NUMBER", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final j userDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int SQLITE_HALF_VARIABLE_NUMBER;

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {371}, m = "setOffBrandNewBeforeTime-gIAlu-s")
    public static final class A extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public A(Continuation<? super A> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objI = f.this.i(0L, this);
            return objI == rx0.a.f() ? objI : Result.a(objI);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {377}, m = "updateAccessPermit-0E7RQCE")
    public static final class B extends ContinuationImpl {
        public long C;
        public /* synthetic */ Object D;
        public int F;

        public B(Continuation<? super B> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            Object objX = f.this.X(0L, null, this);
            return objX == rx0.a.f() ? objX : Result.a(objX);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {385}, m = "updateBlock-gIAlu-s")
    public static final class C extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C(Continuation<? super C> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objN = f.this.N(null, this);
            return objN == rx0.a.f() ? objN : Result.a(objN);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {391}, m = "updateBrandNew-0E7RQCE")
    public static final class D extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public D(Continuation<? super D> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objT = f.this.t(null, false, this);
            return objT == rx0.a.f() ? objT : Result.a(objT);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {410}, m = "updateContactNameAndPhoneticName-BWLJW6A")
    public static final class E extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public E(Continuation<? super E> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objY = f.this.y(0L, null, null, this);
            return objY == rx0.a.f() ? objY : Result.a(objY);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {416}, m = "updateCreatedAt-0E7RQCE")
    public static final class F extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public F(Continuation<? super F> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objF = f.this.f(null, 0L, this);
            return objF == rx0.a.f() ? objF : Result.a(objF);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {422}, m = "updateFavorite-0E7RQCE")
    public static final class G extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public G(Continuation<? super G> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objG = f.this.G(0L, false, this);
            return objG == rx0.a.f() ? objG : Result.a(objG);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {431}, m = "updateFriendNickname-0E7RQCE")
    public static final class H extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public H(Continuation<? super H> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objC = f.this.C(0L, null, this);
            return objC == rx0.a.f() ? objC : Result.a(objC);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {437}, m = "updateHidden-0E7RQCE")
    public static final class I extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public I(Continuation<? super I> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objE = f.this.E(null, false, this);
            return objE == rx0.a.f() ? objE : Result.a(objE);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {449}, m = "updateNewBadgeSeenAt-0E7RQCE")
    public static final class J extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public J(Continuation<? super J> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objU = f.this.u(null, 0L, this);
            return objU == rx0.a.f() ? objU : Result.a(objU);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {455}, m = "updateNewBadgeUpdatedAt-0E7RQCE")
    public static final class K extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public K(Continuation<? super K> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objO = f.this.O(null, 0L, this);
            return objO == rx0.a.f() ? objO : Result.a(objO);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {465}, m = "updatePhoneNumber-BWLJW6A")
    public static final class L extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public L(Continuation<? super L> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objZ = f.this.Z(0L, null, null, this);
            return objZ == rx0.a.f() ? objZ : Result.a(objZ);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {471}, m = "updateRelations-0E7RQCE")
    public static final class M extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public M(Continuation<? super M> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objW = f.this.W(null, 0, this);
            return objW == rx0.a.f() ? objW : Result.a(objW);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {477}, m = "updateScreenToken-0E7RQCE")
    public static final class N extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public N(Continuation<? super N> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objQ = f.this.Q(0L, 0L, this);
            return objQ == rx0.a.f() ? objQ : Result.a(objQ);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {486}, m = "updateSuspectedImposter-0E7RQCE")
    public static final class O extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public O(Continuation<? super O> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objF0 = f.this.f0(0L, false, this);
            return objF0 == rx0.a.f() ? objF0 : Result.a(objF0);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {492}, m = "updateUnknown-gIAlu-s")
    public static final class P extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public P(Continuation<? super P> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objW = f.this.w(null, this);
            return objW == rx0.a.f() ? objW : Result.a(objW);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {115}, m = "updateUserByProfileFetch-gIAlu-s")
    public static final class Q extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public Q(Continuation<? super Q> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objK = f.this.K(null, this);
            return objK == rx0.a.f() ? objK : Result.a(objK);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {134}, m = "updateUserByProfileSeen-gIAlu-s")
    public static final class R extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public R(Continuation<? super R> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objZ = f.this.z(null, this);
            return objZ == rx0.a.f() ? objZ : Result.a(objZ);
        }
    }

    /* JADX INFO: renamed from: Jr.f$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {29}, m = "addExpertUser-gIAlu-s")
    public static final class C0780a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0780a(Continuation<? super C0780a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objJ = f.this.j(null, this);
            return objJ == rx0.a.f() ? objJ : Result.a(objJ);
        }
    }

    /* JADX INFO: renamed from: Jr.f$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {53}, m = "addOrUpdateUsers-gIAlu-s")
    public static final class C0781b extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0781b(Continuation<? super C0781b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objR = f.this.R(null, this);
            return objR == rx0.a.f() ? objR : Result.a(objR);
        }
    }

    /* JADX INFO: renamed from: Jr.f$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {59}, m = "addOrUpdateUsersFromChatData-gIAlu-s")
    public static final class C0782c extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0782c(Continuation<? super C0782c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objU = f.this.U(null, this);
            return objU == rx0.a.f() ? objU : Result.a(objU);
        }
    }

    /* JADX INFO: renamed from: Jr.f$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {65}, m = "addOrUpdateUsersFromChatInfo-gIAlu-s")
    public static final class C0783d extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0783d(Continuation<? super C0783d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objA = f.this.A(null, this);
            return objA == rx0.a.f() ? objA : Result.a(objA);
        }
    }

    /* JADX INFO: renamed from: Jr.f$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {71}, m = "addOrUpdateUsersFromMember-gIAlu-s")
    public static final class C0784e extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0784e(Continuation<? super C0784e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objX = f.this.x(null, this);
            return objX == rx0.a.f() ? objX : Result.a(objX);
        }
    }

    /* JADX INFO: renamed from: Jr.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {89}, m = "getAllDeactivateIds-IoAF18A")
    public static final class C0068f extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0068f(Continuation<? super C0068f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objY = f.this.Y(this);
            return objY == rx0.a.f() ? objY : Result.a(objY);
        }
    }

    /* JADX INFO: renamed from: Jr.f$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {101}, m = "getAllFriendIds-IoAF18A")
    public static final class C0785g extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0785g(Continuation<? super C0785g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objM = f.this.M(this);
            return objM == rx0.a.f() ? objM : Result.a(objM);
        }
    }

    /* JADX INFO: renamed from: Jr.f$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {107}, m = "getAllFriends-IoAF18A")
    public static final class C0786h extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0786h(Continuation<? super C0786h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objH0 = f.this.h0(this);
            return objH0 == rx0.a.f() ? objH0 : Result.a(objH0);
        }
    }

    /* JADX INFO: renamed from: Jr.f$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {179}, m = "getAllSuspendedIds-IoAF18A")
    public static final class C0787i extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0787i(Continuation<? super C0787i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objT = f.this.T(this);
            return objT == rx0.a.f() ? objT : Result.a(objT);
        }
    }

    /* JADX INFO: renamed from: Jr.f$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {191}, m = "getAllUsers-IoAF18A")
    public static final class C0788j extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0788j(Continuation<? super C0788j> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objC0 = f.this.c0(this);
            return objC0 == rx0.a.f() ? objC0 : Result.a(objC0);
        }
    }

    /* JADX INFO: renamed from: Jr.f$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {209}, m = "getFriend-gIAlu-s")
    public static final class C0789k extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0789k(Continuation<? super C0789k> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objB0 = f.this.b0(0L, this);
            return objB0 == rx0.a.f() ? objB0 : Result.a(objB0);
        }
    }

    /* JADX INFO: renamed from: Jr.f$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {215}, m = "getFriends-gIAlu-s")
    public static final class C0790l extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0790l(Continuation<? super C0790l> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objA0 = f.this.a0(null, this);
            return objA0 == rx0.a.f() ? objA0 : Result.a(objA0);
        }
    }

    /* JADX INFO: renamed from: Jr.f$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {231}, m = "getInvolvedChatIdsWithIds-gIAlu-s")
    public static final class C0791m extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0791m(Continuation<? super C0791m> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objV = f.this.v(null, this);
            return objV == rx0.a.f() ? objV : Result.a(objV);
        }
    }

    /* JADX INFO: renamed from: Jr.f$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {239}, m = "getNonFriendIdsIfNotInvolvedChat-IoAF18A")
    public static final class C0792n extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0792n(Continuation<? super C0792n> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objE0 = f.this.e0(this);
            return objE0 == rx0.a.f() ? objE0 : Result.a(objE0);
        }
    }

    /* JADX INFO: renamed from: Jr.f$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {245}, m = "getRelationWithIds-gIAlu-s")
    public static final class C0793o extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0793o(Continuation<? super C0793o> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objL = f.this.L(null, this);
            return objL == rx0.a.f() ? objL : Result.a(objL);
        }
    }

    /* JADX INFO: renamed from: Jr.f$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {257}, m = "getUser-gIAlu-s")
    public static final class C0794p extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0794p(Continuation<? super C0794p> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objH = f.this.H(0L, this);
            return objH == rx0.a.f() ? objH : Result.a(objH);
        }
    }

    /* JADX INFO: renamed from: Jr.f$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {277}, m = "getUsers-gIAlu-s")
    public static final class C0795q extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0795q(Continuation<? super C0795q> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objD0 = f.this.d0(null, this);
            return objD0 == rx0.a.f() ? objD0 : Result.a(objD0);
        }
    }

    /* JADX INFO: renamed from: Jr.f$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {305}, m = "isHidden-gIAlu-s")
    public static final class C0796r extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0796r(Continuation<? super C0796r> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objS = f.this.S(0L, this);
            return objS == rx0.a.f() ? objS : Result.a(objS);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {311}, m = "isMemorial-gIAlu-s")
    public static final class s extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public s(Continuation<? super s> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objF = f.this.F(0L, this);
            return objF == rx0.a.f() ? objF : Result.a(objF);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {504}, m = "partialUpdateNewBadgeUpdatedAt-gIAlu-s")
    public static final class t extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public t(Continuation<? super t> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objJ = f.this.J(null, this);
            return objJ == rx0.a.f() ? objJ : Result.a(objJ);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {498}, m = "partialUpdateUsers-gIAlu-s")
    public static final class u extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public u(Continuation<? super u> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objV = f.this.V(null, this);
            return objV == rx0.a.f() ? objV : Result.a(objV);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {335}, m = "removeAllContactNameAndPhoneticNames-IoAF18A")
    public static final class v extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public v(Continuation<? super v> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objB = f.this.B(this);
            return objB == rx0.a.f() ? objB : Result.a(objB);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {341}, m = "removeAllUsers-IoAF18A")
    public static final class w extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public w(Continuation<? super w> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objI = f.this.I(this);
            return objI == rx0.a.f() ? objI : Result.a(objI);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {347}, m = "removeContactNameAndPhoneticNames-gIAlu-s")
    public static final class x extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public x(Continuation<? super x> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objP = f.this.P(null, this);
            return objP == rx0.a.f() ? objP : Result.a(objP);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {359}, m = "removeUsersIfNotInvolvedChat-gIAlu-s")
    public static final class y extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public y(Continuation<? super y> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objS = f.this.s(null, this);
            return objS == rx0.a.f() ? objS : Result.a(objS);
        }
    }

    /* JADX INFO: compiled from: UserLocalDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.local.datasource.UserLocalDataSourceImpl", f = "UserLocalDataSourceImpl.kt", l = {365}, m = "setHiddenAndResetFavorite-gIAlu-s")
    public static final class z extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public z(Continuation<? super z> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objG0 = f.this.g0(null, this);
            return objG0 == rx0.a.f() ? objG0 : Result.a(objG0);
        }
    }

    public f(j jVar) {
        Intrinsics.j(jVar, "userDao");
        this.userDao = jVar;
        this.SQLITE_HALF_VARIABLE_NUMBER = 500;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object A(java.util.List<Qr.UserAddOrUpdateModelFromChatInfo> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.f.C0783d
            if (r0 == 0) goto L13
            r0 = r6
            Jr.f$d r0 = (Jr.f.C0783d) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$d r0 = new Jr.f$d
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.w0(r5, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.A(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object B(kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Jr.f.v
            if (r0 == 0) goto L13
            r0 = r5
            Jr.f$v r0 = (Jr.f.v) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$v r0 = new Jr.f$v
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.q0(r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.B(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object C(long r5, java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof Jr.f.H
            if (r0 == 0) goto L13
            r0 = r8
            Jr.f$H r0 = (Jr.f.H) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$H r0 = new Jr.f$H
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.k(r5, r7, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.C(long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Jr.e
    public Object D(long j, Continuation<? super Result<String>> continuation) {
        try {
            Result.Companion companion = Result.D;
            return Result.b(this.userDao.S(j));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            return Result.b(ResultKt.a(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object E(java.util.List<java.lang.Long> r5, boolean r6, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Jr.f.I
            if (r0 == 0) goto L13
            r0 = r7
            Jr.f$I r0 = (Jr.f.I) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$I r0 = new Jr.f$I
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.A(r5, r6, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.E(java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object F(long r5, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.Boolean>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Jr.f.s
            if (r0 == 0) goto L13
            r0 = r7
            Jr.f$s r0 = (Jr.f.s) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$s r0 = new Jr.f$s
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r7 = r4.B(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r7 != r1) goto L41
            return r1
        L41:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r7)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.F(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object G(long r5, boolean r7, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof Jr.f.G
            if (r0 == 0) goto L13
            r0 = r8
            Jr.f$G r0 = (Jr.f.G) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$G r0 = new Jr.f$G
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.H(r5, r7, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.G(long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object H(long r5, kotlin.coroutines.Continuation<? super kotlin.Result<Kr.UserEntity>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Jr.f.C0794p
            if (r0 == 0) goto L13
            r0 = r7
            Jr.f$p r0 = (Jr.f.C0794p) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$p r0 = new Jr.f$p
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r7 = r4.z(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r7 != r1) goto L41
            return r1
        L41:
            Kr.d r7 = (Kr.UserEntity) r7     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r7)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.H(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object I(kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Jr.f.w
            if (r0 == 0) goto L13
            r0 = r5
            Jr.f$w r0 = (Jr.f.w) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$w r0 = new Jr.f$w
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.o0(r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.I(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object J(java.util.List<Qr.PartialUpdateNewBadgeUpdateAtModel> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.f.t
            if (r0 == 0) goto L13
            r0 = r6
            Jr.f$t r0 = (Jr.f.t) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$t r0 = new Jr.f$t
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L5a
            goto L53
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L5a
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L5a
            java.util.Collection r5 = (java.util.Collection) r5     // Catch: java.lang.Throwable -> L5a
            r6 = 0
            Qr.h[] r6 = new Qr.PartialUpdateNewBadgeUpdateAtModel[r6]     // Catch: java.lang.Throwable -> L5a
            java.lang.Object[] r5 = r5.toArray(r6)     // Catch: java.lang.Throwable -> L5a
            Qr.h[] r5 = (Qr.PartialUpdateNewBadgeUpdateAtModel[]) r5     // Catch: java.lang.Throwable -> L5a
            int r6 = r5.length     // Catch: java.lang.Throwable -> L5a
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r6)     // Catch: java.lang.Throwable -> L5a
            Qr.h[] r5 = (Qr.PartialUpdateNewBadgeUpdateAtModel[]) r5     // Catch: java.lang.Throwable -> L5a
            r0.E = r3     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r4 = r4.Y(r5, r0)     // Catch: java.lang.Throwable -> L5a
            if (r4 != r1) goto L53
            return r1
        L53:
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L5a
            return r4
        L5a:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.J(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object K(Qr.ProfileFetchedUserUpdateModel r19, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r20
            boolean r2 = r1 instanceof Jr.f.Q
            if (r2 == 0) goto L17
            r2 = r1
            Jr.f$Q r2 = (Jr.f.Q) r2
            int r3 = r2.E
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.E = r3
            goto L1c
        L17:
            Jr.f$Q r2 = new Jr.f$Q
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.C
            java.lang.Object r3 = rx0.a.f()
            int r4 = r2.E
            r5 = 1
            if (r4 == 0) goto L35
            if (r4 != r5) goto L2d
            kotlin.ResultKt.b(r1)     // Catch: java.lang.Throwable -> L8b
            goto L84
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L35:
            kotlin.ResultKt.b(r1)
            kotlin.Result$Companion r1 = kotlin.Result.D     // Catch: java.lang.Throwable -> L8b
            Ir.j r0 = r0.userDao     // Catch: java.lang.Throwable -> L8b
            long r6 = r19.getUserId()     // Catch: java.lang.Throwable -> L8b
            r7 = r6
            java.lang.String r6 = r19.getNickname()     // Catch: java.lang.Throwable -> L8b
            r8 = r7
            java.lang.String r7 = r19.getStatusMessage()     // Catch: java.lang.Throwable -> L8b
            r9 = r8
            java.lang.String r8 = r19.getProfileImageUrl()     // Catch: java.lang.Throwable -> L8b
            r10 = r9
            java.lang.String r9 = r19.getFullProfileImageUrl()     // Catch: java.lang.Throwable -> L8b
            r11 = r10
            java.lang.String r10 = r19.getOriginalProfileImageUrl()     // Catch: java.lang.Throwable -> L8b
            r12 = r11
            boolean r11 = r19.getIsMemorial()     // Catch: java.lang.Throwable -> L8b
            r13 = r12
            boolean r12 = r19.getVerifiedCreator()     // Catch: java.lang.Throwable -> L8b
            r15 = r13
            long r13 = r19.getScreenToken()     // Catch: java.lang.Throwable -> L8b
            r16 = r15
            boolean r15 = r19.getIsSuspended()     // Catch: java.lang.Throwable -> L8b
            boolean r1 = r19.getIsSuspectedImpostor()     // Catch: java.lang.Throwable -> L8b
            r2.E = r5     // Catch: java.lang.Throwable -> L8b
            r4 = r3
            r3 = r0
            r0 = r4
            r4 = r16
            r16 = r1
            r17 = r2
            java.lang.Object r1 = r3.O(r4, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17)     // Catch: java.lang.Throwable -> L8b
            if (r1 != r0) goto L84
            return r0
        L84:
            kotlin.Unit r0 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r0 = kotlin.Result.b(r0)     // Catch: java.lang.Throwable -> L8b
            return r0
        L8b:
            r0 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.D
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.b(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.K(Qr.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object L(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<? extends kotlin.Pair<java.lang.Long, ? extends Qr.w>>>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.f.C0793o
            if (r0 == 0) goto L13
            r0 = r6
            Jr.f$o r0 = (Jr.f.C0793o) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$o r0 = new Jr.f$o
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L7d
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L7d
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L7d
            r0.E = r3     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r6 = r4.D0(r5, r0)     // Catch: java.lang.Throwable -> L7d
            if (r6 != r1) goto L41
            return r1
        L41:
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.lang.Throwable -> L7d
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7d
            r5 = 10
            int r5 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r6, r5)     // Catch: java.lang.Throwable -> L7d
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L7d
            java.util.Iterator r5 = r6.iterator()     // Catch: java.lang.Throwable -> L7d
        L52:
            boolean r6 = r5.hasNext()     // Catch: java.lang.Throwable -> L7d
            if (r6 == 0) goto L78
            java.lang.Object r6 = r5.next()     // Catch: java.lang.Throwable -> L7d
            Ir.g r6 = (Ir.RelationWithId) r6     // Catch: java.lang.Throwable -> L7d
            long r0 = r6.getId()     // Catch: java.lang.Throwable -> L7d
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.e(r0)     // Catch: java.lang.Throwable -> L7d
            Qr.w$a r1 = Qr.w.INSTANCE     // Catch: java.lang.Throwable -> L7d
            int r6 = r6.getRelation()     // Catch: java.lang.Throwable -> L7d
            Qr.w r6 = r1.a(r6)     // Catch: java.lang.Throwable -> L7d
            kotlin.Pair r6 = kotlin.TuplesKt.a(r0, r6)     // Catch: java.lang.Throwable -> L7d
            r4.add(r6)     // Catch: java.lang.Throwable -> L7d
            goto L52
        L78:
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L7d
            return r4
        L7d:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.L(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object M(kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<java.lang.Long>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Jr.f.C0785g
            if (r0 == 0) goto L13
            r0 = r5
            Jr.f$g r0 = (Jr.f.C0785g) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$g r0 = new Jr.f$g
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r5 = r4.x(r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.M(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object N(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.f.C
            if (r0 == 0) goto L13
            r0 = r6
            Jr.f$C r0 = (Jr.f.C) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$C r0 = new Jr.f$C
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.u(r5, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.N(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object O(java.util.List<java.lang.Long> r5, long r6, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof Jr.f.K
            if (r0 == 0) goto L13
            r0 = r8
            Jr.f$K r0 = (Jr.f.K) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$K r0 = new Jr.f$K
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.F(r5, r6, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.O(java.util.List, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object P(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.f.x
            if (r0 == 0) goto L13
            r0 = r6
            Jr.f$x r0 = (Jr.f.x) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$x r0 = new Jr.f$x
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.n0(r5, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.P(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object Q(long r5, long r7, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof Jr.f.N
            if (r0 == 0) goto L14
            r0 = r9
            Jr.f$N r0 = (Jr.f.N) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            Jr.f$N r0 = new Jr.f$N
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r0 = r9.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r9.E
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.b(r0)     // Catch: java.lang.Throwable -> L4a
            goto L43
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.b(r0)
            kotlin.Result$Companion r0 = kotlin.Result.D     // Catch: java.lang.Throwable -> L4a
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L4a
            r9.E = r3     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r4 = r4.i(r5, r7, r9)     // Catch: java.lang.Throwable -> L4a
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L4a
            return r4
        L4a:
            r0 = move-exception
            r4 = r0
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.Q(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object R(java.util.List<Qr.UserAddOrUpdateModel.User> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.f.C0781b
            if (r0 == 0) goto L13
            r0 = r6
            Jr.f$b r0 = (Jr.f.C0781b) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$b r0 = new Jr.f$b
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.G(r5, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.R(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object S(long r5, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.Boolean>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Jr.f.C0796r
            if (r0 == 0) goto L13
            r0 = r7
            Jr.f$r r0 = (Jr.f.C0796r) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$r r0 = new Jr.f$r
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r7 = r4.E(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r7 != r1) goto L41
            return r1
        L41:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r7)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.S(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object T(kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<java.lang.Long>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Jr.f.C0787i
            if (r0 == 0) goto L13
            r0 = r5
            Jr.f$i r0 = (Jr.f.C0787i) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$i r0 = new Jr.f$i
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r5 = r4.q(r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.T(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object U(java.util.List<Qr.UserAddOrUpdateModelFromChatData> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.f.C0782c
            if (r0 == 0) goto L13
            r0 = r6
            Jr.f$c r0 = (Jr.f.C0782c) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$c r0 = new Jr.f$c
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.N(r5, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.U(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object V(java.util.List<Qr.PartialUpdateUserModel> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.f.u
            if (r0 == 0) goto L13
            r0 = r6
            Jr.f$u r0 = (Jr.f.u) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$u r0 = new Jr.f$u
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L5a
            goto L53
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L5a
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L5a
            java.util.Collection r5 = (java.util.Collection) r5     // Catch: java.lang.Throwable -> L5a
            r6 = 0
            Qr.i[] r6 = new Qr.PartialUpdateUserModel[r6]     // Catch: java.lang.Throwable -> L5a
            java.lang.Object[] r5 = r5.toArray(r6)     // Catch: java.lang.Throwable -> L5a
            Qr.i[] r5 = (Qr.PartialUpdateUserModel[]) r5     // Catch: java.lang.Throwable -> L5a
            int r6 = r5.length     // Catch: java.lang.Throwable -> L5a
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r6)     // Catch: java.lang.Throwable -> L5a
            Qr.i[] r5 = (Qr.PartialUpdateUserModel[]) r5     // Catch: java.lang.Throwable -> L5a
            r0.E = r3     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r4 = r4.k0(r5, r0)     // Catch: java.lang.Throwable -> L5a
            if (r4 != r1) goto L53
            return r1
        L53:
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L5a
            return r4
        L5a:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.V(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object W(java.util.List<java.lang.Long> r5, int r6, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Jr.f.M
            if (r0 == 0) goto L13
            r0 = r7
            Jr.f$M r0 = (Jr.f.M) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$M r0 = new Jr.f$M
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.R(r5, r6, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.W(java.util.List, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object X(long r5, java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof Jr.f.B
            if (r0 == 0) goto L13
            r0 = r8
            Jr.f$B r0 = (Jr.f.B) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            Jr.f$B r0 = new Jr.f$B
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            long r5 = r0.C
            kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L70
            goto L45
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.D     // Catch: java.lang.Throwable -> L70
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L70
            r0.C = r5     // Catch: java.lang.Throwable -> L70
            r0.F = r3     // Catch: java.lang.Throwable -> L70
            java.lang.Object r8 = r4.I(r5, r7, r0)     // Catch: java.lang.Throwable -> L70
            if (r8 != r1) goto L45
            return r1
        L45:
            java.lang.Number r8 = (java.lang.Number) r8     // Catch: java.lang.Throwable -> L70
            int r4 = r8.intValue()     // Catch: java.lang.Throwable -> L70
            if (r4 == 0) goto L54
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L70
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L70
            return r4
        L54:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L70
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L70
            r7.<init>()     // Catch: java.lang.Throwable -> L70
            java.lang.String r8 = "userid: "
            r7.append(r8)     // Catch: java.lang.Throwable -> L70
            r7.append(r5)     // Catch: java.lang.Throwable -> L70
            java.lang.String r5 = " is not found in user db."
            r7.append(r5)     // Catch: java.lang.Throwable -> L70
            java.lang.String r5 = r7.toString()     // Catch: java.lang.Throwable -> L70
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L70
            throw r4     // Catch: java.lang.Throwable -> L70
        L70:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.X(long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object Y(kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<java.lang.Long>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Jr.f.C0068f
            if (r0 == 0) goto L13
            r0 = r5
            Jr.f$f r0 = (Jr.f.C0068f) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$f r0 = new Jr.f$f
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r5)     // Catch: java.lang.Throwable -> L4e
            goto L47
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r5)
            kotlin.Result$Companion r5 = kotlin.Result.D     // Catch: java.lang.Throwable -> L4e
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L4e
            Qr.w r5 = Qr.w.Deactivated     // Catch: java.lang.Throwable -> L4e
            int r5 = r5.getValue()     // Catch: java.lang.Throwable -> L4e
            r0.E = r3     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r5 = r4.c0(r5, r0)     // Catch: java.lang.Throwable -> L4e
            if (r5 != r1) goto L47
            return r1
        L47:
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r4 = kotlin.Result.b(r5)     // Catch: java.lang.Throwable -> L4e
            return r4
        L4e:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.Y(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object Z(long r5, java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof Jr.f.L
            if (r0 == 0) goto L14
            r0 = r9
            Jr.f$L r0 = (Jr.f.L) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            Jr.f$L r0 = new Jr.f$L
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r0 = r9.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r9.E
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.b(r0)     // Catch: java.lang.Throwable -> L4a
            goto L43
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.b(r0)
            kotlin.Result$Companion r0 = kotlin.Result.D     // Catch: java.lang.Throwable -> L4a
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L4a
            r9.E = r3     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r4 = r4.p(r5, r7, r8, r9)     // Catch: java.lang.Throwable -> L4a
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L4a
            return r4
        L4a:
            r0 = move-exception
            r4 = r0
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.Z(long, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Jr.e
    public uy0.g<UserEntity> a(long id) {
        return i.v(this.userDao.a(id));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a0(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<Kr.UserEntity>>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.f.C0790l
            if (r0 == 0) goto L13
            r0 = r6
            Jr.f$l r0 = (Jr.f.C0790l) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$l r0 = new Jr.f$l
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r6 = r4.n(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r6 != r1) goto L41
            return r1
        L41:
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r6)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.a0(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Jr.e
    public uy0.g<List<Long>> b() {
        return this.userDao.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b0(long r5, kotlin.coroutines.Continuation<? super kotlin.Result<Kr.UserEntity>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Jr.f.C0789k
            if (r0 == 0) goto L13
            r0 = r7
            Jr.f$k r0 = (Jr.f.C0789k) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$k r0 = new Jr.f$k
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r7 = r4.f(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r7 != r1) goto L41
            return r1
        L41:
            Kr.d r7 = (Kr.UserEntity) r7     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r7)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.b0(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Jr.e
    public uy0.g<List<UserEntity>> c() {
        return i.v(this.userDao.c());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c0(kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<Kr.UserEntity>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Jr.f.C0788j
            if (r0 == 0) goto L13
            r0 = r5
            Jr.f$j r0 = (Jr.f.C0788j) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$j r0 = new Jr.f$j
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r5 = r4.B0(r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.c0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Jr.e
    public uy0.g<List<Long>> d() {
        return this.userDao.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d0(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<Kr.UserEntity>>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.f.C0795q
            if (r0 == 0) goto L13
            r0 = r6
            Jr.f$q r0 = (Jr.f.C0795q) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$q r0 = new Jr.f$q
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r6 = r4.D(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r6 != r1) goto L41
            return r1
        L41:
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r6)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.d0(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Jr.e
    public uy0.g<List<UserEntity>> e(List<Long> ids) {
        Intrinsics.j(ids, "ids");
        return i.v(this.userDao.e(ids));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e0(kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<java.lang.Long>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Jr.f.C0792n
            if (r0 == 0) goto L13
            r0 = r5
            Jr.f$n r0 = (Jr.f.C0792n) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$n r0 = new Jr.f$n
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r5 = r4.r(r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.e0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(java.util.List<java.lang.Long> r5, long r6, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof Jr.f.F
            if (r0 == 0) goto L13
            r0 = r8
            Jr.f$F r0 = (Jr.f.F) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$F r0 = new Jr.f$F
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.l(r5, r6, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.f(java.util.List, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f0(long r5, boolean r7, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof Jr.f.O
            if (r0 == 0) goto L13
            r0 = r8
            Jr.f$O r0 = (Jr.f.O) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$O r0 = new Jr.f$O
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.s0(r5, r7, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.f0(long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Jr.e
    public uy0.g<List<UserEntity>> g(List<Long> ids) {
        Intrinsics.j(ids, "ids");
        return i.v(this.userDao.g(ids));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g0(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.f.z
            if (r0 == 0) goto L13
            r0 = r6
            Jr.f$z r0 = (Jr.f.z) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$z r0 = new Jr.f$z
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.v(r5, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.g0(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Jr.e
    public uy0.g<List<UserEntity>> h() {
        return i.v(this.userDao.h());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h0(kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<Kr.UserEntity>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Jr.f.C0786h
            if (r0 == 0) goto L13
            r0 = r5
            Jr.f$h r0 = (Jr.f.C0786h) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$h r0 = new Jr.f$h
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r5 = r4.J(r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.h0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object i(long r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Jr.f.A
            if (r0 == 0) goto L13
            r0 = r7
            Jr.f$A r0 = (Jr.f.A) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$A r0 = new Jr.f$A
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.y(r5, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.i(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object j(Qr.UserAddModelFromExpertProfile r42, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r43) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.j(Qr.n, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object s(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<java.lang.Long>>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.f.y
            if (r0 == 0) goto L13
            r0 = r6
            Jr.f$y r0 = (Jr.f.y) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$y r0 = new Jr.f$y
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r6 = r4.g0(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r6 != r1) goto L41
            return r1
        L41:
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r6)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.s(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object t(java.util.List<java.lang.Long> r5, boolean r6, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Jr.f.D
            if (r0 == 0) goto L13
            r0 = r7
            Jr.f$D r0 = (Jr.f.D) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$D r0 = new Jr.f$D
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.m(r5, r6, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.t(java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object u(java.util.List<java.lang.Long> r5, long r6, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof Jr.f.J
            if (r0 == 0) goto L13
            r0 = r8
            Jr.f$J r0 = (Jr.f.J) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$J r0 = new Jr.f$J
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.t(r5, r6, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.u(java.util.List, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object v(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<? extends kotlin.Pair<java.lang.Long, ? extends java.util.HashSet<java.lang.Long>>>>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.f.C0791m
            if (r0 == 0) goto L13
            r0 = r6
            Jr.f$m r0 = (Jr.f.C0791m) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$m r0 = new Jr.f$m
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L7f
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L7f
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L7f
            r0.E = r3     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r6 = r4.P(r5, r0)     // Catch: java.lang.Throwable -> L7f
            if (r6 != r1) goto L41
            return r1
        L41:
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.lang.Throwable -> L7f
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7f
            r5 = 10
            int r5 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r6, r5)     // Catch: java.lang.Throwable -> L7f
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L7f
            java.util.Iterator r5 = r6.iterator()     // Catch: java.lang.Throwable -> L7f
        L52:
            boolean r6 = r5.hasNext()     // Catch: java.lang.Throwable -> L7f
            if (r6 == 0) goto L7a
            java.lang.Object r6 = r5.next()     // Catch: java.lang.Throwable -> L7f
            Ir.f r6 = (Ir.InvolvedChatIdsWithId) r6     // Catch: java.lang.Throwable -> L7f
            long r0 = r6.getId()     // Catch: java.lang.Throwable -> L7f
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.e(r0)     // Catch: java.lang.Throwable -> L7f
            java.lang.String r6 = r6.getInvolvedChatIds()     // Catch: java.lang.Throwable -> L7f
            if (r6 == 0) goto L71
            java.util.HashSet r6 = Qr.v.a(r6)     // Catch: java.lang.Throwable -> L7f
            goto L72
        L71:
            r6 = 0
        L72:
            kotlin.Pair r6 = kotlin.TuplesKt.a(r0, r6)     // Catch: java.lang.Throwable -> L7f
            r4.add(r6)     // Catch: java.lang.Throwable -> L7f
            goto L52
        L7a:
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L7f
            return r4
        L7f:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.v(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object w(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.f.P
            if (r0 == 0) goto L13
            r0 = r6
            Jr.f$P r0 = (Jr.f.P) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$P r0 = new Jr.f$P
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.w(r5, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.w(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object x(java.util.List<Qr.UserAddOrUpdateModelFromMember> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Jr.f.C0784e
            if (r0 == 0) goto L13
            r0 = r6
            Jr.f$e r0 = (Jr.f.C0784e) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Jr.f$e r0 = new Jr.f$e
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
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.o(r5, r0)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.x(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object y(long r5, java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof Jr.f.E
            if (r0 == 0) goto L14
            r0 = r9
            Jr.f$E r0 = (Jr.f.E) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            Jr.f$E r0 = new Jr.f$E
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r0 = r9.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r9.E
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.b(r0)     // Catch: java.lang.Throwable -> L4a
            goto L43
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.b(r0)
            kotlin.Result$Companion r0 = kotlin.Result.D     // Catch: java.lang.Throwable -> L4a
            Ir.j r4 = r4.userDao     // Catch: java.lang.Throwable -> L4a
            r9.E = r3     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r4 = r4.C(r5, r7, r8, r9)     // Catch: java.lang.Throwable -> L4a
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L4a
            return r4
        L4a:
            r0 = move-exception
            r4 = r0
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.y(long, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // Jr.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object z(Qr.ProfileSeenUserUpdateModel r9, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof Jr.f.R
            if (r0 == 0) goto L14
            r0 = r10
            Jr.f$R r0 = (Jr.f.R) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            Jr.f$R r0 = new Jr.f$R
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r7.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r7.E
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.b(r10)     // Catch: java.lang.Throwable -> L54
            goto L4d
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.b(r10)
            kotlin.Result$Companion r10 = kotlin.Result.D     // Catch: java.lang.Throwable -> L54
            Ir.j r1 = r8.userDao     // Catch: java.lang.Throwable -> L54
            r8 = r2
            long r2 = r9.getUserId()     // Catch: java.lang.Throwable -> L54
            long r4 = r9.getNewBadgeSeenAt()     // Catch: java.lang.Throwable -> L54
            r7.E = r8     // Catch: java.lang.Throwable -> L54
            r6 = 0
            java.lang.Object r8 = r1.U(r2, r4, r6, r7)     // Catch: java.lang.Throwable -> L54
            if (r8 != r0) goto L4d
            return r0
        L4d:
            kotlin.Unit r8 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L54
            java.lang.Object r8 = kotlin.Result.b(r8)     // Catch: java.lang.Throwable -> L54
            return r8
        L54:
            r0 = move-exception
            r8 = r0
            kotlin.Result$Companion r9 = kotlin.Result.D
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.b(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Jr.f.z(Qr.l, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
