package ry0;

import ej.a1;
import hN.q;
import ip.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mf.O3;

/* JADX INFO: renamed from: hp.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomListFilterExtension.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\u0005\u001a \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0086@¢\u0006\u0004\b\n\u0010\u000b\u001a \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0086@¢\u0006\u0004\b\f\u0010\u000b\u001a%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0000*\b\u0012\u0004\u0012\u00020\r0\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0000*\b\u0012\u0004\u0012\u00020\r0\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011\u001aV\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u0013*\b\u0012\u0004\u0012\u00020\r0\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0086@¢\u0006\u0004\b\u001c\u0010\u001d\u001a<\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u0013*\b\u0012\u0004\u0012\u00020\r0\u00132\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"", "Lhp/t;", "", "isAllChatRoom", "g", "(Ljava/util/List;Z)Ljava/util/List;", "i", "(Ljava/util/List;)Ljava/util/List;", "exceptOpenLink", "e", "m", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "Lcom/kakao/talk/activity/main/chatroom/c;", "", "sortOrder", "l", "(Ljava/util/List;I)Ljava/util/List;", "j", "", "LCj/c;", "updater", "ignoreHidden", "Lej/a1;", "delegator", "", "referer", "folderId", "b", "(Ljava/util/List;Ljava/util/List;ZLej/a1;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Ljava/util/List;LCj/c;Lej/a1;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2728s0 {

    /* JADX INFO: renamed from: hp.s0$a */
    /* JADX INFO: compiled from: ChatRoomListFilterExtension.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListFilterExtensionKt", f = "ChatRoomListFilterExtension.kt", l = {63}, m = "applyLocalChatUpdates")
    public static final class a extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public /* synthetic */ Object H;
        public int I;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.H = obj;
            this.I |= Integer.MIN_VALUE;
            return C2728s0.b(null, null, false, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: hp.s0$b */
    /* JADX INFO: compiled from: ChatRoomListFilterExtension.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListFilterExtensionKt", f = "ChatRoomListFilterExtension.kt", l = {73}, m = "applyLocalChatUpdates")
    public static final class b extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int E;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.E |= Integer.MIN_VALUE;
            return C2728s0.a(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: hp.s0$c */
    /* JADX INFO: compiled from: ChatRoomListFilterExtension.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListFilterExtensionKt", f = "ChatRoomListFilterExtension.kt", l = {36}, m = "sortChatRoomList")
    public static final class c extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int E;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.E |= Integer.MIN_VALUE;
            return C2728s0.m(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(java.util.List<com.kakao.talk.activity.main.chatroom.c> r7, Cj.c r8, ej.a1 r9, java.lang.String r10, kotlin.coroutines.Continuation<? super java.util.List<com.kakao.talk.activity.main.chatroom.c>> r11) {
        /*
            boolean r0 = r11 instanceof ry0.C2728s0.b
            if (r0 == 0) goto L14
            r0 = r11
            hp.s0$b r0 = (ry0.C2728s0.b) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            hp.s0$b r0 = new hp.s0$b
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.D
            java.lang.Object r0 = rx0.a.f()
            int r1 = r6.E
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r7 = r6.C
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.b(r11)
            return r7
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            kotlin.ResultKt.b(r11)
            boolean r11 = r8.a()
            if (r11 != 0) goto L50
            r6.C = r7
            r6.E = r2
            r5 = 0
            r2 = r7
            r1 = r8
            r3 = r9
            r4 = r10
            java.lang.Object r7 = r1.b(r2, r3, r4, r5, r6)
            if (r7 != r0) goto L51
            return r0
        L50:
            r2 = r7
        L51:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2728s0.a(java.util.List, Cj.c, ej.a1, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(java.util.List<com.kakao.talk.activity.main.chatroom.c> r5, java.util.List<? extends Cj.c> r6, boolean r7, ej.a1 r8, java.lang.String r9, java.lang.String r10, kotlin.coroutines.Continuation<? super java.util.List<com.kakao.talk.activity.main.chatroom.c>> r11) {
        /*
            boolean r0 = r11 instanceof ry0.C2728s0.a
            if (r0 == 0) goto L13
            r0 = r11
            hp.s0$a r0 = (ry0.C2728s0.a) r0
            int r1 = r0.I
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.I = r1
            goto L18
        L13:
            hp.s0$a r0 = new hp.s0$a
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.H
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.I
            r3 = 1
            if (r2 == 0) goto L49
            if (r2 != r3) goto L41
            java.lang.Object r5 = r0.G
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.F
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r0.E
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r0.D
            ej.a1 r8 = (ej.a1) r8
            java.lang.Object r9 = r0.C
            java.util.List r9 = (java.util.List) r9
            kotlin.ResultKt.b(r11)
            r10 = r9
            r9 = r7
            r7 = r10
            r10 = r6
            goto L76
        L41:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L49:
            kotlin.ResultKt.b(r11)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r6 = r6.iterator()
        L57:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L70
            java.lang.Object r2 = r6.next()
            r4 = r2
            Cj.c r4 = (Cj.c) r4
            if (r7 != 0) goto L6c
            boolean r4 = r4.a()
            if (r4 != 0) goto L57
        L6c:
            r11.add(r2)
            goto L57
        L70:
            java.util.Iterator r6 = r11.iterator()
            r7 = r5
            r5 = r6
        L76:
            r11 = r0
        L77:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L96
            java.lang.Object r6 = r5.next()
            Cj.c r6 = (Cj.c) r6
            r11.C = r7
            r11.D = r8
            r11.E = r9
            r11.F = r10
            r11.G = r5
            r11.I = r3
            java.lang.Object r6 = r6.b(r7, r8, r9, r10, r11)
            if (r6 != r1) goto L77
            return r1
        L96:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2728s0.b(java.util.List, java.util.List, boolean, ej.a1, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object c(List list, Cj.c cVar, a1 a1Var, String str, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            a1Var = null;
        }
        return a(list, cVar, a1Var, str, continuation);
    }

    public static /* synthetic */ Object d(List list, List list2, boolean z, a1 a1Var, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            a1Var = null;
        }
        return b(list, list2, z2, a1Var, str, str2, continuation);
    }

    public static final List<C2730t> e(List<C2730t> list, boolean z) {
        Intrinsics.j(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (C2603J0.INSTANCE.e((C2730t) obj, z)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ List f(List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return e(list, z);
    }

    public static final List<C2730t> g(List<C2730t> list, boolean z) {
        Intrinsics.j(list, "<this>");
        if (z) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!O3.q((C2730t) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ List h(List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return g(list, z);
    }

    public static final List<C2730t> i(List<C2730t> list) {
        Object next;
        Intrinsics.j(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (O3.q((C2730t) next)) {
                break;
            }
        }
        return next != null ? q.y().k(list) : list;
    }

    public static final List<com.kakao.talk.activity.main.chatroom.c> j(List<? extends com.kakao.talk.activity.main.chatroom.c> list, int i) {
        Intrinsics.j(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((com.kakao.talk.activity.main.chatroom.c) obj).S()) {
                arrayList.add(obj);
            }
        }
        return l(arrayList, i);
    }

    public static final Object k(List<C2730t> list, Continuation<? super List<C2730t>> continuation) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!O3.k((C2730t) obj)) {
                arrayList.add(obj);
            }
        }
        return m(arrayList, continuation);
    }

    public static final List<com.kakao.talk.activity.main.chatroom.c> l(List<? extends com.kakao.talk.activity.main.chatroom.c> list, int i) {
        Intrinsics.j(list, "<this>");
        return CollectionsKt.sortedWith(list, k.INSTANCE.d(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m(java.util.List<ry0.C2730t> r4, kotlin.coroutines.Continuation<? super java.util.List<ry0.C2730t>> r5) {
        /*
            boolean r0 = r5 instanceof ry0.C2728s0.c
            if (r0 == 0) goto L13
            r0 = r5
            hp.s0$c r0 = (ry0.C2728s0.c) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            hp.s0$c r0 = new hp.s0$c
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.C
            java.util.List r4 = (java.util.List) r4
            kotlin.ResultKt.b(r5)
            goto L51
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.b(r5)
            Xq.y2 r5 = Xq.y2.C
            Xq.N0 r5 = r5.y()
            Z40.b r5 = r5.u1()
            uy0.g r5 = r5.invoke()
            r0.C = r4
            r0.E = r3
            java.lang.Object r5 = uy0.i.I(r5, r0)
            if (r5 != r1) goto L51
            return r1
        L51:
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L5a
            int r5 = r5.intValue()
            goto L5b
        L5a:
            r5 = 0
        L5b:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            ip.f$a r0 = ip.f.INSTANCE
            java.util.Comparator r5 = r0.b(r5)
            java.util.List r4 = kotlin.collections.CollectionsKt.sortedWith(r4, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2728s0.m(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
