package com.kakao.talk.chatbot.data;

import Ro.BotCommandLog;
import Ro.ChatBotRankingModel;
import com.kakao.talk.chatbot.data.AiChatBotDatabase;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.l;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import uy0.g;

/* JADX INFO: compiled from: AiChatBotCommandManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@¢\u0006\u0004\b\n\u0010\tJ\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00040\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0019\u0010\u0014J\u0018\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u001a\u0010\u0014J\u0018\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u001c\u0010\u0014J\u001e\u0010\u001f\u001a\u00020\u00072\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0004H\u0086@¢\u0006\u0004\b\u001f\u0010\tJ\u0019\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00040\u0015¢\u0006\u0004\b \u0010\u0017R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\"0\u00048F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/kakao/talk/chatbot/data/a;", "", "<init>", "()V", "", "", "botUserIds", "", "j", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "", "commandId", "q", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(Ljava/util/List;)V", "LRo/d;", "botCommandLog", "d", "(LRo/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "h", "()Luy0/g;", "log", "f", "m", "", "e", "LRo/h;", "newRankings", "p", "g", "", "LLo/c;", "a", "Ljava/util/List;", "_commandEntities", "LNo/a;", "b", "LNo/a;", "repository", "i", "()Ljava/util/List;", "commandEntities", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List<Lo.c> _commandEntities = new ArrayList();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final No.a repository;

    /* JADX INFO: renamed from: com.kakao.talk.chatbot.data.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AiChatBotCommandManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatbot.data.AiChatBotCommandManager", f = "AiChatBotCommandManager.kt", l = {26}, m = "load")
    public static final class C0230a extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public C0230a(Continuation<? super C0230a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return a.this.j(null, this);
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatbot.data.AiChatBotCommandManager", f = "AiChatBotCommandManager.kt", l = {35}, m = "update")
    public static final class b extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return a.this.n(null, this);
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatbot.data.AiChatBotCommandManager", f = "AiChatBotCommandManager.kt", l = {42}, m = "updateLastUsedAt")
    public static final class c extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return a.this.q(null, this);
        }
    }

    public a() {
        No.b bVar = No.b.a;
        AiChatBotDatabase.Companion companion = AiChatBotDatabase.INSTANCE;
        this.repository = new No.a(bVar, companion.c().b0(), companion.c().a0(), companion.c().c0(), companion.c().d0());
    }

    public static final boolean l(List list, Lo.c cVar) {
        Intrinsics.j(cVar, "it");
        return list.contains(Long.valueOf(cVar.getChannelId()));
    }

    public static final boolean o(List list, Lo.c cVar) {
        Intrinsics.j(cVar, "it");
        return list.contains(Long.valueOf(cVar.getChannelId()));
    }

    public static final Lo.c r(Lo.c cVar, Lo.c cVar2) {
        Intrinsics.j(cVar2, "commandEntity");
        return Intrinsics.e(cVar2.getId(), cVar.getId()) ? cVar : cVar2;
    }

    public final Object d(BotCommandLog botCommandLog, Continuation<? super Unit> continuation) {
        Object objD = this.repository.d(botCommandLog, continuation);
        return objD == rx0.a.f() ? objD : Unit.a;
    }

    public final Object e(BotCommandLog botCommandLog, Continuation<? super Integer> continuation) {
        return this.repository.e(botCommandLog, continuation);
    }

    public final Object f(BotCommandLog botCommandLog, Continuation<? super Unit> continuation) {
        Object objG = this.repository.g(botCommandLog, continuation);
        return objG == rx0.a.f() ? objG : Unit.a;
    }

    public final g<List<ChatBotRankingModel>> g() {
        return this.repository.h();
    }

    public final g<List<BotCommandLog>> h() {
        return this.repository.i();
    }

    public final List<Lo.c> i() {
        return CollectionsKt.toList(this._commandEntities);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.kakao.talk.chatbot.data.a.C0230a
            if (r0 == 0) goto L13
            r0 = r6
            com.kakao.talk.chatbot.data.a$a r0 = (com.kakao.talk.chatbot.data.a.C0230a) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            com.kakao.talk.chatbot.data.a$a r0 = new com.kakao.talk.chatbot.data.a$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.C
            com.kakao.talk.chatbot.data.a r4 = (com.kakao.talk.chatbot.data.a) r4
            kotlin.ResultKt.b(r6)
            goto L4e
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.b(r6)
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L41
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        L41:
            No.a r6 = r4.repository
            r0.C = r4
            r0.F = r3
            java.lang.Object r6 = r6.k(r5, r0)
            if (r6 != r1) goto L4e
            return r1
        L4e:
            java.util.List r6 = (java.util.List) r6
            java.util.List<Lo.c> r5 = r4._commandEntities
            r5.clear()
            java.util.List<Lo.c> r4 = r4._commandEntities
            java.util.Collection r6 = (java.util.Collection) r6
            r4.addAll(r6)
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.chatbot.data.a.j(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void k(final List<Long> botUserIds) {
        Intrinsics.j(botUserIds, "botUserIds");
        if (botUserIds.isEmpty()) {
            return;
        }
        l.removeAll(this._commandEntities, new Function1() { // from class: Lo.f
            public final Object invoke(Object obj) {
                return Boolean.valueOf(com.kakao.talk.chatbot.data.a.l(botUserIds, (c) obj));
            }
        });
    }

    public final Object m(BotCommandLog botCommandLog, Continuation<? super Unit> continuation) {
        Object objP = this.repository.p(botCommandLog, continuation);
        return objP == rx0.a.f() ? objP : Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(final java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.kakao.talk.chatbot.data.a.b
            if (r0 == 0) goto L13
            r0 = r6
            com.kakao.talk.chatbot.data.a$b r0 = (com.kakao.talk.chatbot.data.a.b) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            com.kakao.talk.chatbot.data.a$b r0 = new com.kakao.talk.chatbot.data.a$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r4 = r0.D
            r5 = r4
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r4 = r0.C
            com.kakao.talk.chatbot.data.a r4 = (com.kakao.talk.chatbot.data.a) r4
            kotlin.ResultKt.b(r6)
            goto L55
        L32:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3a:
            kotlin.ResultKt.b(r6)
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L46
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        L46:
            No.a r6 = r4.repository
            r0.C = r4
            r0.D = r5
            r0.G = r3
            java.lang.Object r6 = r6.k(r5, r0)
            if (r6 != r1) goto L55
            return r1
        L55:
            java.util.List r6 = (java.util.List) r6
            java.util.List<Lo.c> r0 = r4._commandEntities
            Lo.d r1 = new Lo.d
            r1.<init>()
            kotlin.collections.l.removeAll(r0, r1)
            java.util.List<Lo.c> r4 = r4._commandEntities
            java.util.Collection r6 = (java.util.Collection) r6
            r4.addAll(r6)
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.chatbot.data.a.n(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object p(List<ChatBotRankingModel> list, Continuation<? super Unit> continuation) {
        Object objQ = this.repository.q(list, continuation);
        return objQ == rx0.a.f() ? objQ : Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(java.lang.String r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.kakao.talk.chatbot.data.a.c
            if (r0 == 0) goto L13
            r0 = r6
            com.kakao.talk.chatbot.data.a$c r0 = (com.kakao.talk.chatbot.data.a.c) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            com.kakao.talk.chatbot.data.a$c r0 = new com.kakao.talk.chatbot.data.a$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.C
            com.kakao.talk.chatbot.data.a r4 = (com.kakao.talk.chatbot.data.a) r4
            kotlin.ResultKt.b(r6)
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.b(r6)
            No.a r6 = r4.repository
            r0.C = r4
            r0.F = r3
            java.lang.Object r6 = r6.r(r5, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            Lo.c r6 = (Lo.c) r6
            if (r6 != 0) goto L4c
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        L4c:
            java.util.List<Lo.c> r4 = r4._commandEntities
            Lo.e r5 = new Lo.e
            r5.<init>()
            r4.replaceAll(r5)
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.chatbot.data.a.q(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
