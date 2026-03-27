package com.kakao.talk.database;

import androidx.room.f;
import com.kakao.talk.database.MasterDatabase;
import com.kakao.talk.database.a;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ry0.C1439N;
import ry0.ThreadFactoryC1487c1;
import s5.s;

/* JADX INFO: compiled from: MasterDatabaseExecutor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0005*\u00020\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\r\u0010\fJ4\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R8\u0010\u0017\u001a&\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00130\u0013 \u0014*\u0012\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00130\u0013\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R8\u0010\u0019\u001a&\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00130\u0013 \u0014*\u0012\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00130\u0013\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/kakao/talk/database/a;", "", "<init>", "()V", "Ls5/s;", "T", "Ls5/s$a;", "e", "(Ls5/s$a;)Ls5/s$a;", "Lkotlin/Function0;", "block", "h", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "j", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "l", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/ThreadLocal;", "", "kotlin.jvm.PlatformType", "b", "Ljava/lang/ThreadLocal;", "isQueryThread", "c", "isTxThread", "Ljava/util/concurrent/ExecutorService;", "d", "Ljava/util/concurrent/ExecutorService;", "queryExecutor", "txExecutor", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final ThreadLocal<Boolean> isQueryThread;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final ThreadLocal<Boolean> isTxThread;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final ExecutorService queryExecutor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final ExecutorService txExecutor;
    public static final int f;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.kakao.talk.database.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MasterDatabaseExecutor.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", "T"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.MasterDatabaseExecutor$withTransaction$2", f = "MasterDatabaseExecutor.kt", l = {61}, m = "invokeSuspend")
    public static final class C0302a<T> extends SuspendLambda implements Function1<Continuation<? super T>, Object> {
        public int C;
        public final /* synthetic */ Function1<Continuation<? super T>, Object> D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0302a(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super C0302a> continuation) {
            super(1, continuation);
            this.D = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C0302a(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            Function1<Continuation<? super T>, Object> function1 = this.D;
            this.C = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == objF ? objF : objInvoke;
        }

        public final Object invoke(Continuation<? super T> continuation) {
            return create(continuation).invokeSuspend(Unit.a);
        }
    }

    static {
        ThreadLocal<Boolean> threadLocalWithInitial = ThreadLocal.withInitial(new Supplier() { // from class: Yr.J
            @Override // java.util.function.Supplier
            public final Object get() {
                return a.f();
            }
        });
        isQueryThread = threadLocalWithInitial;
        ThreadLocal<Boolean> threadLocalWithInitial2 = ThreadLocal.withInitial(new Supplier() { // from class: Yr.K
            @Override // java.util.function.Supplier
            public final Object get() {
                return a.g();
            }
        });
        isTxThread = threadLocalWithInitial2;
        Intrinsics.i(threadLocalWithInitial, "isQueryThread");
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2, new ThreadFactoryC1487c1("MasterDatabase-QueryExecutor", threadLocalWithInitial));
        Intrinsics.i(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        queryExecutor = executorServiceNewFixedThreadPool;
        Intrinsics.i(threadLocalWithInitial2, "isTxThread");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC1487c1("MasterDatabase-TransactionExecutor", threadLocalWithInitial2));
        Intrinsics.i(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        txExecutor = executorServiceNewSingleThreadExecutor;
        f = 8;
    }

    public static final Boolean f() {
        return Boolean.FALSE;
    }

    public static final Boolean g() {
        return Boolean.FALSE;
    }

    public static final Object i(Function0 function0) {
        return function0.invoke();
    }

    public static final Object k(Function0 function0) {
        return function0.invoke();
    }

    public final <T extends s> s.a<T> e(s.a<T> aVar) {
        Intrinsics.j(aVar, "<this>");
        return aVar.h(queryExecutor).i(txExecutor);
    }

    public final <T> T h(final Function0<? extends T> block) {
        Intrinsics.j(block, "block");
        if (Intrinsics.e(isQueryThread.get(), Boolean.TRUE) || MasterDatabase.INSTANCE.c().x()) {
            return (T) block.invoke();
        }
        Future<T> futureSubmit = queryExecutor.submit(new Callable() { // from class: Yr.L
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return a.i(block);
            }
        });
        Intrinsics.i(futureSubmit, "submit(...)");
        return (T) C1439N.b(futureSubmit);
    }

    public final <T> T j(final Function0<? extends T> block) {
        Intrinsics.j(block, "block");
        if (Intrinsics.e(isTxThread.get(), Boolean.TRUE) || MasterDatabase.INSTANCE.c().x()) {
            return (T) block.invoke();
        }
        Future<T> futureSubmit = txExecutor.submit(new Callable() { // from class: Yr.M
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return a.k(block);
            }
        });
        Intrinsics.i(futureSubmit, "submit(...)");
        return (T) C1439N.b(futureSubmit);
    }

    public final <T> Object l(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        MasterDatabase.Companion companion = MasterDatabase.INSTANCE;
        return companion.c().x() ? function1.invoke(continuation) : f.d(companion.c(), new C0302a(function1, null), continuation);
    }
}
