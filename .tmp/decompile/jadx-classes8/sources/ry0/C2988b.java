package ry0;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: ms.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SuspendIoTaskOpenLinkDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000H\u0086@¢\u0006\u0004\b\u000b\u0010\nJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\fH\u0086@¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lms/b;", "T", "", "Los/a;", "dao", "<init>", "(Los/a;)V", "t", "", "d", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Los/a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2988b<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final os.a<T> dao;

    /* JADX INFO: renamed from: ms.b$a */
    /* JADX INFO: compiled from: SuspendIoTaskOpenLinkDao.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lry0/M;", "", "<anonymous>", "(Lry0/M;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.openlink.dao.decorator.SuspendIoTaskOpenLinkDao$getAll$2", f = "SuspendIoTaskOpenLinkDao.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<ry0.M, Continuation<? super List<? extends T>>, Object> {
        public int C;
        public final /* synthetic */ C2988b<T> D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2988b<T> c2988b, Continuation<? super a> continuation) {
            super(2, continuation);
            this.D = c2988b;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return this.D.dao.getAll();
        }

        public final Object invoke(ry0.M m, Continuation<? super List<? extends T>> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: ms.b$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SuspendIoTaskOpenLinkDao.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.openlink.dao.decorator.SuspendIoTaskOpenLinkDao$update$2", f = "SuspendIoTaskOpenLinkDao.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2988b<T> D;
        public final /* synthetic */ T E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(C2988b<T> c2988b, T t, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = c2988b;
            this.E = t;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            this.D.dao.d(this.E);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: ms.b$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: SuspendIoTaskOpenLinkDao.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.openlink.dao.decorator.SuspendIoTaskOpenLinkDao$updateOrInsert$2", f = "SuspendIoTaskOpenLinkDao.kt", l = {}, m = "invokeSuspend")
    public static final class C2989c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C2988b<T> D;
        public final /* synthetic */ T E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2989c(C2988b<T> c2988b, T t, Continuation<? super C2989c> continuation) {
            super(2, continuation);
            this.D = c2988b;
            this.E = t;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2989c(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            this.D.dao.e(this.E);
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public C2988b(os.a<T> aVar) {
        Intrinsics.j(aVar, "dao");
        this.dao = aVar;
    }

    public final Object b(Continuation<? super List<? extends T>> continuation) {
        return i.g(d0.b(), new a(this, null), continuation);
    }

    public final Object c(T t, Continuation<? super Unit> continuation) {
        Object objG = i.g(d0.b(), new M(this, t, null), continuation);
        return objG == rx0.a.f() ? objG : Unit.a;
    }

    public final Object d(T t, Continuation<? super Unit> continuation) {
        Object objG = i.g(d0.b(), new C2989c(this, t, null), continuation);
        return objG == rx0.a.f() ? objG : Unit.a;
    }
}
