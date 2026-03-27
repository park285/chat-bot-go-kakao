package ry0;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import ry0.i;

/* JADX INFO: renamed from: Vp.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Available2.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b-\bf\u0018\u00002\u00020\u0001:\u0001\"J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u000b\u0010\tJ\u0010\u0010\f\u001a\u00020\u0007H¦@¢\u0006\u0004\b\f\u0010\tJ\u0010\u0010\r\u001a\u00020\u0007H¦@¢\u0006\u0004\b\r\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u000f\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0011\u0010\tJ\u0010\u0010\u0012\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0012\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0013\u0010\tR\u001a\u0010\u0018\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0019\u0010\u0015R\u001a\u0010\u001e\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010!\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b \u0010\u0017\u001a\u0004\b\u001f\u0010\u0015R\u001a\u0010$\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b#\u0010\u0017\u001a\u0004\b\"\u0010\u0015R\u001a\u0010'\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b&\u0010\u0017\u001a\u0004\b%\u0010\u0015R\u001a\u0010*\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b)\u0010\u0017\u001a\u0004\b(\u0010\u0015R\u001a\u0010-\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b,\u0010\u0017\u001a\u0004\b+\u0010\u0015R\u001a\u00100\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b/\u0010\u0017\u001a\u0004\b.\u0010\u0015R\u001a\u00103\u001a\u00020\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b2\u0010\u0017\u001a\u0004\b1\u0010\u0015¨\u00064"}, d2 = {"LVp/c;", "", "", "value", "", "e", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "u", "l", "h", "m", "s", "c", "f", "q", "a", "o", "()Z", "isProfileSendingEnabledWithBlocking$annotations", "()V", "isProfileSendingEnabledWithBlocking", "j", "isGameMsgOnlyFriendEnabledWithBlocking$annotations", "isGameMsgOnlyFriendEnabledWithBlocking", "d", "isDigitalItemFriendsEmojiEnabledWithBlocking$annotations", "isDigitalItemFriendsEmojiEnabledWithBlocking", "v", "isAddUrlsToExtraEnabledWithBlocking$annotations", "isAddUrlsToExtraEnabledWithBlocking", "b", "isSnowFallEnabledWithBlocking$annotations", "isSnowFallEnabledWithBlocking", "p", "isSharpSearchEnabledWithBlocking$annotations", "isSharpSearchEnabledWithBlocking", "r", "isOpenLinkEnabledWithBlocking$annotations", "isOpenLinkEnabledWithBlocking", "k", "isOpenLinkFloatingBannerEnabledWithBlocking$annotations", "isOpenLinkFloatingBannerEnabledWithBlocking", "n", "isScrapEnabledWithBlocking$annotations", "isScrapEnabledWithBlocking", "t", "isTalkShareLogEnabledWithBlocking$annotations", "isTalkShareLogEnabledWithBlocking", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1126c {

    /* JADX INFO: renamed from: Vp.c$a */
    /* JADX INFO: compiled from: Available2.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: Vp.c$a$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: Available2.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available2$isAddUrlsToExtraEnabledWithBlocking$1", f = "Available2.kt", l = {69}, m = "invokeSuspend")
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1126c D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(InterfaceC1126c interfaceC1126c, Continuation<? super M> continuation) {
                super(2, continuation);
                this.D = interfaceC1126c;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new M(this.D, continuation);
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
                InterfaceC1126c interfaceC1126c = this.D;
                this.C = 1;
                Object objL = interfaceC1126c.l(this);
                return objL == objF ? objF : objL;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Vp.c$a$b, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: Available2.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available2$isDigitalItemFriendsEmojiEnabledWithBlocking$1", f = "Available2.kt", l = {63}, m = "invokeSuspend")
        public static final class C1127b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1126c D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1127b(InterfaceC1126c interfaceC1126c, Continuation<? super C1127b> continuation) {
                super(2, continuation);
                this.D = interfaceC1126c;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1127b(this.D, continuation);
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
                InterfaceC1126c interfaceC1126c = this.D;
                this.C = 1;
                Object objU = interfaceC1126c.u(this);
                return objU == objF ? objF : objU;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Vp.c$a$c, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: Available2.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available2$isGameMsgOnlyFriendEnabledWithBlocking$1", f = "Available2.kt", l = {54}, m = "invokeSuspend")
        public static final class C1128c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1126c D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1128c(InterfaceC1126c interfaceC1126c, Continuation<? super C1128c> continuation) {
                super(2, continuation);
                this.D = interfaceC1126c;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1128c(this.D, continuation);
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
                InterfaceC1126c interfaceC1126c = this.D;
                this.C = 1;
                Object objI = interfaceC1126c.i(this);
                return objI == objF ? objF : objI;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Vp.c$a$d, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: Available2.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available2$isOpenLinkEnabledWithBlocking$1", f = "Available2.kt", l = {93}, m = "invokeSuspend")
        public static final class C1129d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1126c D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1129d(InterfaceC1126c interfaceC1126c, Continuation<? super C1129d> continuation) {
                super(2, continuation);
                this.D = interfaceC1126c;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1129d(this.D, continuation);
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
                InterfaceC1126c interfaceC1126c = this.D;
                this.C = 1;
                Object objC = interfaceC1126c.c(this);
                return objC == objF ? objF : objC;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Vp.c$a$e, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: Available2.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available2$isOpenLinkFloatingBannerEnabledWithBlocking$1", f = "Available2.kt", l = {102}, m = "invokeSuspend")
        public static final class C1130e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1126c D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1130e(InterfaceC1126c interfaceC1126c, Continuation<? super C1130e> continuation) {
                super(2, continuation);
                this.D = interfaceC1126c;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1130e(this.D, continuation);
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
                InterfaceC1126c interfaceC1126c = this.D;
                this.C = 1;
                Object objF2 = interfaceC1126c.f(this);
                return objF2 == objF ? objF : objF2;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Vp.c$a$f, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: Available2.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available2$isProfileSendingEnabledWithBlocking$1", f = "Available2.kt", l = {48}, m = "invokeSuspend")
        public static final class C1131f extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1126c D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1131f(InterfaceC1126c interfaceC1126c, Continuation<? super C1131f> continuation) {
                super(2, continuation);
                this.D = interfaceC1126c;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1131f(this.D, continuation);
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
                InterfaceC1126c interfaceC1126c = this.D;
                this.C = 1;
                Object objG = interfaceC1126c.g(this);
                return objG == objF ? objF : objG;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Vp.c$a$g, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: Available2.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available2$isScrapEnabledWithBlocking$1", f = "Available2.kt", l = {108}, m = "invokeSuspend")
        public static final class C1132g extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1126c D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1132g(InterfaceC1126c interfaceC1126c, Continuation<? super C1132g> continuation) {
                super(2, continuation);
                this.D = interfaceC1126c;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1132g(this.D, continuation);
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
                InterfaceC1126c interfaceC1126c = this.D;
                this.C = 1;
                Object objQ = interfaceC1126c.q(this);
                return objQ == objF ? objF : objQ;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Vp.c$a$h, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: Available2.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available2$isSharpSearchEnabledWithBlocking$1", f = "Available2.kt", l = {87}, m = "invokeSuspend")
        public static final class C1133h extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1126c D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1133h(InterfaceC1126c interfaceC1126c, Continuation<? super C1133h> continuation) {
                super(2, continuation);
                this.D = interfaceC1126c;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1133h(this.D, continuation);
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
                InterfaceC1126c interfaceC1126c = this.D;
                this.C = 1;
                Object objS = interfaceC1126c.s(this);
                return objS == objF ? objF : objS;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Vp.c$a$i, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: Available2.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available2$isSnowFallEnabledWithBlocking$1", f = "Available2.kt", l = {75}, m = "invokeSuspend")
        public static final class C1134i extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1126c D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1134i(InterfaceC1126c interfaceC1126c, Continuation<? super C1134i> continuation) {
                super(2, continuation);
                this.D = interfaceC1126c;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1134i(this.D, continuation);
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
                InterfaceC1126c interfaceC1126c = this.D;
                this.C = 1;
                Object objH = interfaceC1126c.h(this);
                return objH == objF ? objF : objH;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Vp.c$a$j, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: Available2.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.flag.Available2$isTalkShareLogEnabledWithBlocking$1", f = "Available2.kt", l = {120}, m = "invokeSuspend")
        public static final class C1135j extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ InterfaceC1126c D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1135j(InterfaceC1126c interfaceC1126c, Continuation<? super C1135j> continuation) {
                super(2, continuation);
                this.D = interfaceC1126c;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1135j(this.D, continuation);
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
                InterfaceC1126c interfaceC1126c = this.D;
                this.C = 1;
                Object objA = interfaceC1126c.a(this);
                return objA == objF ? objF : objA;
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public static boolean a(InterfaceC1126c interfaceC1126c) {
            return ((Boolean) i.f((CoroutineContext) null, new M(interfaceC1126c, null), 1, (Object) null)).booleanValue();
        }

        public static boolean b(InterfaceC1126c interfaceC1126c) {
            return ((Boolean) i.f((CoroutineContext) null, new C1127b(interfaceC1126c, null), 1, (Object) null)).booleanValue();
        }

        public static boolean c(InterfaceC1126c interfaceC1126c) {
            return ((Boolean) i.f((CoroutineContext) null, new C1128c(interfaceC1126c, null), 1, (Object) null)).booleanValue();
        }

        public static boolean d(InterfaceC1126c interfaceC1126c) {
            return ((Boolean) i.f((CoroutineContext) null, new C1129d(interfaceC1126c, null), 1, (Object) null)).booleanValue();
        }

        public static boolean e(InterfaceC1126c interfaceC1126c) {
            return ((Boolean) i.f((CoroutineContext) null, new C1130e(interfaceC1126c, null), 1, (Object) null)).booleanValue();
        }

        public static boolean f(InterfaceC1126c interfaceC1126c) {
            return ((Boolean) i.f((CoroutineContext) null, new C1131f(interfaceC1126c, null), 1, (Object) null)).booleanValue();
        }

        public static boolean g(InterfaceC1126c interfaceC1126c) {
            return ((Boolean) i.f((CoroutineContext) null, new C1132g(interfaceC1126c, null), 1, (Object) null)).booleanValue();
        }

        public static boolean h(InterfaceC1126c interfaceC1126c) {
            return ((Boolean) i.f((CoroutineContext) null, new C1133h(interfaceC1126c, null), 1, (Object) null)).booleanValue();
        }

        public static boolean i(InterfaceC1126c interfaceC1126c) {
            return ((Boolean) i.f((CoroutineContext) null, new C1134i(interfaceC1126c, null), 1, (Object) null)).booleanValue();
        }

        public static boolean j(InterfaceC1126c interfaceC1126c) {
            return ((Boolean) i.f((CoroutineContext) null, new C1135j(interfaceC1126c, null), 1, (Object) null)).booleanValue();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Vp.c$b */
    /* JADX INFO: compiled from: Available2.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b)\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.¨\u0006/"}, d2 = {"LVp/c$b;", "", "", "maskingBit", "<init>", "(Ljava/lang/String;II)V", "", "mask", "J", "getMask", "()J", "USE_IMAGE_TRAILER", "USE_PROFILE_SENDING", "USE_NUDGE", "USE_NATIVE_GAMECENTER", "USE_SNOWFALL", "DEPRECATE_SNAPSHOT", "USE_GAME_MSG_ONLY_FRIEND", "USE_DIGITAL_ITEM_FRIENDS_EMOJI", "USE_KAKAOPAY", "USE_AUTHORIZATION_HEADER", "USE_HTTPS_ONLY", "USE_TIMECOUPON", "USE_LUNAR_RICE_CAKE_SOUP_ALERT", "USE_MOCA", "USE_SHARP_SEARCH", "USE_CHANNEL_TAB", "USE_SCRAP", "USE_OPENLINK", "USE_INAPP_BROWSER_WIDGET", "USE_WEBVIEW_APPROVAL_CONFIRM", "USE_SEASONAL_PROFILE", "USE_HIGH_CONTRAST_THEME", "USE_VOICETALK_INSTED_OF_STORY", "USE_SHARE_KAKAOLINK_PROFILE_HOME", "USE_MORE_LOG", "USE_TALK_SHARE_LOG", "USE_GAME_TAB", "USE_OPENLINK_FLOATING_BANNER", "USE_S2_EVENTS", "USE_ADD_PLUS_FRIEND_POPUP", "USE_PILSNER_LISTEN", "USE_PILSNER_CARRY_ON", "USE_ADD_URLS_EXTRA", "USE_DISABLE_MOIM_SCHEDULE", "USE_PUSH_ACK", "USE_SCRAP_LEVERAGE", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        private final long mask;

        @Deprecated
        public static final b USE_IMAGE_TRAILER = new b("USE_IMAGE_TRAILER", 0, 3);
        public static final b USE_PROFILE_SENDING = new b("USE_PROFILE_SENDING", 1, 4);

        @Deprecated
        public static final b USE_NUDGE = new b("USE_NUDGE", 2, 5);

        @Deprecated
        public static final b USE_NATIVE_GAMECENTER = new b("USE_NATIVE_GAMECENTER", 3, 6);
        public static final b USE_SNOWFALL = new b("USE_SNOWFALL", 4, 7);

        @Deprecated
        public static final b DEPRECATE_SNAPSHOT = new b("DEPRECATE_SNAPSHOT", 5, 8);
        public static final b USE_GAME_MSG_ONLY_FRIEND = new b("USE_GAME_MSG_ONLY_FRIEND", 6, 9);
        public static final b USE_DIGITAL_ITEM_FRIENDS_EMOJI = new b("USE_DIGITAL_ITEM_FRIENDS_EMOJI", 7, 10);

        @Deprecated
        public static final b USE_KAKAOPAY = new b("USE_KAKAOPAY", 8, 11);

        @Deprecated
        public static final b USE_AUTHORIZATION_HEADER = new b("USE_AUTHORIZATION_HEADER", 9, 13);

        @Deprecated
        public static final b USE_HTTPS_ONLY = new b("USE_HTTPS_ONLY", 10, 14);

        @Deprecated
        public static final b USE_TIMECOUPON = new b("USE_TIMECOUPON", 11, 16);

        @Deprecated
        public static final b USE_LUNAR_RICE_CAKE_SOUP_ALERT = new b("USE_LUNAR_RICE_CAKE_SOUP_ALERT", 12, 17);

        @Deprecated
        public static final b USE_MOCA = new b("USE_MOCA", 13, 18);
        public static final b USE_SHARP_SEARCH = new b("USE_SHARP_SEARCH", 14, 19);

        @Deprecated
        public static final b USE_CHANNEL_TAB = new b("USE_CHANNEL_TAB", 15, 20);
        public static final b USE_SCRAP = new b("USE_SCRAP", 16, 21);
        public static final b USE_OPENLINK = new b("USE_OPENLINK", 17, 22);

        @Deprecated
        public static final b USE_INAPP_BROWSER_WIDGET = new b("USE_INAPP_BROWSER_WIDGET", 18, 23);

        @Deprecated
        public static final b USE_WEBVIEW_APPROVAL_CONFIRM = new b("USE_WEBVIEW_APPROVAL_CONFIRM", 19, 24);

        @Deprecated
        public static final b USE_SEASONAL_PROFILE = new b("USE_SEASONAL_PROFILE", 20, 25);

        @Deprecated
        public static final b USE_HIGH_CONTRAST_THEME = new b("USE_HIGH_CONTRAST_THEME", 21, 26);

        @Deprecated
        public static final b USE_VOICETALK_INSTED_OF_STORY = new b("USE_VOICETALK_INSTED_OF_STORY", 22, 27);

        @Deprecated
        public static final b USE_SHARE_KAKAOLINK_PROFILE_HOME = new b("USE_SHARE_KAKAOLINK_PROFILE_HOME", 23, 30);

        @Deprecated
        public static final b USE_MORE_LOG = new b("USE_MORE_LOG", 24, 31);
        public static final b USE_TALK_SHARE_LOG = new b("USE_TALK_SHARE_LOG", 25, 32);

        @Deprecated
        public static final b USE_GAME_TAB = new b("USE_GAME_TAB", 26, 34);
        public static final b USE_OPENLINK_FLOATING_BANNER = new b("USE_OPENLINK_FLOATING_BANNER", 27, 35);
        public static final b USE_S2_EVENTS = new b("USE_S2_EVENTS", 28, 36);

        @Deprecated
        public static final b USE_ADD_PLUS_FRIEND_POPUP = new b("USE_ADD_PLUS_FRIEND_POPUP", 29, 37);

        @Deprecated
        public static final b USE_PILSNER_LISTEN = new b("USE_PILSNER_LISTEN", 30, 38);

        @Deprecated
        public static final b USE_PILSNER_CARRY_ON = new b("USE_PILSNER_CARRY_ON", 31, 39);
        public static final b USE_ADD_URLS_EXTRA = new b("USE_ADD_URLS_EXTRA", 32, 41);

        @Deprecated
        public static final b USE_DISABLE_MOIM_SCHEDULE = new b("USE_DISABLE_MOIM_SCHEDULE", 33, 42);

        @Deprecated
        public static final b USE_PUSH_ACK = new b("USE_PUSH_ACK", 34, 45);
        public static final b USE_SCRAP_LEVERAGE = new b("USE_SCRAP_LEVERAGE", 35, 46);

        private static final /* synthetic */ b[] $values() {
            return new b[]{USE_IMAGE_TRAILER, USE_PROFILE_SENDING, USE_NUDGE, USE_NATIVE_GAMECENTER, USE_SNOWFALL, DEPRECATE_SNAPSHOT, USE_GAME_MSG_ONLY_FRIEND, USE_DIGITAL_ITEM_FRIENDS_EMOJI, USE_KAKAOPAY, USE_AUTHORIZATION_HEADER, USE_HTTPS_ONLY, USE_TIMECOUPON, USE_LUNAR_RICE_CAKE_SOUP_ALERT, USE_MOCA, USE_SHARP_SEARCH, USE_CHANNEL_TAB, USE_SCRAP, USE_OPENLINK, USE_INAPP_BROWSER_WIDGET, USE_WEBVIEW_APPROVAL_CONFIRM, USE_SEASONAL_PROFILE, USE_HIGH_CONTRAST_THEME, USE_VOICETALK_INSTED_OF_STORY, USE_SHARE_KAKAOLINK_PROFILE_HOME, USE_MORE_LOG, USE_TALK_SHARE_LOG, USE_GAME_TAB, USE_OPENLINK_FLOATING_BANNER, USE_S2_EVENTS, USE_ADD_PLUS_FRIEND_POPUP, USE_PILSNER_LISTEN, USE_PILSNER_CARRY_ON, USE_ADD_URLS_EXTRA, USE_DISABLE_MOIM_SCHEDULE, USE_PUSH_ACK, USE_SCRAP_LEVERAGE};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i, int i2) {
            this.mask = 1 << (i2 - 1);
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public final long getMask() {
            return this.mask;
        }
    }

    Object a(Continuation<? super Boolean> continuation);

    boolean b();

    Object c(Continuation<? super Boolean> continuation);

    boolean d();

    Object e(long j, Continuation<? super Unit> continuation);

    Object f(Continuation<? super Boolean> continuation);

    Object g(Continuation<? super Boolean> continuation);

    Object h(Continuation<? super Boolean> continuation);

    Object i(Continuation<? super Boolean> continuation);

    boolean j();

    boolean k();

    Object l(Continuation<? super Boolean> continuation);

    Object m(Continuation<? super Boolean> continuation);

    boolean n();

    boolean o();

    boolean p();

    Object q(Continuation<? super Boolean> continuation);

    boolean r();

    Object s(Continuation<? super Boolean> continuation);

    boolean t();

    Object u(Continuation<? super Boolean> continuation);

    boolean v();
}
