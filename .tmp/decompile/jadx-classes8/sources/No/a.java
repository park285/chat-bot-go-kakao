package No;

import Lo.A;
import Lo.InterfaceC0802a;
import Lo.h;
import Lo.o;
import Lo.p;
import Lo.x;
import Ro.BotCommandLog;
import Ro.ChatBotRankingModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AiChatBotCommandRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b \u0010\u001cJ\u0018\u0010!\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b!\u0010\u001cJ\u0018\u0010#\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b#\u0010\u001cJ\u001e\u0010&\u001a\u00020\u001a2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0013H\u0086@¢\u0006\u0004\b&\u0010\u0017J\u0019\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00130\u001d¢\u0006\u0004\b'\u0010\u001fJ>\u0010*\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130)2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010(\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b*\u0010+J,\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010(\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b-\u0010+J\u001e\u00100\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010/\u001a\u00020.H\u0082@¢\u0006\u0004\b0\u00101J\u001f\u00105\u001a\u0002042\u0006\u0010(\u001a\u00020\u00142\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b5\u00106J$\u00107\u001a\b\u0012\u0004\u0012\u0002020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0082@¢\u0006\u0004\b7\u0010\u0017J$\u00108\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0082@¢\u0006\u0004\b8\u0010\u0017J\u001e\u0010:\u001a\u00020\u001a2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013H\u0082@¢\u0006\u0004\b:\u0010\u0017J\u001e\u0010<\u001a\u00020\u001a2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00100\u0013H\u0082@¢\u0006\u0004\b<\u0010\u0017J\u001e\u0010>\u001a\u00020\u001a2\f\u0010=\u001a\b\u0012\u0004\u0012\u0002020\u0013H\u0082@¢\u0006\u0004\b>\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010ER\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010F¨\u0006G"}, d2 = {"LNo/a;", "", "LNo/b;", "botRepository", "LLo/h;", "aiChatBotDao", "LLo/a;", "aiChatBotCommandDao", "LLo/p;", "botCommandLogDao", "LLo/x;", "chatBotRankingDao", "<init>", "(LNo/b;LLo/h;LLo/a;LLo/p;LLo/x;)V", "", "commandId", "LLo/c;", "r", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "botUserIds", "k", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LRo/d;", "botCommandLog", "", "d", "(LRo/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "i", "()Luy0/g;", "g", "p", "", "e", "LRo/h;", "newRankings", "q", "h", "currentTime", "Lkotlin/Pair;", "u", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ids", "m", "Lcom/kakao/talk/chatbot/model/AiChatBotRecommendedUtterance$Response;", "updatedBots", "n", "(Lcom/kakao/talk/chatbot/model/AiChatBotRecommendedUtterance$Response;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LLo/o;", "botEntity", "", "o", "(JLLo/o;)Z", "j", "l", "commandIds", "f", "commandEntities", "t", "botEntities", "s", "a", "LNo/b;", "b", "LLo/h;", "c", "LLo/a;", "LLo/p;", "LLo/x;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final No.b botRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final h aiChatBotDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC0802a aiChatBotCommandDao;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final p botCommandLogDao;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final x chatBotRankingDao;

    /* JADX INFO: renamed from: No.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0081a implements uy0.g<List<? extends ChatBotRankingModel>> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: No.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0082a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: No.a$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatbot.data.repository.AiChatBotCommandRepository$getAllChatBotRanking$$inlined$map$1$2", f = "AiChatBotCommandRepository.kt", l = {50}, m = "emit")
            public static final class C0083a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0083a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return C0082a.this.emit(null, this);
                }
            }

            public C0082a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                /*
                    r10 = this;
                    boolean r0 = r12 instanceof No.a.C0081a.C0082a.C0083a
                    if (r0 == 0) goto L13
                    r0 = r12
                    No.a$a$a$a r0 = (No.a.C0081a.C0082a.C0083a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    No.a$a$a$a r0 = new No.a$a$a$a
                    r0.<init>(r12)
                L18:
                    java.lang.Object r12 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r12)
                    goto L7b
                L29:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L31:
                    kotlin.ResultKt.b(r12)
                    uy0.h r10 = r10.C
                    java.util.List r11 = (java.util.List) r11
                    java.lang.Iterable r11 = (java.lang.Iterable) r11
                    java.util.ArrayList r12 = new java.util.ArrayList
                    r2 = 10
                    int r2 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r11, r2)
                    r12.<init>(r2)
                    java.util.Iterator r11 = r11.iterator()
                L49:
                    boolean r2 = r11.hasNext()
                    if (r2 == 0) goto L72
                    java.lang.Object r2 = r11.next()
                    Lo.A r2 = (Lo.A) r2
                    Ro.h r4 = new Ro.h
                    java.lang.String r5 = r2.getBotId()
                    java.lang.Long r6 = r2.getProfileId()
                    java.lang.String r7 = r2.getProfileName()
                    java.lang.String r8 = r2.getThumbnailUrl()
                    java.lang.String r9 = r2.getDescription()
                    r4.<init>(r5, r6, r7, r8, r9)
                    r12.add(r4)
                    goto L49
                L72:
                    r0.D = r3
                    java.lang.Object r10 = r10.emit(r12, r0)
                    if (r10 != r1) goto L7b
                    return r1
                L7b:
                    kotlin.Unit r10 = kotlin.Unit.a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: No.a.C0081a.C0082a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C0081a(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new C0082a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements uy0.g<List<? extends BotCommandLog>> {
        public final /* synthetic */ uy0.g C;

        /* JADX INFO: renamed from: No.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0084a<T> implements uy0.h {
            public final /* synthetic */ uy0.h C;

            /* JADX INFO: renamed from: No.a$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatbot.data.repository.AiChatBotCommandRepository$getAllUserSentCommendLog$$inlined$map$1$2", f = "AiChatBotCommandRepository.kt", l = {50}, m = "emit")
            public static final class C0085a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0085a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return C0084a.this.emit(null, this);
                }
            }

            public C0084a(uy0.h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof No.a.b.C0084a.C0085a
                    if (r0 == 0) goto L13
                    r0 = r6
                    No.a$b$a$a r0 = (No.a.b.C0084a.C0085a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    No.a$b$a$a r0 = new No.a$b$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L66
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    java.util.List r5 = (java.util.List) r5
                    java.lang.Iterable r5 = (java.lang.Iterable) r5
                    java.util.ArrayList r6 = new java.util.ArrayList
                    r2 = 10
                    int r2 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r5, r2)
                    r6.<init>(r2)
                    java.util.Iterator r5 = r5.iterator()
                L49:
                    boolean r2 = r5.hasNext()
                    if (r2 == 0) goto L5d
                    java.lang.Object r2 = r5.next()
                    Lo.u r2 = (Lo.u) r2
                    Ro.d r2 = Mo.b.a(r2)
                    r6.add(r2)
                    goto L49
                L5d:
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r6, r0)
                    if (r4 != r1) goto L66
                    return r1
                L66:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: No.a.b.C0084a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(uy0.g gVar) {
            this.C = gVar;
        }

        public Object collect(uy0.h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new C0084a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatbot.data.repository.AiChatBotCommandRepository", f = "AiChatBotCommandRepository.kt", l = {48, 50, 51}, m = "getCommands")
    public static final class c extends ContinuationImpl {
        public Object C;
        public Object D;
        public long E;
        public /* synthetic */ Object F;
        public int H;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return a.this.k(null, this);
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatbot.data.repository.AiChatBotCommandRepository", f = "AiChatBotCommandRepository.kt", l = {81, 84, 87, 89}, m = "getCommandsFromRemote")
    public static final class d extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public long F;
        public /* synthetic */ Object G;
        public int I;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return a.this.m(null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatbot.data.repository.AiChatBotCommandRepository", f = "AiChatBotCommandRepository.kt", l = {104, 106, 108, 113}, m = "handleCommandsFromRemote")
    public static final class e extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public /* synthetic */ Object G;
        public int I;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return a.this.n(null, this);
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatbot.data.repository.AiChatBotCommandRepository", f = "AiChatBotCommandRepository.kt", l = {29, 40}, m = "updateLastUsedAt")
    public static final class f extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return a.this.r(null, this);
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatbot.data.repository.AiChatBotCommandRepository", f = "AiChatBotCommandRepository.kt", l = {62}, m = "validateBotUserIds")
    public static final class g extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public long F;
        public /* synthetic */ Object G;
        public int I;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return a.this.u(null, 0L, this);
        }
    }

    public a(No.b bVar, h hVar, InterfaceC0802a interfaceC0802a, p pVar, x xVar) {
        Intrinsics.j(bVar, "botRepository");
        Intrinsics.j(hVar, "aiChatBotDao");
        Intrinsics.j(interfaceC0802a, "aiChatBotCommandDao");
        Intrinsics.j(pVar, "botCommandLogDao");
        Intrinsics.j(xVar, "chatBotRankingDao");
        this.botRepository = bVar;
        this.aiChatBotDao = hVar;
        this.aiChatBotCommandDao = interfaceC0802a;
        this.botCommandLogDao = pVar;
        this.chatBotRankingDao = xVar;
    }

    public final Object d(BotCommandLog botCommandLog, Continuation<? super Unit> continuation) {
        Object objD = this.botCommandLogDao.d(Mo.b.c(botCommandLog), continuation);
        return objD == rx0.a.f() ? objD : Unit.a;
    }

    public final Object e(BotCommandLog botCommandLog, Continuation<? super Integer> continuation) {
        return this.botCommandLogDao.h(botCommandLog.getId(), continuation);
    }

    public final Object f(List<String> list, Continuation<? super Unit> continuation) {
        Object objE = this.aiChatBotCommandDao.e(list, continuation);
        return objE == rx0.a.f() ? objE : Unit.a;
    }

    public final Object g(BotCommandLog botCommandLog, Continuation<? super Unit> continuation) {
        Object objA = this.botCommandLogDao.a(botCommandLog.getId(), continuation);
        return objA == rx0.a.f() ? objA : Unit.a;
    }

    public final uy0.g<List<ChatBotRankingModel>> h() {
        return new C0081a(this.chatBotRankingDao.a());
    }

    public final uy0.g<List<BotCommandLog>> i() {
        return new b(p.a.e(this.botCommandLogDao, 0, 1, null));
    }

    public final Object j(List<Long> list, Continuation<? super List<o>> continuation) {
        return this.aiChatBotDao.b(list, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(java.util.List<java.lang.Long> r10, kotlin.coroutines.Continuation<? super java.util.List<Lo.c>> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof No.a.c
            if (r0 == 0) goto L13
            r0 = r11
            No.a$c r0 = (No.a.c) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.H = r1
            goto L18
        L13:
            No.a$c r0 = new No.a$c
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.F
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.H
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L56
            if (r2 == r5) goto L4a
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r9 = r0.C
            java.util.List r9 = (java.util.List) r9
            kotlin.ResultKt.b(r11)
            goto L9d
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3c:
            long r9 = r0.E
            java.lang.Object r2 = r0.D
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r0.C
            No.a r4 = (No.a) r4
            kotlin.ResultKt.b(r11)
            goto L8a
        L4a:
            long r9 = r0.E
            java.lang.Object r2 = r0.C
            No.a r2 = (No.a) r2
            kotlin.ResultKt.b(r11)
            r6 = r9
            r9 = r2
            goto L6a
        L56:
            kotlin.ResultKt.b(r11)
            long r6 = java.lang.System.currentTimeMillis()
            r0.C = r9
            r0.E = r6
            r0.H = r5
            java.lang.Object r11 = r9.u(r10, r6, r0)
            if (r11 != r1) goto L6a
            goto L99
        L6a:
            kotlin.Pair r11 = (kotlin.Pair) r11
            java.lang.Object r10 = r11.c()
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r11 = r11.d()
            r2 = r11
            java.util.List r2 = (java.util.List) r2
            r0.C = r9
            r0.D = r2
            r0.E = r6
            r0.H = r4
            java.lang.Object r11 = r9.l(r10, r0)
            if (r11 != r1) goto L88
            goto L99
        L88:
            r4 = r9
            r9 = r6
        L8a:
            java.util.List r11 = (java.util.List) r11
            r0.C = r11
            r5 = 0
            r0.D = r5
            r0.H = r3
            java.lang.Object r9 = r4.m(r2, r9, r0)
            if (r9 != r1) goto L9a
        L99:
            return r1
        L9a:
            r8 = r11
            r11 = r9
            r9 = r8
        L9d:
            java.util.List r11 = (java.util.List) r11
            java.util.Collection r9 = (java.util.Collection) r9
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.List r9 = kotlin.collections.CollectionsKt.plus(r9, r11)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: No.a.k(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object l(List<Long> list, Continuation<? super List<Lo.c>> continuation) {
        return this.aiChatBotCommandDao.c(list, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c0, code lost:
    
        if (r12 == r1) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d2, code lost:
    
        if (r12 == r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(java.util.List<java.lang.Long> r9, long r10, kotlin.coroutines.Continuation<? super java.util.List<Lo.c>> r12) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: No.a.m(java.util.List, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0172 A[LOOP:0: B:47:0x016c->B:49:0x0172, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0196 A[LOOP:1: B:51:0x0190->B:53:0x0196, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(com.kakao.talk.chatbot.model.Response r13, kotlin.coroutines.Continuation<? super java.util.List<Lo.c>> r14) {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: No.a.n(com.kakao.talk.chatbot.model.AiChatBotRecommendedUtterance$Response, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean o(long currentTime, o botEntity) {
        long lastUpdatedAt = currentTime - botEntity.getLastUpdatedAt();
        return lastUpdatedAt < 0 || ((long) (botEntity.getTtl() * 1000)) < lastUpdatedAt;
    }

    public final Object p(BotCommandLog botCommandLog, Continuation<? super Unit> continuation) {
        Object objG = this.botCommandLogDao.g(Mo.b.c(BotCommandLog.c(botCommandLog, 0L, null, null, botCommandLog.getBookmarkAt() <= 0 ? System.currentTimeMillis() : 0L, 7, null)), continuation);
        return objG == rx0.a.f() ? objG : Unit.a;
    }

    public final Object q(List<ChatBotRankingModel> list, Continuation<? super Unit> continuation) {
        x xVar = this.chatBotRankingDao;
        List<ChatBotRankingModel> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (ChatBotRankingModel chatBotRankingModel : list2) {
            arrayList.add(new A(0L, chatBotRankingModel.getBotId(), chatBotRankingModel.getProfileId(), chatBotRankingModel.getProfileName(), chatBotRankingModel.getThumbnailUrl(), chatBotRankingModel.getDescription(), 1, null));
        }
        Object objC = xVar.c(arrayList, continuation);
        return objC == rx0.a.f() ? objC : Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(java.lang.String r17, kotlin.coroutines.Continuation<? super Lo.c> r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            boolean r2 = r1 instanceof No.a.f
            if (r2 == 0) goto L17
            r2 = r1
            No.a$f r2 = (No.a.f) r2
            int r3 = r2.F
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.F = r3
            goto L1c
        L17:
            No.a$f r2 = new No.a$f
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.D
            java.lang.Object r3 = rx0.a.f()
            int r4 = r2.F
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L44
            if (r4 == r6) goto L3c
            if (r4 != r5) goto L34
            java.lang.Object r0 = r2.C
            Lo.c r0 = (Lo.c) r0
            kotlin.ResultKt.b(r1)
            return r0
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3c:
            java.lang.Object r0 = r2.C
            No.a r0 = (No.a) r0
            kotlin.ResultKt.b(r1)
            goto L56
        L44:
            kotlin.ResultKt.b(r1)
            Lo.a r1 = r0.aiChatBotCommandDao
            r2.C = r0
            r2.F = r6
            r4 = r17
            java.lang.Object r1 = r1.d(r4, r2)
            if (r1 != r3) goto L56
            goto L89
        L56:
            Lo.c r1 = (Lo.c) r1
            if (r1 != 0) goto L5c
            r0 = 0
            return r0
        L5c:
            Lo.c r6 = new Lo.c
            java.lang.String r7 = r1.getId()
            java.lang.String r8 = r1.getText()
            zg.b r9 = r1.getType()
            long r10 = r1.getChannelId()
            int r12 = r1.getOrder()
            long r13 = java.lang.System.currentTimeMillis()
            java.lang.String r15 = r1.getDescription()
            r6.<init>(r7, r8, r9, r10, r12, r13, r15)
            Lo.a r0 = r0.aiChatBotCommandDao
            r2.C = r6
            r2.F = r5
            java.lang.Object r0 = r0.a(r6, r2)
            if (r0 != r3) goto L8a
        L89:
            return r3
        L8a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: No.a.r(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object s(List<o> list, Continuation<? super Unit> continuation) {
        Object objA = this.aiChatBotDao.a(list, continuation);
        return objA == rx0.a.f() ? objA : Unit.a;
    }

    public final Object t(List<Lo.c> list, Continuation<? super Unit> continuation) {
        Object objB = this.aiChatBotCommandDao.b(list, continuation);
        return objB == rx0.a.f() ? objB : Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(java.util.List<java.lang.Long> r6, long r7, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends java.util.List<java.lang.Long>, ? extends java.util.List<java.lang.Long>>> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof No.a.g
            if (r0 == 0) goto L13
            r0 = r9
            No.a$g r0 = (No.a.g) r0
            int r1 = r0.I
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.I = r1
            goto L18
        L13:
            No.a$g r0 = new No.a$g
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.G
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.I
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            long r7 = r0.F
            java.lang.Object r5 = r0.E
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r0.D
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r0 = r0.C
            No.a r0 = (No.a) r0
            kotlin.ResultKt.b(r9)
            goto L5c
        L37:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3f:
            kotlin.ResultKt.b(r9)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r0.C = r5
            r0.D = r6
            r0.E = r9
            r0.F = r7
            r0.I = r3
            java.lang.Object r0 = r5.j(r6, r0)
            if (r0 != r1) goto L58
            return r1
        L58:
            r4 = r0
            r0 = r5
            r5 = r9
            r9 = r4
        L5c:
            java.util.List r9 = (java.util.List) r9
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.List r1 = Mo.a.b(r9)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Set r1 = kotlin.collections.CollectionsKt.toSet(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Set r6 = kotlin.collections.CollectionsKt.subtract(r6, r1)
            java.util.Collection r6 = (java.util.Collection) r6
            r5.addAll(r6)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r9 = r9.iterator()
        L85:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto La0
            java.lang.Object r2 = r9.next()
            r3 = r2
            Lo.o r3 = (Lo.o) r3
            boolean r3 = r0.o(r7, r3)
            if (r3 != 0) goto L9c
            r6.add(r2)
            goto L85
        L9c:
            r1.add(r2)
            goto L85
        La0:
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r6, r1)
            java.lang.Object r6 = r7.c()
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r7 = r7.d()
            java.util.List r7 = (java.util.List) r7
            java.util.List r7 = Mo.a.b(r7)
            java.util.Collection r7 = (java.util.Collection) r7
            r5.addAll(r7)
            kotlin.Pair r7 = new kotlin.Pair
            java.util.List r6 = Mo.a.b(r6)
            r7.<init>(r6, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: No.a.u(java.util.List, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
