package Wt;

import Yt.CreateExpiringMediaItemParams;
import Yt.b;
import as.O;
import as.S;
import com.kakao.talk.database.SecondaryDatabase;
import cs.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import uy0.g;

/* JADX INFO: compiled from: ExpiringMediaAlarmLogDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J&\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u001d\u0010\u000bJ\u0018\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tH\u0086@¢\u0006\u0004\b!\u0010\u000bJ\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190\u0004¢\u0006\u0004\b\"\u0010\bR\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010$¨\u0006&"}, d2 = {"LWt/a;", "", "<init>", "()V", "Luy0/g;", "", "Las/S;", "h", "()Luy0/g;", "", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "id", "c", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcs/l;", "alarmLog", "f", "(Lcs/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LYt/a;", "paramsList", "", "g", "(JLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limit", "b", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "read", "j", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "i", "Las/O;", "Las/O;", "dao", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final O dao = SecondaryDatabase.INSTANCE.c().X();

    /* JADX INFO: renamed from: Wt.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.datasource.ExpiringMediaAlarmLogDataSource", f = "ExpiringMediaAlarmLogDataSource.kt", l = {47}, m = "hasUnreadAlarm")
    public static final class C0183a extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public C0183a(Continuation<? super C0183a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return a.this.e(this);
        }
    }

    public final Object a(Continuation<? super Unit> continuation) {
        Object objA = this.dao.a(continuation);
        return objA == rx0.a.f() ? objA : Unit.a;
    }

    public final Object b(int i, Continuation<? super Unit> continuation) {
        Object objC = this.dao.c(i, continuation);
        return objC == rx0.a.f() ? objC : Unit.a;
    }

    public final Object c(long j, Continuation<? super S> continuation) {
        return this.dao.d(j, continuation);
    }

    public final Object d(Continuation<? super Boolean> continuation) {
        return this.dao.h(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof Wt.a.C0183a
            if (r0 == 0) goto L13
            r0 = r7
            Wt.a$a r0 = (Wt.a.C0183a) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            Wt.a$a r0 = new Wt.a$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r6 = r0.C
            java.lang.Integer r6 = (java.lang.Integer) r6
            kotlin.ResultKt.b(r7)
            goto L51
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            kotlin.ResultKt.b(r7)
            as.O r6 = r6.dao
            uy0.g r6 = r6.g()
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.d(r3)
            r0.C = r7
            r0.F = r4
            java.lang.Object r6 = uy0.i.I(r6, r0)
            if (r6 != r1) goto L4e
            return r1
        L4e:
            r5 = r7
            r7 = r6
            r6 = r5
        L51:
            if (r7 != 0) goto L54
            goto L55
        L54:
            r6 = r7
        L55:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            if (r6 <= 0) goto L5e
            r3 = r4
        L5e:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Wt.a.e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object f(l lVar, Continuation<? super Long> continuation) {
        return this.dao.f(lVar, continuation);
    }

    public final Object g(long j, List<CreateExpiringMediaItemParams> list, Continuation<? super Unit> continuation) {
        O o = this.dao;
        List<CreateExpiringMediaItemParams> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(b.a((CreateExpiringMediaItemParams) it.next(), j));
        }
        Object objE = o.e(arrayList, continuation);
        return objE == rx0.a.f() ? objE : Unit.a;
    }

    public final g<List<S>> h() {
        return this.dao.i();
    }

    public final g<Integer> i() {
        return this.dao.g();
    }

    public final Object j(boolean z, Continuation<? super Unit> continuation) {
        Object objB = this.dao.b(z, continuation);
        return objB == rx0.a.f() ? objB : Unit.a;
    }
}
